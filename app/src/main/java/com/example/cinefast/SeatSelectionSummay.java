package com.example.cinefast;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SeatSelectionSummay extends AppCompatActivity {
    int seatsTotal;
    double snacksTotal;
    double grandTotal;
    String movieName;
    String seats;
    String snacks;
    int popcornQty, nachosQty, drinkQty, candyQty, hotdogQty;
    TextView seatsView;
    TextView snacksView;
    TextView seatsTotalText;
    TextView snacksTotalText;
    TextView grandTotalText;
    TextView movieNametv;
    Button confirm;
    ImageView backButton;
    String[] names   = {"Popcorn", "Nachos", "Drink", "Candy", "Hotdog"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_seat_selection_summay);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initializeValues();
        displayDetails();
        listeners();
    }
    private void initializeValues()
    {
        seatsTotal = getIntent().getIntExtra("seat_total",0);
        seats = getIntent().getStringExtra("selected_seats");
        snacksTotal = getIntent().getDoubleExtra("snacks_total",0);
        grandTotal = getIntent().getDoubleExtra("grand_total",0);
        movieName = getIntent().getStringExtra("movie_name");

        popcornQty = getIntent().getIntExtra("popcorn_qty",0);
        nachosQty = getIntent().getIntExtra("nachos_qty",0);
        drinkQty = getIntent().getIntExtra("drink_qty",0);
        candyQty = getIntent().getIntExtra("candy_qty",0);
        hotdogQty = getIntent().getIntExtra("hotdog_qty",0);

        snacks = "";
        int[] quantities = {popcornQty, nachosQty, drinkQty, candyQty, hotdogQty};
        for (int i = 0; i < quantities.length; i++) {
            if (quantities[i] > 0) snacks += names[i] + " x " + quantities[i] + ", ";
        }

        if(snacks.isEmpty()){
            snacks = "No snacks selected";
        }
        else {
            snacks = snacks.trim();
        }
        seatsView = findViewById(R.id.tv_selected_seats);
        snacksView = findViewById(R.id.tv_selected_snacks);
        seatsTotalText = findViewById(R.id.tv_seat_total);
        snacksTotalText = findViewById(R.id.tv_snack_total);
        grandTotalText = findViewById(R.id.tv_total);
        confirm = findViewById(R.id.btn_send_ticket);
        backButton = findViewById(R.id.btn_back);
        movieNametv = findViewById(R.id.tv_movie_name);
    }

    private void displayDetails()
    {
        seatsView.setText(seats);
        snacksView.setText(snacks);
        seatsTotalText.setText(String.valueOf(seatsTotal) + " USD");
        snacksTotalText.setText(String.format("%.2f", snacksTotal) + " USD");
        grandTotalText.setText(String.format("%.2f", grandTotal) + " USD");
        movieNametv.setText(movieName);
    }

    private void listeners()
    {
        backButton.setOnClickListener(
                view -> {
                    finish();
                }
        );
        confirm.setOnClickListener(
                view -> {
                    String ticketDetails = "Movie: " + movieName + "\n" +
                            "Seats: " + seats + "\n" +
                            "Snacks: " + snacks + "\n\n" +
                            "Seats Total: " + seatsTotal + " USD\n" +
                            "Snacks Total: " + snacksTotal + " USD\n" +
                            "Grand Total: " + grandTotal + " USD";

                    Intent intent = new Intent(Intent.ACTION_SEND);
                    intent.setType("text/plain");
                    intent.putExtra(Intent.EXTRA_SUBJECT, "My CineFast Ticket - " + movieName);
                    intent.putExtra(Intent.EXTRA_TEXT, ticketDetails);
                    startActivity(Intent.createChooser(intent, "Share Ticket Via"));

                }
        );
    }
}