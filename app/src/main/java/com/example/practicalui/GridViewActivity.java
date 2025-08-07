package com.example.practicalui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class GridViewActivity extends AppCompatActivity {
    private GridView gridView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_grid_view);

        gridView = findViewById(R.id.grid_view);
        ArrayList<Model> list = new ArrayList<>();
        list.add(new Model("ABC", R.drawable.rs_img));
        list.add(new Model("CDE", R.drawable.android));
        list.add(new Model("EFC", R.drawable.rs_img));
        list.add(new Model("EFC", R.drawable.android));
        list.add(new Model("EFC", R.drawable.rs_img));
        list.add(new Model("EFC", R.drawable.android));
        list.add(new Model("EFC", R.drawable.rs_img));
        list.add(new Model("EFC", R.drawable.android));
        list.add(new Model("EFC", R.drawable.rs_img));
        list.add(new Model("EFC", R.drawable.android));
        list.add(new Model("EFC", R.drawable.rs_img));

        GridViewAdapter adapter = new GridViewAdapter(this,list);
        gridView.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}