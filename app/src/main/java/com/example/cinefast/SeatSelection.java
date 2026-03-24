package com.example.cinefast;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class SeatSelection extends AppCompatActivity {

    TextView tvMovieName, tvSeatInfo;
    Button btnBack, btnBookSeats, btnProceedToSnacks;
    ArrayList<View> allSeats = new ArrayList<>();
    ArrayList<String> selectedSeats = new ArrayList<>();
    final int SEAT_PRICE = 10;
    final int COLOR_AVAILABLE = Color.parseColor("#333333");
    final int COLOR_BOOKED = Color.parseColor("#FF0000");
    final int COLOR_SELECTED = Color.parseColor("#00FF00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_seat_selection);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        String movieName = getIntent().getStringExtra("movie_name");
        if (movieName != null && !movieName.isEmpty()) {
            tvMovieName.setText(movieName);
        } else {
            tvMovieName.setText("Movie Name");
        }
        initializeSeats();
        setupButtonListeners();
        updateSeatInfo();
    }

    private void initializeViews() {
        tvMovieName = findViewById(R.id.tvMovieName);
        tvSeatInfo = findViewById(R.id.tvSeatInfo);
        btnBack = findViewById(R.id.btnBack);
        btnBookSeats = findViewById(R.id.btnBookSeats);
        btnProceedToSnacks = findViewById(R.id.btnProceedToSnacks);
    }

    private void initializeSeats() {
        addSeat("seat_A1", "A1");
        addSeat("seat_A2", "A2");
        addSeat("seat_A3", "A3");
        addSeat("seat_A4", "A4");
        addSeat("seat_A5", "A5");
        addSeat("seat_A6", "A6");
        addSeat("seat_A7", "A7");
        addSeat("seat_A8", "A8");

        // Row B
        addSeat("seat_B1", "B1");
        addSeat("seat_B2", "B2");
        addSeat("seat_B3", "B3");
        addSeat("seat_B4", "B4");
        addSeat("seat_B5", "B5");
        addSeat("seat_B6", "B6");
        addSeat("seat_B7", "B7");
        addSeat("seat_B8", "B8");

        // Row C
        addSeat("seat_C1", "C1");
        addSeat("seat_C2", "C2");
        addSeat("seat_C3", "C3");
        addSeat("seat_C4", "C4");
        addSeat("seat_C5", "C5");
        addSeat("seat_C6", "C6");
        addSeat("seat_C7", "C7");
        addSeat("seat_C8", "C8");

        // Row D
        addSeat("seat_D1", "D1");
        addSeat("seat_D2", "D2");
        addSeat("seat_D3", "D3");
        addSeat("seat_D4", "D4");
        addSeat("seat_D5", "D5");
        addSeat("seat_D6", "D6");
        addSeat("seat_D7", "D7");
        addSeat("seat_D8", "D8");

        // Row E
        addSeat("seat_E1", "E1");
        addSeat("seat_E2", "E2");
        addSeat("seat_E3", "E3");
        addSeat("seat_E4", "E4");
        addSeat("seat_E5", "E5");
        addSeat("seat_E6", "E6");
        addSeat("seat_E7", "E7");
        addSeat("seat_E8", "E8");

        // Row F
        addSeat("seat_F1", "F1");
        addSeat("seat_F2", "F2");
        addSeat("seat_F3", "F3");
        addSeat("seat_F4", "F4");
        addSeat("seat_F5", "F5");
        addSeat("seat_F6", "F6");
        addSeat("seat_F7", "F7");
        addSeat("seat_F8", "F8");

        // Row G
        addSeat("seat_G1", "G1");
        addSeat("seat_G2", "G2");
        addSeat("seat_G3", "G3");
        addSeat("seat_G4", "G4");
        addSeat("seat_G5", "G5");
        addSeat("seat_G6", "G6");
        addSeat("seat_G7", "G7");
        addSeat("seat_G8", "G8");
    }

    private void addSeat(String seatId, String seatNumber) {
        int resId = getResources().getIdentifier(seatId, "id", getPackageName());
        View seatView = findViewById(resId);

        if (seatView != null && seatView.isClickable()) {
            allSeats.add(seatView);
            seatView.setTag(seatNumber);

            seatView.setOnClickListener(view ->  {
                    toggleSeatSelection(seatView, seatNumber);
            });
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

    private void setupButtonListeners() {
        btnBack.setOnClickListener(
                view -> {
                    finish();
                }
        );

        btnBookSeats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedSeats.isEmpty()) {
                    Toast.makeText(SeatSelection.this, "Please select at least one seat", Toast.LENGTH_SHORT).show();
                } else {
                    // Mark selected seats as booked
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

                    Intent intent = new Intent(SeatSelection.this, SeatSelectionSummay.class);

                    intent.putExtra("selected_seats", seatsText);
                    intent.putExtra("seat_total", totalPrice);
                    intent.putExtra("seat_count", selectedSeats.size());
                    intent.putExtra("grand_total", (double) totalPrice);

                    String movieName = getIntent().getStringExtra("movie_name");
                    if (movieName != null) {
                        intent.putExtra("movie_name", movieName);
                    }
                    startActivity(intent);
                }
            }
        });

        btnProceedToSnacks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedSeats.isEmpty()) {
                    Toast.makeText(SeatSelection.this, "Please select at least one seat", Toast.LENGTH_SHORT).show();
                } else {
                    String seatsText = String.join(", ", selectedSeats);
                    int totalPrice = selectedSeats.size() * SEAT_PRICE;

                    Intent intent = new Intent(SeatSelection.this, SnacksActivity.class);

                    intent.putExtra("selected_seats", seatsText);
                    intent.putExtra("seat_total", totalPrice);
                    intent.putExtra("seat_count", selectedSeats.size());

                    String movieName = getIntent().getStringExtra("movie_name");
                    if (movieName != null) {
                        intent.putExtra("movie_name", movieName);
                    }
                    startActivity(intent);
                }
            }
        });
    }
}