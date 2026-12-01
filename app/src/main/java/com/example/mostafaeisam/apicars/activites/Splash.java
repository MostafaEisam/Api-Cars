package com.example.mostafaeisam.apicars.activites;

import android.content.Intent;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;

import com.example.mostafaeisam.apicars.R;
import com.facebook.AccessToken;

public class Splash extends AppCompatActivity {
    private static int Splah_Time = 2500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

//        updateWithToken(AccessToken.getCurrentAccessToken());
        new Handler().postDelayed(new Runnable() {

            @Override
            public void run() {
                Intent i = new Intent(Splash.this, MainActivity.class);
                startActivity(i);

                finish();
            }
        }, Splah_Time);
    }

    //check login
    private void updateWithToken(AccessToken currentAccessToken) {

        if (currentAccessToken != null) {
            new Handler().postDelayed(new Runnable() {

                @Override
                public void run() {
                    Intent i = new Intent(Splash.this, MainActivity.class);
                    startActivity(i);

                    finish();
                }
            }, Splah_Time);
        } else {
            new Handler().postDelayed(new Runnable() {

                @Override
                public void run() {
                    Intent i = new Intent(Splash.this, FacebookLogin.class);
                    startActivity(i);

                    finish();
                }
            }, Splah_Time);
        }
    }
}
