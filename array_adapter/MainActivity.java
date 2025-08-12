package com.example.array_adapter;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set the content view to the layout defined in activity_main.xml
        setContentView(R.layout.activity_main);

        // Find the button in the layout by its ID
        Button btn = findViewById(R.id.button);

        // Set a click listener for the button
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Create an intent to start the MultiChoice_List activity
                Intent intent = new Intent(MainActivity.this, MultiChoice_List.class);

                // Start the MultiChoice_List activity
                startActivity(intent);
            }
        });

        // Find the ListView in the layout by its ID
        ListView listView = findViewById(R.id.mobile_list);




        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> listView, View view, int position, long rowId) {
                // Get the selected item from the array using the position
                String selectedOs = listView.getItemAtPosition(position).toString();
                // Display a Toast message indicating the selected item
                Toast.makeText(MainActivity.this,
                        "Item " + selectedOs + " is selected",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
