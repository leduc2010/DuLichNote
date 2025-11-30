package com.duc.dulichnote.view.fragment;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.lifecycle.ViewModelProvider;

import com.duc.dulichnote.adapter.VAdapter;
import com.duc.dulichnote.databinding.HomeFrgBinding;
import com.duc.dulichnote.viewmodel.HomeVM;
import com.duc.dulichnote.viewmodel.MainVM;

public class HomeFrg extends BaseFrg<HomeFrgBinding, HomeVM> {
    VAdapter adapter;

    @Override
    protected Class<HomeVM> getClassViewModel() {
        return HomeVM.class;
    }

    @Override
    protected void initView() {
        MainVM mainVM = new ViewModelProvider(requireActivity()).get(MainVM.class);
        try {
            viewModel.loadListPlace(context.getAssets().open("DanhLam.txt"));
            mainVM.setListPlace(viewModel.getListPlace());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        adapter = new VAdapter(context, viewModel.getListPlace());
        binding.vpPlaces.setAdapter(adapter);
        callBack.checkMapPermission();
    }

    @Override
    protected HomeFrgBinding initViewBinding(LayoutInflater inflater, ViewGroup container) {
        return HomeFrgBinding.inflate(getLayoutInflater());
    }
}
