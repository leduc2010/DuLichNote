package com.duc.dulichnote.view.fragment;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.duc.dulichnote.R;
import com.duc.dulichnote.databinding.SplashFrgBinding;
import com.duc.dulichnote.viewmodel.BaseViewModel;

public class SplashFrg extends BaseFrg<SplashFrgBinding, BaseViewModel> {
    @Override
    protected Class<BaseViewModel> getClassViewModel() {
        return BaseViewModel.class;
    }

    @Override
    protected void initView() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                goToHome();
            }
        }, 2000);
    }

    private void goToHome() {
        NavController navController = NavHostFragment.findNavController(this);
        navController.navigate(R.id.action_splash_to_homeFrg);
    }

    @Override
    protected SplashFrgBinding initViewBinding(LayoutInflater inflater, ViewGroup container) {
        return SplashFrgBinding.inflate(getLayoutInflater());
    }
}
