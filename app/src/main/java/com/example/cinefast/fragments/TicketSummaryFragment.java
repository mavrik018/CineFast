package com.example.cinefast.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Calendar;
import java.util.Date;

import com.example.cinefast.R;
import com.example.cinefast.models.Movie;

public class TicketSummaryFragment extends Fragment {
    int seatsTotal;
    int seatCount;
    double snacksTotal;
    double grandTotal;
    String movieName = "Unknown Movie";
    String seats;
    String snacks;
    int popcornQty, nachosQty, drinkQty, candyQty, hotdogQty;
    
    TextView seatsView, snacksView, seatsTotalText, snacksTotalText, grandTotalText, movieNametv;
    Button confirm;
    ImageView backButton;
    String[] names = {"Popcorn", "Nachos", "Drink", "Candy", "Hotdog"};
    Movie selectedMovie;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ticket_summary, container, false);
        
        initializeViews(view);
        initializeValues();
        displayDetails();
        listeners();
        
        return view;
    }

    private void initializeViews(View view) {
        seatsView = view.findViewById(R.id.tv_selected_seats);
        snacksView = view.findViewById(R.id.tv_selected_snacks);
        seatsTotalText = view.findViewById(R.id.tv_seat_total);
        snacksTotalText = view.findViewById(R.id.tv_snack_total);
        grandTotalText = view.findViewById(R.id.tv_total);
        confirm = view.findViewById(R.id.btn_send_ticket);
        backButton = view.findViewById(R.id.btn_back);
        movieNametv = view.findViewById(R.id.tv_movie_name);
    }
    
    private void initializeValues() {
        if (getArguments() != null) {
            seatsTotal = getArguments().getInt("seat_total", 0);
            seatCount = getArguments().getInt("seat_count", 0);
            seats = getArguments().getString("selected_seats", "");
            snacksTotal = getArguments().getDouble("snacks_total", 0);
            grandTotal = getArguments().getDouble("grand_total", 0);
            
            selectedMovie = (Movie) getArguments().getSerializable("selected_movie");
            if (selectedMovie != null) {
                movieName = selectedMovie.getTitle();
            } else if (getArguments().getString("movie_name") != null){
                movieName = getArguments().getString("movie_name");
            }

            popcornQty = getArguments().getInt("popcorn_qty", 0);
            nachosQty = getArguments().getInt("nachos_qty", 0);
            drinkQty = getArguments().getInt("drink_qty", 0);
            candyQty = getArguments().getInt("candy_qty", 0);
            hotdogQty = getArguments().getInt("hotdog_qty", 0);
        }

        snacks = "";
        int[] quantities = {popcornQty, nachosQty, drinkQty, candyQty, hotdogQty};
        for (int i = 0; i < quantities.length; i++) {
            if (quantities[i] > 0) snacks += names[i] + " x " + quantities[i] + ", ";
        }

        if (snacks.isEmpty()) {
            snacks = "No snacks selected";
        } else {
            // Remove trailing comma
            snacks = snacks.substring(0, snacks.length() - 2); 
        }
    }

    private void displayDetails() {
        seatsView.setText(seats);
        snacksView.setText(snacks);
        seatsTotalText.setText(seatsTotal + " USD");
        snacksTotalText.setText(String.format("%.2f USD", snacksTotal));
        grandTotalText.setText(String.format("%.2f USD", grandTotal));
        movieNametv.setText(movieName);
    }

    private void listeners() {
        backButton.setOnClickListener(view -> getParentFragmentManager().popBackStack());

        confirm.setOnClickListener(view -> {
            // Save newly securely booked seats to static map
            java.util.ArrayList<String> bookedForMovie = com.example.cinefast.fragments.SeatSelectionFragment.globallyBookedSeats.get(movieName);
            if (bookedForMovie == null) {
                bookedForMovie = new java.util.ArrayList<>();
            }
            if (seats != null && !seats.isEmpty()) {
                String[] bookedArray = seats.split(", ");
                for (String s : bookedArray) {
                    if (!s.trim().isEmpty() && !bookedForMovie.contains(s.trim())) {
                        bookedForMovie.add(s.trim());
                    }
                }
                com.example.cinefast.fragments.SeatSelectionFragment.globallyBookedSeats.put(movieName, bookedForMovie);
            }

            // Save to Firebase Realtime Database
            com.google.firebase.auth.FirebaseUser user = com.google.firebase.auth.FirebaseAuth.getInstance().getCurrentUser();
            if (user != null) {
                String userId = user.getUid();
                com.google.firebase.database.DatabaseReference ref = com.google.firebase.database.FirebaseDatabase.getInstance().getReference("bookings");
                String bookingId = ref.push().getKey();

                String bookingDate = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm", java.util.Locale.getDefault()).format(new Date());
                if (selectedMovie != null && selectedMovie.isComingSoon()) {
                    bookingDate = getFutureBookingDate();
                }

                int posterResId = R.drawable.ic_launcher_foreground;
                if (selectedMovie != null) {
                    posterResId = selectedMovie.getImageResId();
                }

                com.example.cinefast.models.Booking booking = new com.example.cinefast.models.Booking(
                        bookingId, userId, movieName, seats, snacks, grandTotal, bookingDate, posterResId);

                if (bookingId != null) {
                    ref.child(bookingId).setValue(booking)
                        .addOnSuccessListener(aVoid -> Toast.makeText(getContext(), "Booking synced to cloud!", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e -> Toast.makeText(getContext(), "Failed to sync booking", Toast.LENGTH_SHORT).show());
                }
            }

            SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("CineFastPrefs", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("last_movie_name", movieName);
            editor.putInt("last_seat_count", seatCount);
            editor.putFloat("last_grand_total", (float) grandTotal);
            editor.apply();

            Toast.makeText(getContext(), "Booking Confirmed!", Toast.LENGTH_SHORT).show();

            String ticketDetails = "Movie: " + movieName + "\n" +
                    "Seats: " + seats + "\n" +
                    "Snacks: " + snacks + "\n\n" +
                    "Seats Total: " + seatsTotal + " USD\n" +
                    "Snacks Total: " + String.format("%.2f", snacksTotal) + " USD\n" +
                    "Grand Total: " + String.format("%.2f", grandTotal) + " USD";

            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_SUBJECT, "My CineFast Ticket - " + movieName);
            intent.putExtra(Intent.EXTRA_TEXT, ticketDetails);
            startActivity(Intent.createChooser(intent, "Share Ticket Via"));
        });
    }

    private String getFutureBookingDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, 7);
        calendar.set(Calendar.HOUR_OF_DAY, 20);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        return new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm", java.util.Locale.getDefault()).format(calendar.getTime());
    }
}
