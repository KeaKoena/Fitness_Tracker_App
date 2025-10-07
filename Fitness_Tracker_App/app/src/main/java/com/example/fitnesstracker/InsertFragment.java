package com.example.fitnesstracker;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class InsertFragment extends Fragment {

    private EditText editTextCalories, editTextProtein, editTextFat;
    private Button buttonInsert;
    private DatabaseHelper myDb;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        myDb = new DatabaseHelper(getActivity());
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_insert, container, false);

        editTextCalories = view.findViewById(R.id.edit_text_calories);
        editTextProtein = view.findViewById(R.id.edit_text_protein);
        editTextFat = view.findViewById(R.id.edit_text_fat);
        buttonInsert = view.findViewById(R.id.button_insert);

        buttonInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Insert data into database
                String calories = editTextCalories.getText().toString();
                String protein = editTextProtein.getText().toString();
                String fat = editTextFat.getText().toString();

                boolean isInserted = myDb.insertData(Integer.parseInt(calories), Integer.parseInt(protein), Integer.parseInt(fat));
                if (isInserted)
                    Toast.makeText(getActivity(), "Data Inserted", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(getActivity(), "Data not Inserted", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}
