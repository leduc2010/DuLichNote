package com.duc.dulichnote.view.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.duc.dulichnote.MapManager;
import com.duc.dulichnote.R;
import com.duc.dulichnote.databinding.PlaceMapFrgBinding;
import com.duc.dulichnote.model.Place;
import com.duc.dulichnote.viewmodel.HomeVM;
import com.duc.dulichnote.viewmodel.MainVM;
import com.duc.dulichnote.viewmodel.NoteVM;
import com.google.android.gms.maps.SupportMapFragment;

import java.util.List;

import at.blogc.android.views.ExpandableTextView;

public class PlaceMapFrg extends BaseFrg<PlaceMapFrgBinding, HomeVM> implements MapManager.OnMapCallBack {
    MainVM mainVM;
    NoteVM noteVM;

    @Override
    protected Class<HomeVM> getClassViewModel() {
        return HomeVM.class;
    }

    @Override
    protected void initView() {
        mainVM = new ViewModelProvider(requireActivity()).get(MainVM.class);
        noteVM = new ViewModelProvider(requireActivity()).get(NoteVM.class);
        viewModel.setListPlace(mainVM.getListPlace());

        SupportMapFragment mapFragment =
                (SupportMapFragment) getChildFragmentManager().findFragmentById(binding.mapFragment.getId());

        if (mapFragment != null) {
            mapFragment.getMapAsync(googleMap -> {
                googleMap.setMapType(com.google.android.gms.maps.GoogleMap.MAP_TYPE_NORMAL);
                MapManager.getInstance().initMap(context, googleMap);
                MapManager.getInstance().setCallBack(this);
            });
        }
        binding.ivGps.setOnClickListener(v -> MapManager.getInstance().showMyLocation());
        MapManager.getInstance().forceShowMyLocation();

        binding.ivPlace.setOnClickListener(v -> MapManager.getInstance().showPlaces(viewModel.getListPlace()));
    }

    private void showAllPPlaces(List<Place> listPlace) {
        MapManager.getInstance().showPlaces(listPlace);
    }

    @Override
    protected PlaceMapFrgBinding initViewBinding(LayoutInflater inflater, ViewGroup container) {
        return PlaceMapFrgBinding.inflate(getLayoutInflater());
    }

    @Override
    public void markerClick(Place place) {
        Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.item_place_note);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            dialog.getWindow().setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        ImageView ivPlace = dialog.findViewById(R.id.ivPlace);
        TextView tvPlace = dialog.findViewById(R.id.tvPlace);
        ExpandableTextView tvDesc = dialog.findViewById(R.id.tvDesc);
        Button btLuu = dialog.findViewById(R.id.btLuu);
        EditText edtNote = dialog.findViewById(R.id.edtNote);

        tvPlace.setText(place.name);
        tvDesc.setText(place.desc);
        Glide.with(context).load(place.photoPath).into(ivPlace);

        tvDesc.setOnClickListener(v -> {
            if (tvDesc.isExpanded()) tvDesc.collapse();
            else tvDesc.expand();
        });

        btLuu.setOnClickListener(v -> {
            String content = edtNote.getText().toString().trim();
            if (content.isEmpty()) {
                edtNote.setError("Hãy nhập ghi chú!");
                return;
            }
            
            noteVM.addNote(place.name, content);
            dialog.dismiss();
        });
        dialog.show();
    }
}
