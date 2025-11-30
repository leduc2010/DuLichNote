package com.duc.dulichnote.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.duc.dulichnote.R;
import com.duc.dulichnote.db.entites.Note;

import java.util.ArrayList;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteVH> {

    private final List<Note> list = new ArrayList<>();

    public void setData(List<Note> notes) {
        list.clear();
        if (notes != null) list.addAll(notes);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NoteVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_note, parent, false);
        return new NoteVH(v);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull NoteVH holder, int position) {
        Note note = list.get(position);
        holder.tvPlaceName.setText("Địa điểm: " + note.getPlaceName());
        holder.tvContent.setText(note.getContent());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class NoteVH extends RecyclerView.ViewHolder {
        TextView tvPlaceName, tvContent;


        public NoteVH(@NonNull View itemView) {
            super(itemView);
            tvPlaceName = itemView.findViewById(R.id.tvPlaceName);
            tvContent = itemView.findViewById(R.id.tvContent);
        }
    }
}
