package com.example.fitnesstracker;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class DeleteFragment extends Fragment {

    private EditText editTextCalories;
    private Button buttonDelete;
    private DatabaseHelper myDb;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        myDb = new DatabaseHelper(getActivity());
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_delete, container, false);

        editTextCalories = view.findViewById(R.id.edit_text_calories);
        buttonDelete = view.findViewById(R.id.button_delete);

        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Delete data from database
                String calories = editTextCalories.getText().toString();
                Integer deletedRows = myDb.deleteData(calories);

                if (deletedRows > 0)
                    Toast.makeText(getActivity(), "Data Deleted", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(getActivity(), "Data not Deleted", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}
