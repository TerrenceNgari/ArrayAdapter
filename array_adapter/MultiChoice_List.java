package com.example.array_adapter;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

public class MultiChoice_List extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set the content view to the layout defined in activity_multi_choice_list.xml
        setContentView(R.layout.activity_multi_choice_list);

        // An array of mobile operating systems
        String[] osArray = {"Android", "iPhone", "WindowsMobile",
                "Blackberry", "WebOS", "Ubuntu", "Windows7", "Max OS X",
                "Linux", "OS/2", "Ubuntu", "Windows7", "Max OS X", "Linux",
                "OS/2", "Ubuntu", "Windows7", "Max OS X", "Linux", "OS/2",
                "Android", "iPhone", "WindowsMobile"};

        // Find the ListView in the layout by its ID
        ListView listView = findViewById(R.id.mobile_list);
//ArrayAdapter<String >arrayAdapter1=new ArrayAdapter<>(getApplicationContext(),R.layout.activity_custom_layout,osArray);
        // Create an ArrayAdapter to bind the array to the ListView
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_multiple_choice, osArray);

        // Set the choice mode of the ListView to multiple choice
        listView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);

        // Set the adapter for the ListView
        listView.setAdapter(arrayAdapter);

        // Set an item click listener for the ListView
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long rowId) {
                // Get the selected item as a string
                String selectedOs = adapterView.getItemAtPosition(position).toString();

                // Display a Toast message indicating the selected item
                Toast.makeText(MultiChoice_List.this,
                        "Item " + selectedOs + " is selected",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}





