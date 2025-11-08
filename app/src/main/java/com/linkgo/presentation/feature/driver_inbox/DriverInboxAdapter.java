package com.linkgo.presentation.feature.driver_inbox;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.linkgo.R;

public class DriverInboxAdapter extends ListAdapter<DriverRide, DriverInboxAdapter.ViewHolder> {

    public DriverInboxAdapter(java.util.List<DriverRide> initial) {
        super(DIFF);
        submitList(new java.util.ArrayList<>(initial));
    }

    private static final DiffUtil.ItemCallback<DriverRide> DIFF =
            new DiffUtil.ItemCallback<DriverRide>() {
                @Override
                public boolean areItemsTheSame(@NonNull DriverRide oldItem, @NonNull DriverRide newItem) {
                    // Sin ID único por ahora, comparamos por título + hora (mock)
                    return oldItem.getTitle().equals(newItem.getTitle())
                            && oldItem.getTime().equals(newItem.getTime());
                }

                @Override
                public boolean areContentsTheSame(@NonNull DriverRide oldItem, @NonNull DriverRide newItem) {
                    return oldItem.getRoute().equals(newItem.getRoute())
                            && oldItem.getStatus().equals(newItem.getStatus());
                }
            };

    @NonNull
    @Override
    public DriverInboxAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_driver_ride, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull DriverInboxAdapter.ViewHolder holder, int position) {
        DriverRide ride = getItem(position);
        holder.tvTitle.setText(ride.getTitle());
        holder.tvRoute.setText(ride.getRoute());
        holder.tvTime.setText(ride.getTime());
        holder.tvStatus.setText(ride.getStatus());
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvRoute, tvTime, tvStatus;
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle  = itemView.findViewById(R.id.tvRideTitle);
            tvRoute  = itemView.findViewById(R.id.tvRideRoute);
            tvTime   = itemView.findViewById(R.id.tvRideTime);
            tvStatus = itemView.findViewById(R.id.tvRideStatus);
        }
    }
}
