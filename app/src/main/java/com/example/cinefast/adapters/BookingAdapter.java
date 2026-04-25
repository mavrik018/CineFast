package com.example.cinefast.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.cinefast.R;
import com.example.cinefast.models.Booking;
import java.util.ArrayList;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Booking> bookingList;
    private OnBookingCancelListener listener;

    public interface OnBookingCancelListener {
        void onCancel(Booking booking);
    }

    public BookingAdapter(Context context, ArrayList<Booking> bookingList, OnBookingCancelListener listener) {
        this.context = context;
        this.bookingList = bookingList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookingList.get(position);
        holder.tvMovieName.setText(booking.getMovieName());
        holder.tvDate.setText(booking.getBookingDate());
        holder.tvSeats.setText("Seats: " + booking.getSeats());
        holder.tvSnacks.setText("Snacks: " + booking.getSnacks());
        holder.tvTotal.setText(String.format("Total: $%.2f", booking.getTotalAmount()));

        holder.btnCancel.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCancel(booking);
            }
        });
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMovieName, tvDate, tvSeats, tvSnacks, tvTotal;
        Button btnCancel;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMovieName = itemView.findViewById(R.id.tv_movie_name);
            tvDate = itemView.findViewById(R.id.tv_booking_date);
            tvSeats = itemView.findViewById(R.id.tv_seats);
            tvSnacks = itemView.findViewById(R.id.tv_snacks);
            tvTotal = itemView.findViewById(R.id.tv_total);
            btnCancel = itemView.findViewById(R.id.btn_cancel);
        }
    }
}
