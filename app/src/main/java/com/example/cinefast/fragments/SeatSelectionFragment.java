package com.example.cinefast.fragments;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.cinefast.R;
import com.example.cinefast.models.Movie;

import java.util.ArrayList;

public class SeatSelectionFragment extends Fragment {
    
    public static java.util.HashMap<String, java.util.ArrayList<String>> globallyBookedSeats = new java.util.HashMap<>();
    
    TextView tvMovieName, tvSeatInfo;
    Button btnBack, btnBookSeats, btnProceedToSnacks;
    ArrayList<View> allSeats = new ArrayList<>();
    ArrayList<String> selectedSeats = new ArrayList<>();
    final int SEAT_PRICE = 10;
    final int COLOR_AVAILABLE = Color.parseColor("#333333");
    final int COLOR_BOOKED = Color.parseColor("#FF0000");
    final int COLOR_SELECTED = Color.parseColor("#00FF00");

    private Movie selectedMovie;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_seat_selection, container, false);

        initializeViews(view);

        if (getArguments() != null) {
            selectedMovie = (Movie) getArguments().getSerializable("selected_movie");
        }

        if (selectedMovie != null) {
            tvMovieName.setText(selectedMovie.getTitle());
        } else {
            tvMovieName.setText("Movie Name");
        }

        initializeSeats(view);
        
        if (selectedMovie != null && selectedMovie.isComingSoon()) {
            setupComingSoonState();
        } else {
            setupNowShowingState();
        }

        return view;
    }

    private void initializeViews(View view) {
        tvMovieName = view.findViewById(R.id.tvMovieName);
        tvSeatInfo = view.findViewById(R.id.tvSeatInfo);
        btnBack = view.findViewById(R.id.btnBack);
        btnBookSeats = view.findViewById(R.id.btnBookSeats);
        btnProceedToSnacks = view.findViewById(R.id.btnProceedToSnacks);
    }
    
    private void setupComingSoonState() {
        for (View seat : allSeats) {
            seat.setClickable(false);
            seat.setEnabled(false);
        }
        tvSeatInfo.setText("Tickets are not yet available.");
        
        btnBookSeats.setText("Coming Soon");
        btnBookSeats.setEnabled(false);
        btnBookSeats.setBackgroundColor(Color.parseColor("#888888"));
        
        btnProceedToSnacks.setText("Watch Trailer");
        btnProceedToSnacks.setEnabled(true);
        btnProceedToSnacks.setBackgroundColor(Color.parseColor("#FF0000"));
        
        btnBack.setOnClickListener(v -> getParentFragmentManager().popBackStack());
        
        btnProceedToSnacks.setOnClickListener(v -> {
            if (selectedMovie != null && selectedMovie.getTrailerUrl() != null) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(selectedMovie.getTrailerUrl()));
                startActivity(intent);
            }
        });
    }
    
    private void setupNowShowingState() {
        updateSeatInfo();
        
        btnBack.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        btnBookSeats.setOnClickListener(v -> {
            if (selectedSeats.isEmpty()) {
                Toast.makeText(getContext(), "Please select at least one seat", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Booking Confirmed!", Toast.LENGTH_SHORT).show();
                
                for (View seat : allSeats) {
                    String seatNumber = (String) seat.getTag();
                    if (selectedSeats.contains(seatNumber)) {
                        seat.setBackgroundColor(COLOR_BOOKED);
                        seat.setEnabled(false);
                    }
                }
                updateSeatInfo();

                String seatsText = String.join(", ", selectedSeats);
                int totalPrice = selectedSeats.size() * SEAT_PRICE;
                if (selectedMovie != null) {
                    selectedMovie.setTicketPrice(totalPrice);
                }

                Bundle bundle = new Bundle();
                bundle.putString("selected_seats", seatsText);
                bundle.putInt("seat_total", totalPrice);
                bundle.putInt("seat_count", selectedSeats.size());
                bundle.putDouble("grand_total", (double) totalPrice);
                if (selectedMovie != null) {
                    bundle.putSerializable("selected_movie", selectedMovie);
                }

                com.example.cinefast.fragments.TicketSummaryFragment summaryFragment = new com.example.cinefast.fragments.TicketSummaryFragment();
                summaryFragment.setArguments(bundle);
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, summaryFragment)
                        .addToBackStack(null)
                        .commit();
            }
        });

        btnProceedToSnacks.setOnClickListener(v -> {
            if (selectedSeats.isEmpty()) {
                Toast.makeText(getContext(), "Please select at least one seat", Toast.LENGTH_SHORT).show();
            } else {
                String seatsText = String.join(", ", selectedSeats);
                int totalPrice = selectedSeats.size() * SEAT_PRICE;
                if (selectedMovie != null) {
                    selectedMovie.setTicketPrice(totalPrice);
                }

                Bundle bundle = new Bundle();
                bundle.putString("selected_seats", seatsText);
                bundle.putInt("seat_total", totalPrice);
                bundle.putInt("seat_count", selectedSeats.size());
                if (selectedMovie != null) {
                    bundle.putSerializable("selected_movie", selectedMovie);
                }

                com.example.cinefast.fragments.SnacksFragment snacksFragment = new com.example.cinefast.fragments.SnacksFragment();
                snacksFragment.setArguments(bundle);
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, snacksFragment)
                        .addToBackStack(null)
                        .commit();
            }
        });
    }

    private void initializeSeats(View view) {
        addSeat(view, "seat_A1", "A1"); addSeat(view, "seat_A2", "A2"); addSeat(view, "seat_A3", "A3"); addSeat(view, "seat_A4", "A4"); addSeat(view, "seat_A5", "A5"); addSeat(view, "seat_A6", "A6"); addSeat(view, "seat_A7", "A7"); addSeat(view, "seat_A8", "A8");
        addSeat(view, "seat_B1", "B1"); addSeat(view, "seat_B2", "B2"); addSeat(view, "seat_B3", "B3"); addSeat(view, "seat_B4", "B4"); addSeat(view, "seat_B5", "B5"); addSeat(view, "seat_B6", "B6"); addSeat(view, "seat_B7", "B7"); addSeat(view, "seat_B8", "B8");
        addSeat(view, "seat_C1", "C1"); addSeat(view, "seat_C2", "C2"); addSeat(view, "seat_C3", "C3"); addSeat(view, "seat_C4", "C4"); addSeat(view, "seat_C5", "C5"); addSeat(view, "seat_C6", "C6"); addSeat(view, "seat_C7", "C7"); addSeat(view, "seat_C8", "C8");
        addSeat(view, "seat_D1", "D1"); addSeat(view, "seat_D2", "D2"); addSeat(view, "seat_D3", "D3"); addSeat(view, "seat_D4", "D4"); addSeat(view, "seat_D5", "D5"); addSeat(view, "seat_D6", "D6"); addSeat(view, "seat_D7", "D7"); addSeat(view, "seat_D8", "D8");
        addSeat(view, "seat_E1", "E1"); addSeat(view, "seat_E2", "E2"); addSeat(view, "seat_E3", "E3"); addSeat(view, "seat_E4", "E4"); addSeat(view, "seat_E5", "E5"); addSeat(view, "seat_E6", "E6"); addSeat(view, "seat_E7", "E7"); addSeat(view, "seat_E8", "E8");
        addSeat(view, "seat_F1", "F1"); addSeat(view, "seat_F2", "F2"); addSeat(view, "seat_F3", "F3"); addSeat(view, "seat_F4", "F4"); addSeat(view, "seat_F5", "F5"); addSeat(view, "seat_F6", "F6"); addSeat(view, "seat_F7", "F7"); addSeat(view, "seat_F8", "F8");
        addSeat(view, "seat_G1", "G1"); addSeat(view, "seat_G2", "G2"); addSeat(view, "seat_G3", "G3"); addSeat(view, "seat_G4", "G4"); addSeat(view, "seat_G5", "G5"); addSeat(view, "seat_G6", "G6"); addSeat(view, "seat_G7", "G7"); addSeat(view, "seat_G8", "G8");
    }

    private void addSeat(View parentView, String seatId, String seatNumber) {
        int resId = getResources().getIdentifier(seatId, "id", getContext().getPackageName());
        View seatView = parentView.findViewById(resId);

        if (seatView != null && seatView.isClickable()) {
            allSeats.add(seatView);
            seatView.setTag(seatNumber);

            String movieTitle = selectedMovie != null ? selectedMovie.getTitle() : "Unknown";
            java.util.ArrayList<String> bookedForMovie = globallyBookedSeats.get(movieTitle);
            if (bookedForMovie == null) {
                bookedForMovie = new java.util.ArrayList<>();
            }

            if (bookedForMovie.contains(seatNumber)) {
                seatView.setBackgroundColor(COLOR_BOOKED);
                seatView.setEnabled(false);
                seatView.setClickable(false);
            } else {
                seatView.setOnClickListener(view -> toggleSeatSelection(seatView, seatNumber));
            }
        }
    }

    private void toggleSeatSelection(View seatView, String seatNumber) {
        if (selectedSeats.contains(seatNumber)) {
            selectedSeats.remove(seatNumber);
            seatView.setBackgroundColor(COLOR_AVAILABLE);
            seatView.setClickable(true);
        } else {
            selectedSeats.add(seatNumber);
            seatView.setBackgroundColor(COLOR_SELECTED);
        }
        updateSeatInfo();
    }

    private void updateSeatInfo() {
        int totalSeats = selectedSeats.size();
        int totalPrice = totalSeats * SEAT_PRICE;
        tvSeatInfo.setText("Selected Seats: " + totalSeats + " | Total: $" + totalPrice + ".00");

        if (totalSeats > 0) {
            btnProceedToSnacks.setEnabled(true);
            btnProceedToSnacks.setBackgroundColor(Color.parseColor("#00AA00"));
        } else {
            btnProceedToSnacks.setEnabled(false);
            btnProceedToSnacks.setBackgroundColor(Color.parseColor("#888888"));
        }
    }
}
