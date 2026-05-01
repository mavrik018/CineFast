package com.example.cinefast.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import com.example.cinefast.R;
import com.example.cinefast.adapters.BookingAdapter;
import com.example.cinefast.models.Booking;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class MyBookingsFragment extends Fragment {

    private RecyclerView recyclerView;
    private BookingAdapter adapter;
    private ArrayList<Booking> bookingList;
    private DatabaseReference databaseReference;
    private FirebaseUser currentUser;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my_bookings, container, false);

        recyclerView = view.findViewById(R.id.rv_bookings);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        bookingList = new ArrayList<>();
        adapter = new BookingAdapter(getContext(), bookingList, this::requestCancelBooking);
        recyclerView.setAdapter(adapter);
        
        currentUser = FirebaseAuth.getInstance().getCurrentUser();
        databaseReference = FirebaseDatabase.getInstance().getReference("bookings");

        if (currentUser != null) {
            fetchBookings();
        } else {
            Toast.makeText(getContext(), "User not logged in", Toast.LENGTH_SHORT).show();
        }

        return view;
    }

    private void fetchBookings() {
        databaseReference.orderByChild("userId").equalTo(currentUser.getUid())
            .addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    bookingList.clear();
                    for (DataSnapshot ds : snapshot.getChildren()) {
                        Booking booking = ds.getValue(Booking.class);
                        if (booking != null) {
                            bookingList.add(booking);
                        }
                    }
                    adapter.notifyDataSetChanged();
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Toast.makeText(getContext(), "Failed to load bookings", Toast.LENGTH_SHORT).show();
                }
            });
    }

    private void requestCancelBooking(Booking booking) {
        if (booking == null) {
            return;
        }

        if (!isBookingInFuture(booking.getBookingDate())) {
            Toast.makeText(getContext(), "Cannot cancel past bookings", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(getContext())
            .setTitle("Cancel Booking")
            .setMessage("Are you sure you want to cancel this booking?")
            .setPositiveButton("Yes", (dialog, which) -> cancelBooking(booking))
            .setNegativeButton("No", null)
            .show();
    }

    private boolean isBookingInFuture(String bookingDate) {
        if (bookingDate == null || bookingDate.isEmpty()) {
            return false;
        }
        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.getDefault());
        try {
            Date bookedDate = format.parse(bookingDate);
            return bookedDate != null && bookedDate.after(new Date());
        } catch (ParseException e) {
            return false;
        }
    }

    private void cancelBooking(Booking booking) {
        databaseReference.child(booking.getBookingId()).removeValue()
            .addOnSuccessListener(aVoid -> Toast.makeText(getContext(), "Booking Cancelled Successfully", Toast.LENGTH_SHORT).show())
            .addOnFailureListener(e -> Toast.makeText(getContext(), "Failed to cancel booking", Toast.LENGTH_SHORT).show());
    }
}
