package com.example.cinefast;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashActivity extends AppCompatActivity {
    Animation logo_breathing;
    ImageView splashlogo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        appllyanimation();
        moveToDashboard();
    }
    private void moveToDashboard() {
        new Handler().postDelayed(()->{
            android.content.SharedPreferences prefs = getSharedPreferences("cinefast_session_pref_v3", MODE_PRIVATE);
            if (prefs.getBoolean("isLoggedIn", false)) {
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
            } else {
                startActivity(new Intent(SplashActivity.this, OnBoarding.class));
            }
            finish();
        }, 5000);
    }
    private void init()
    {
        splashlogo = findViewById(R.id.splashivLogo);
        logo_breathing = AnimationUtils.loadAnimation(this, R.anim.logo_anim);
    }
    private void appllyanimation(){
        splashlogo.setAnimation(logo_breathing);
    }
}