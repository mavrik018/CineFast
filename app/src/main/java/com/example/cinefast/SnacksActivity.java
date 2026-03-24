package com.example.cinefast;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SnacksActivity extends AppCompatActivity {

    ImageButton popcornPlus, popcornMinus;
    ImageButton nachosPlus, nachosMinus;
    ImageButton drinkPlus, drinkMinus;
    ImageButton candyPlus, candyMinus;
    ImageButton hotdogPlus, hotdogMinus;

    TextView popcornQuantity;
    TextView nachosQuantity;
    TextView drinkQuantity;
    TextView candyQuantity;
    TextView hotdogQuantity;

    Button btnConfirm;

    int popcornQty = 0;
    int nachosQty = 0;
    int drinkQty = 0;
    int candyQty = 0;
    int hotdogQty = 0;
    final double POPCORN_PRICE = 8.99;
    final double NACHOS_PRICE = 7.99;
    final double DRINK_PRICE = 5.99;
    final double CANDY_PRICE = 6.99;
    final double HOTDOG_PRICE = 5.49;

    String selectedSeats = "";
    int seatTotal = 0;
    String movieName = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_snacks);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        receiveSeatData();
        initializeViews();
        setupButtonListeners();
        updateTotal();
    }

    private void receiveSeatData() {
        Intent intent = getIntent();
        selectedSeats = intent.getStringExtra("selected_seats");
        seatTotal = intent.getIntExtra("seat_total", 0);
        movieName = intent.getStringExtra("movie_name");
    }

    private void initializeViews() {
        popcornPlus = findViewById(R.id.btnPopcornPlus);
        popcornMinus = findViewById(R.id.btnPopcornMinus);
        popcornQuantity = findViewById(R.id.tvPopcornQuantity);

        nachosPlus = findViewById(R.id.btnNachosPlus);
        nachosMinus = findViewById(R.id.btnNachosMinus);
        nachosQuantity = findViewById(R.id.tvNachosQuantity);

        drinkPlus = findViewById(R.id.btnDrinkPlus);
        drinkMinus = findViewById(R.id.btnDrinkMinus);
        drinkQuantity = findViewById(R.id.tvDrinkQuantity);

        candyPlus = findViewById(R.id.btnCandyPlus);
        candyMinus = findViewById(R.id.btnCandyMinus);
        candyQuantity = findViewById(R.id.tvCandyQuantity);

        hotdogPlus = findViewById(R.id.btnHotdogPlus);
        hotdogMinus = findViewById(R.id.btnHotdogMinus);
        hotdogQuantity = findViewById(R.id.tvHotdogQuantity);

        btnConfirm = findViewById(R.id.btnConfirm);
    }

    private void setupButtonListeners() {
        popcornPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                popcornQty++;
                popcornQuantity.setText(String.valueOf(popcornQty));
                updateTotal();
            }
        });

        popcornMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (popcornQty > 0) {
                    popcornQty--;
                    popcornQuantity.setText(String.valueOf(popcornQty));
                    updateTotal();
                }
            }
        });

        nachosPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nachosQty++;
                nachosQuantity.setText(String.valueOf(nachosQty));
                updateTotal();
            }
        });

        nachosMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (nachosQty > 0) {
                    nachosQty--;
                    nachosQuantity.setText(String.valueOf(nachosQty));
                    updateTotal();
                }
            }
        });

        drinkPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drinkQty++;
                drinkQuantity.setText(String.valueOf(drinkQty));
                updateTotal();
            }
        });

        drinkMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (drinkQty > 0) {
                    drinkQty--;
                    drinkQuantity.setText(String.valueOf(drinkQty));
                    updateTotal();
                }
            }
        });

        candyPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                candyQty++;
                candyQuantity.setText(String.valueOf(candyQty));
                updateTotal();
            }
        });

        candyMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (candyQty > 0) {
                    candyQty--;
                    candyQuantity.setText(String.valueOf(candyQty));
                    updateTotal();
                }
            }
        });

        hotdogPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hotdogQty++;
                hotdogQuantity.setText(String.valueOf(hotdogQty));
                updateTotal();
            }
        });

        hotdogMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (hotdogQty > 0) {
                    hotdogQty--;
                    hotdogQuantity.setText(String.valueOf(hotdogQty));
                    updateTotal();
                }
            }
        });

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double snacksTotal = calculateSnacksTotal();
                double grandTotal = seatTotal + snacksTotal;
                Intent intent = new Intent(SnacksActivity.this, SeatSelectionSummay.class);

                intent.putExtra("movie_name", movieName);
                intent.putExtra("selected_seats", selectedSeats);
                intent.putExtra("seat_total", seatTotal);

                intent.putExtra("popcorn_qty", popcornQty);
                intent.putExtra("nachos_qty", nachosQty);
                intent.putExtra("drink_qty", drinkQty);
                intent.putExtra("candy_qty", candyQty);
                intent.putExtra("hotdog_qty", hotdogQty);

                intent.putExtra("snacks_total", snacksTotal);
                intent.putExtra("grand_total", grandTotal);
                startActivity(intent);
            }
        });
    }

    private void updateTotal() {
        double snacksTotal = calculateSnacksTotal();
        double grandTotal = seatTotal + snacksTotal;
    }

    private double calculateSnacksTotal() {
        double total = 0;
        total += popcornQty * POPCORN_PRICE;
        total += nachosQty * NACHOS_PRICE;
        total += drinkQty * DRINK_PRICE;
        total += candyQty * CANDY_PRICE;
        total += hotdogQty * HOTDOG_PRICE;
        return total;
    }
}