package com.example.practicalui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class GridViewAdapter extends ArrayAdapter<Model> {
    private TextView textView;
    private ImageView img;

    public GridViewAdapter(@NonNull Context context, ArrayList<Model> list) {
        super(context, 0, list);
    }

    @NonNull
    @Override
    public View getView(int position, @NonNull View convertView, @NonNull ViewGroup parent) {

        View itemView = convertView;
        if (itemView == null) {
            itemView = LayoutInflater.from(getContext()).inflate(R.layout.card_item, parent, false);
        }
            Model model = getItem(position);

            textView = itemView.findViewById(R.id.textView);
            img = itemView.findViewById(R.id.img);

            if (model != null) {
                textView.setText(model.getName());
                img.setImageResource(model.getImage());
            }

            return itemView;
        }
    }