package com.example.cinefast.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.cinefast.R;
import com.example.cinefast.models.Snack;

import java.util.ArrayList;

public class SnackAdapter extends ArrayAdapter<Snack> {

    private Context context;
    private ArrayList<Snack> snacks;
    private OnSnackQuantityChangeListener listener;

    public interface OnSnackQuantityChangeListener {
        void onQuantityChanged();
    }

    public SnackAdapter(Context context, ArrayList<Snack> snacks, OnSnackQuantityChangeListener listener) {
        super(context, 0, snacks);
        this.context = context;
        this.snacks = snacks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_snack, parent, false);
        }

        Snack snack = snacks.get(position);

        TextView tvIcon = convertView.findViewById(R.id.tvSnackIcon);
        TextView tvName = convertView.findViewById(R.id.tvSnackName);
        TextView tvDescription = convertView.findViewById(R.id.tvSnackDescription);
        TextView tvPrice = convertView.findViewById(R.id.tvSnackPrice);
        TextView tvQuantity = convertView.findViewById(R.id.tvSnackQuantity);
        ImageButton btnMinus = convertView.findViewById(R.id.btnSnackMinus);
        ImageButton btnPlus = convertView.findViewById(R.id.btnSnackPlus);

        tvIcon.setText(snack.getEmoji());
        tvIcon.setBackgroundColor(snack.getBgColor());
        tvName.setText(snack.getName());
        tvDescription.setText(snack.getDescription());
        tvPrice.setText(String.format("$%.2f", snack.getPrice()));
        tvQuantity.setText(String.valueOf(snack.getQuantity()));

        btnPlus.setOnClickListener(v -> {
            snack.setQuantity(snack.getQuantity() + 1);
            tvQuantity.setText(String.valueOf(snack.getQuantity()));
            if (listener != null) listener.onQuantityChanged();
        });

        btnMinus.setOnClickListener(v -> {
            if (snack.getQuantity() > 0) {
                snack.setQuantity(snack.getQuantity() - 1);
                tvQuantity.setText(String.valueOf(snack.getQuantity()));
                if (listener != null) listener.onQuantityChanged();
            }
        });

        return convertView;
    }
}
