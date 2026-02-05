package com.example.slambook;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

public class SelectionActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView connectionStatusTextView;
    private Button slambookBtn;
    private Button diaryBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selection);

        connectionStatusTextView = findViewById(R.id.connectionStatusTextView);
        slambookBtn = findViewById(R.id.id_SlambookButton);
        diaryBtn = findViewById(R.id.id_DiaryButton);

        // Set up Slambook and Diary buttons
        slambookBtn.setOnClickListener(this);
        diaryBtn.setOnClickListener(this);

        // Immediately perform Wi-Fi check when the activity is created
        checkWifiConnection();
    }

    private void checkWifiConnection() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

        if (connectivityManager != null) {
            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
            if (networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == ConnectivityManager.TYPE_WIFI) {
                // Connected to Wi-Fi
                updateConnectionStatus("Connected to Wi-Fi");
                // Schedule the status to disappear after 3000 milliseconds (3 seconds)
                scheduleStatusDisappear(3000);
            } else {
                // Not connected to Wi-Fi, update the status and schedule its disappearance after 3000 milliseconds (3 seconds)
                updateConnectionStatus("Not Connected to Wi-Fi");
                scheduleStatusDisappear(3000);
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void isConnectedToWifi(NetworkCapabilities capabilities) {
        boolean wifiConnected = capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI);
        String message = wifiConnected ? "Connected to Wi-Fi" : "Not Connected to Wi-Fi";
        updateConnectionStatusDelayed(message, 3000);
        // Schedule the status to disappear after 3000 milliseconds (3 seconds)
        scheduleStatusDisappear(3000);
    }

    private void updateConnectionStatus(String status) {
        connectionStatusTextView.setText(status);
    }

    private void updateConnectionStatusDelayed(String status, long delayMillis) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // After the delay, update the status
                connectionStatusTextView.setText(status);
            }
        }, delayMillis);
    }

    private void scheduleStatusDisappear(long delayMillis) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // After the delay, clear the status
                connectionStatusTextView.setText("");
            }
        }, delayMillis);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.id_SlambookButton:
                handleSlambookButtonClick();
                break;
            case R.id.id_DiaryButton:
                handleDiaryButtonClick();
                break;
        }
    }

    private void handleSlambookButtonClick() {
        Intent loginIntent = new Intent(SelectionActivity.this, Login.class);
        startActivity(loginIntent);
        Toast.makeText(this, "Going to Slambook Page", Toast.LENGTH_SHORT).show();
    }

    private void handleDiaryButtonClick() {
        Intent loginIntent = new Intent(SelectionActivity.this, DiaryLoginActivity.class);
        startActivity(loginIntent);
        Toast.makeText(this, "Going to Diary Page", Toast.LENGTH_SHORT).show();
    }
}
