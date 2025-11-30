package com.duc.dulichnote.view.activity;

import android.Manifest;
import android.content.pm.PackageManager;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.duc.dulichnote.R;
import com.duc.dulichnote.databinding.ActivityMainBinding;
import com.duc.dulichnote.viewmodel.BaseViewModel;
import com.duc.dulichnote.viewmodel.MainVM;

public class MainActivity extends BaseAct<ActivityMainBinding, MainVM> {

    @Override
    protected Class<MainVM> initViewModel() {
        return MainVM.class;
    }

    @Override
    protected void initView() {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            NavigationUI.setupWithNavController(binding.bottomNav, navController);
            navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
                if (destination.getId() == R.id.splashFrg) {
                    binding.bottomNav.setVisibility(android.view.View.GONE);
                } else {
                    binding.bottomNav.setVisibility(android.view.View.VISIBLE);
                }
            });
        }
    }

    @Override
    protected ActivityMainBinding initViewBinding() {
        return ActivityMainBinding.inflate(getLayoutInflater());
    }

    @Override
    public void checkMapPermission() {
        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION}, 1);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults, int deviceId) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults, deviceId);
        if (requestCode == 1) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Please accept this permission to show map!!", Toast.LENGTH_SHORT).show();
                checkMapPermission();
            }
        }
    }
}