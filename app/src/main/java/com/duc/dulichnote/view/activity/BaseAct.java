package com.duc.dulichnote.view.activity;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewbinding.ViewBinding;

import com.duc.dulichnote.view.OnMainCallBack;

public abstract class BaseAct<T extends ViewBinding, V extends ViewModel> extends AppCompatActivity
        implements View.OnClickListener, OnMainCallBack {
    protected T binding;
    protected V viewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        viewModel = new ViewModelProvider(this).get(initViewModel());
        binding = initViewBinding();
        setContentView(binding.getRoot());
        initView();

    }

    protected abstract Class<V> initViewModel();

    protected abstract void initView();

    protected abstract T initViewBinding();

    @Override
    public void onClick(View view) {
        clickViews();
    }

    private void clickViews() {

    }
}
