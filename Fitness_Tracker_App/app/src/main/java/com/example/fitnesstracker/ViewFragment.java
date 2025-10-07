package com.example.fitnesstracker;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;
import android.database.Cursor;

public class ViewFragment extends Fragment {

    private ListView listViewGoals;
    private DatabaseHelper myDb;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        myDb = new DatabaseHelper(getActivity());
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_view, container, false);

        listViewGoals = view.findViewById(R.id.list_view_goals);

        // Fetch and display data from SQLite database
        Cursor res = myDb.getAllData();
        if (res.getCount() == 0) {
            // Show message
            Toast.makeText(getActivity(), "No data found", Toast.LENGTH_SHORT).show();
            return view;
        }

        ArrayList<String> list = new ArrayList<>();
        while (res.moveToNext()) {
            list.add("Calories: " + res.getString(1) + ", Protein: " + res.getString(2) + ", Fat: " + res.getString(3));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(getActivity(), android.R.layout.simple_list_item_1, list);
        listViewGoals.setAdapter(adapter);

        return view;
    }
}
