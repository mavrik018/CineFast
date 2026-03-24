package com.example.cinefast.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.cinefast.R;
import com.example.cinefast.adapters.HomePagerAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class HomeFragment extends Fragment {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private ImageView ivLastBookingMenu;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        tabLayout = view.findViewById(R.id.tabLayout);
        viewPager = view.findViewById(R.id.viewPager);
        ivLastBookingMenu = view.findViewById(R.id.ivLastBookingMenu);

        HomePagerAdapter adapter = new HomePagerAdapter(this);
        viewPager.setAdapter(adapter);

        // Link TabLayout with ViewPager2
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            if (position == 0) {
                tab.setText("Now Showing");
            } else {
                tab.setText("Coming Soon");
            }
        }).attach();

        // Optional: Customizing tab text styling since xml doesn't fully support all tab styling easily for selected text color
        tabLayout.setTabTextColors(getResources().getColor(android.R.color.darker_gray), getResources().getColor(android.R.color.white));

        ivLastBookingMenu.setOnClickListener(v -> showLastBooking());

        return view;
    }

    private void showLastBooking() {
        if (getContext() == null) return;

        SharedPreferences prefs = getContext().getSharedPreferences("CineFastPrefs", Context.MODE_PRIVATE);
        String movieName = prefs.getString("last_movie_name", null);
        
        if (movieName == null) {
            new AlertDialog.Builder(getContext())
                .setTitle("Last Booking")
                .setMessage("No previous booking found.")
                .setPositiveButton("OK", null)
                .show();
        } else {
            int seatCount = prefs.getInt("last_seat_count", 0);
            float grandTotal = prefs.getFloat("last_grand_total", 0f);
            
            String message = "Movie Name: " + movieName + "\n" +
                             "Number of Seats: " + seatCount + "\n" +
                             "Total Ticket Price: $" + String.format("%.2f", grandTotal);
                             
            new AlertDialog.Builder(getContext())
                .setTitle("Last Booking Details")
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
        }
    }
}
