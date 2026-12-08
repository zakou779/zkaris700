
package com.example.test;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    LinearLayout mainLayout;
    TextView title, counterText;
    int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setGravity(Gravity.CENTER);
        mainLayout.setPadding(30, 30, 30, 30);
        mainLayout.setBackgroundColor(Color.rgb(16, 24, 32));

        title = new TextView(this);
        title.setText("ZAKOU JAVA TEST");
        title.setTextSize(27);
        title.setTextColor(Color.WHITE);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        counterText = new TextView(this);
        counterText.setText("Counter: 0");
        counterText.setTextSize(23);
        counterText.setTextColor(Color.WHITE);
        counterText.setGravity(Gravity.CENTER);
        counterText.setPadding(10, 40, 10, 40);

        Button addButton = new Button(this);
        addButton.setText("INCREMENT");

        Button resetButton = new Button(this);
        resetButton.setText("RESET");

        Button infoButton = new Button(this);
        infoButton.setText("ABOUT");

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counter++;
                counterText.setText("Counter: " + counter);
            }
        });

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counter = 0;
                counterText.setText("Counter: 0");
            }
        });

        infoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this,
                    "ZAKOU JAVA TEST - Working successfully!",
                    Toast.LENGTH_LONG).show();
            }
        });

        mainLayout.addView(title);
        mainLayout.addView(counterText);
        mainLayout.addView(addButton);
        mainLayout.addView(resetButton);
        mainLayout.addView(infoButton);

        setContentView(mainLayout);
    }
}
