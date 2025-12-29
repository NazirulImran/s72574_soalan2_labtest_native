package com.example.s72574_soalan2;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// main activity
public class MainActivity extends AppCompatActivity {

    // Record the logging of the app
    private static final String Record = "MainActivity";

    // variable to calculate Number of Rotation
    private int Rotatecounter = 0; //counter remains 0 at first launch

    private TextView counterTextView;

    // onCreate is used when the activity created for the first time
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); //determine whether the activity is created for the first time or recreated
        Log.d(Record, "onCreate"); //pop up message "On Create" in LogCat
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // declare and set variable for counterTextView
        counterTextView = findViewById(R.id.tvCounter);

        // check if the apps has been launch before using savedInstanceState
        if (savedInstanceState == null) {
            // Set counter as 0 if no previous launch (default value)
            Rotatecounter = 0;
        } else {
            // if there are previous session, and the session is recreated, then continue the counter value
            //each time recreate, it will increase by 1
            Rotatecounter = savedInstanceState.getInt("counter", 0) + 1;
        }

        // show the value of counter using TextView
        counterTextView.setText(String.valueOf(Rotatecounter));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // onStart() called when user use create or recreate the session
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(Record, "onStart"); //message that will pop up in the LogCat
    }

    // onResume() called when user recreate the session
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(Record, "onResume"); //message that will pop up in the LogCat
    }

    // onPaused() called when the session become visible to the user
    @Override
    protected void onPause() {
        super.onPause();
        Log.d(Record, "onPause"); //message that will pop up in the LogCat
    }

    //onstop() called when user stop the session
    @Override
    protected void onStop() {
        super.onStop();
        Log.d(Record, "onStop"); //message that will pop up in the LogCat
    }

    // onDestroy() called when user terminate the session
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(Record, "onDestroy"); //message that will pop up in the LogCat
    }

    // onSaveINstanceState() called to save the session record, rotate counter
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d(String.valueOf(Rotatecounter), "onSaveInstanceState"); //message that will pop up in the LogCat
        // remember current counter
        outState.putInt("counter", Rotatecounter);
    }
}