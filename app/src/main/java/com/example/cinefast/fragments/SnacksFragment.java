package com.example.cinefast.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.cinefast.R;
import com.example.cinefast.adapters.SnackAdapter;
import com.example.cinefast.models.Movie;
import com.example.cinefast.models.Snack;

import java.util.ArrayList;

public class SnacksFragment extends Fragment {

    ListView lvSnacks;
    Button btnBack, btnConfirm;
    TextView tvGrandTotal;
    SnackAdapter adapter;
    ArrayList<Snack> snackList;

    int seatTotal = 0;
    int seatCount = 0;
    String selectedSeats = "";
    Movie selectedMovie;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_snacks, container, false);

        if (getArguments() != null) {
            selectedSeats = getArguments().getString("selected_seats", "");
            seatTotal = getArguments().getInt("seat_total", 0);
            seatCount = getArguments().getInt("seat_count", 0);
            selectedMovie = (Movie) getArguments().getSerializable("selected_movie");
        }

        btnBack = view.findViewById(R.id.btnBack);
        btnConfirm = view.findViewById(R.id.btnConfirm);
        tvGrandTotal = view.findViewById(R.id.tvGrandTotal);
        lvSnacks = view.findViewById(R.id.lvSnacks);

        com.example.cinefast.database.SnackDBManager manager = new com.example.cinefast.database.SnackDBManager(getContext());
        manager.open();
        snackList = manager.getAllSnacks();

        if (snackList.isEmpty()) {
            manager.addSnack(new Snack("🍿", android.graphics.Color.parseColor("#FF8C00"), "Popcorn", "Large / Buttered", 8.99));
            manager.addSnack(new Snack("🧀", android.graphics.Color.parseColor("#FF8C00"), "Nachos", "With Cheese Dip", 7.99));
            manager.addSnack(new Snack("🥤", android.graphics.Color.parseColor("#E63946"), "Soft Drink", "Large / Any Flavor", 5.99));
            manager.addSnack(new Snack("🍬", android.graphics.Color.parseColor("#9D4EDD"), "Candy Mix", "Assorted Candies", 6.99));
            manager.addSnack(new Snack("🌭", android.graphics.Color.parseColor("#FF8C00"), "Hot Dog", "With Toppings", 5.49));
            snackList = manager.getAllSnacks();
        }
        manager.close();

        adapter = new SnackAdapter(getContext(), snackList, this::updateTotal);
        lvSnacks.setAdapter(adapter);

        btnBack.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        btnConfirm.setOnClickListener(v -> {
            double snacksTotal = calculateSnacksTotal();
            double grandTotal = seatTotal + snacksTotal;

            Bundle bundle = new Bundle();
            bundle.putString("selected_seats", selectedSeats);
            bundle.putInt("seat_total", seatTotal);
            bundle.putInt("seat_count", seatCount);
            if (selectedMovie != null) {
                bundle.putSerializable("selected_movie", selectedMovie);
            }
            // Passing snack quantities individually to match TicketSummaryFragment logic if needed, 
            // or pass as array. Passing as individual ints for simplicity matching previous behavior.
            bundle.putInt("popcorn_qty", snackList.get(0).getQuantity());
            bundle.putInt("nachos_qty", snackList.get(1).getQuantity());
            bundle.putInt("drink_qty", snackList.get(2).getQuantity());
            bundle.putInt("candy_qty", snackList.get(3).getQuantity());
            bundle.putInt("hotdog_qty", snackList.get(4).getQuantity());
            
            bundle.putDouble("snacks_total", snacksTotal);
            bundle.putDouble("grand_total", grandTotal);

            com.example.cinefast.fragments.TicketSummaryFragment summaryFragment = new com.example.cinefast.fragments.TicketSummaryFragment();
            summaryFragment.setArguments(bundle);
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, summaryFragment)
                    .addToBackStack(null)
                    .commit();
        });

        updateTotal();

        return view;
    }

    private double calculateSnacksTotal() {
        double total = 0;
        for (Snack snack : snackList) {
            total += (snack.getPrice() * snack.getQuantity());
        }
        return total;
    }

    private void updateTotal() {
        double snacksTotal = calculateSnacksTotal();
        double grandTotal = seatTotal + snacksTotal;
        tvGrandTotal.setText(String.format("Grand Total: $%.2f", grandTotal));
    }
}
