package com.duc.dulichnote;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Looper;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import com.duc.dulichnote.model.Place;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.ArrayList;
import java.util.List;

public class MapManager {
    private static MapManager instance;

    private Context context;
    private GoogleMap map;
    private Location myLocation;
    private Boolean isUpdateLocation;
    private Marker myMarker;

    private List<Marker> listPlaceMarker;

    private OnMapCallBack callBack;

    public void setCallBack(OnMapCallBack callBack) {
        this.callBack = callBack;
    }

    public MapManager() {
    }

    public void initMap(Context context, GoogleMap map) {
        this.map = map;
        if (ActivityCompat.checkSelfPermission(context,
                android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_COARSE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        map.getUiSettings().setZoomControlsEnabled(true);
        map.getUiSettings().setAllGesturesEnabled(true);
        map.setOnMarkerClickListener(marker -> {
            if (marker.getTag() != null) {
                showInfo((Place) marker.getTag());
            }
            return false;
        });

        FusedLocationProviderClient client = LocationServices.getFusedLocationProviderClient(context);
        LocationRequest request = new LocationRequest.Builder
                (Priority.PRIORITY_HIGH_ACCURACY, 2000).build();

        client.requestLocationUpdates(request, new LocationCallback() {
            @Override
            public void onLocationResult(@NonNull LocationResult rs) {
                super.onLocationResult(rs);
                myLocation = rs.getLastLocation();
                showMyLocation();
            }
        }, Looper.getMainLooper());
        client.getLastLocation().addOnSuccessListener(location -> {
            if (location != null) {
                map.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 15));
            }
        });
    }

    private void showInfo(Place place) {
        callBack.markerClick(place);
    }

    public void forceShowMyLocation() {
        isUpdateLocation = true;
    }

    public void showMyLocation() {
        if (myLocation == null) return;
        if (myMarker == null) {
            MarkerOptions markerOption = new MarkerOptions();
            markerOption.title("I'm here");
            markerOption.position(new LatLng(myLocation.getLatitude(), myLocation.getLongitude()));
            markerOption.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
            myMarker = map.addMarker(markerOption);
        } else if (isUpdateLocation) {
            myMarker.setPosition(new LatLng(myLocation.getLatitude(), myLocation.getLongitude()));
            map.moveCamera(CameraUpdateFactory.newLatLngZoom(myMarker.getPosition(), 15));
            isUpdateLocation = false;
        }
    }

    public static MapManager getInstance() {
        if (instance == null) {
            instance = new MapManager();
        }
        return instance;
    }

    public void showPlaces(List<Place> listPlace) {
        if (listPlaceMarker == null) {
            listPlaceMarker = new ArrayList<>();
            for (int i = 0; i < listPlace.size(); i++) {
                Place place = listPlace.get(i);
                MarkerOptions markerOption = new MarkerOptions();
                markerOption.title(place.name);
                markerOption.position(new LatLng(place.lat, place.lgn));
                markerOption.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ROSE));
                Marker marker = map.addMarker(markerOption);
                assert marker != null;
                marker.setTag(place);
                listPlaceMarker.add(marker);
            }
        }
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(listPlaceMarker.get(0).getPosition(), 15));
    }

    public interface OnMapCallBack {
        void markerClick(Place place);
    }
}
