package com.duc.dulichnote.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.duc.dulichnote.R;
import com.duc.dulichnote.model.Place;

import java.util.List;

import at.blogc.android.views.ExpandableTextView;

public class VAdapter extends RecyclerView.Adapter<VAdapter.ViewHolder> {
    private Context context;

    private List<Place> listPlace;

    public VAdapter(Context context, List<Place> listPlace) {
        this.context = context;
        this.listPlace = listPlace;
    }

    @NonNull
    @Override

    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_place, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Place place = listPlace.get(position);
        Glide.with(context).load(place.photoPath).into(holder.ivPlace);
        holder.tvPlace.setText(place.name);
        holder.tvDesc.setText(place.desc);
        holder.tvDesc.setOnClickListener(v -> {
            holder.tvDesc.toggle();
            if (holder.tvDesc.isExpanded()) {
                holder.tvDesc.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, R.mipmap.ic_down);
            } else {
                holder.tvDesc.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, R.mipmap.ic_up);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listPlace.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPlace;
        TextView tvPlace;
        ExpandableTextView tvDesc;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPlace = itemView.findViewById(R.id.ivPlace);
            tvPlace = itemView.findViewById(R.id.tvPlace);
            tvDesc = itemView.findViewById(R.id.tvDesc);
        }
    }
}
