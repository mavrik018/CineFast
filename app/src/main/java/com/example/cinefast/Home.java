package com.example.cinefast;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Home extends AppCompatActivity {
    Button btnToday;
    Button btnTomorrow;
    LinearLayout layoutToday;

    LinearLayout layoutTomorrow;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        displayMovies();
        setupTrailerButtons();
        setupBookSeatsSelection();
    }
    private void init()
    {
        btnToday = findViewById(R.id.btnToday);
        btnTomorrow= findViewById(R.id.btnTomorrow);
        layoutToday = findViewById(R.id.TodayLayout);
        layoutTomorrow = findViewById(R.id.TomorrowLayout);
    }

    private void displayMovies()
    {
        btnToday.setOnClickListener(v -> {
            layoutToday.setVisibility(v.VISIBLE);
            layoutTomorrow.setVisibility(v.GONE);
        });

        btnTomorrow.setOnClickListener(v ->{
            layoutToday.setVisibility(v.GONE);
            layoutTomorrow.setVisibility(v.VISIBLE);
        } );
    }

    private void setupTrailerButtons() {
        findViewById(R.id.trailerBtn1).setOnClickListener(v -> openYouTubeTrailer("EXeTwQWrcwY"));
        findViewById(R.id.trailerBtn2).setOnClickListener(v -> openYouTubeTrailer("YoHD9XEInc0"));
        findViewById(R.id.trailerBtn3).setOnClickListener(v -> openYouTubeTrailer("zSWdZVtXT7E"));
        findViewById(R.id.trailerBtn4).setOnClickListener(v -> openYouTubeTrailer("TcMBFSGVi1c"));

        findViewById(R.id.trailerBtn5).setOnClickListener(v -> openYouTubeTrailer("JfVOs4VSpmA"));
        findViewById(R.id.trailerBtn6).setOnClickListener(v -> openYouTubeTrailer("8g18jFHCLXk"));
        findViewById(R.id.trailerBtn7).setOnClickListener(v -> openYouTubeTrailer( "giXco2jaZ_4"));
    }

    private void openYouTubeTrailer(String videoID)
    {
        try {
            Intent appIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:" + videoID));
            appIntent.setPackage("com.google.android.youtube");
            startActivity(appIntent);
        } catch (Exception e) {
            Intent webIntent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.youtube.com/watch?v=" + videoID));
            try {
                startActivity(webIntent);
            } catch (Exception ex) {
                Toast.makeText(this, "Unable to open trailer", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void setupBookSeatsSelection()
    {
        findViewById(R.id.btnBook1).setOnClickListener(view -> openSeatSelection("The Dark Knight"));
        findViewById(R.id.btnBook2).setOnClickListener(v -> openSeatSelection("Inception"));
        findViewById(R.id.btnBook3).setOnClickListener(v -> openSeatSelection("Interstellar"));
        findViewById(R.id.btnBook4).setOnClickListener(v -> openSeatSelection("Avengers: Endgame"));

        findViewById(R.id.btnBook5).setOnClickListener(v -> openSeatSelection("Spider-Man: No Way Home"));
        findViewById(R.id.btnBook6).setOnClickListener(v -> openSeatSelection("Dune"));
        findViewById(R.id.btnBook7).setOnClickListener(v -> openSeatSelection("Top Gun: Maverick"));
    }

    private void openSeatSelection(String movieName){
        Intent intent = new Intent(this, SeatSelection.class);
        intent.putExtra("movie_name",movieName);
        startActivity(intent);

    }
}