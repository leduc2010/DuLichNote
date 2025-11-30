package com.duc.dulichnote.view.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewbinding.ViewBinding;

import com.duc.dulichnote.App;
import com.duc.dulichnote.Storage;
import com.duc.dulichnote.view.OnMainCallBack;
import com.duc.dulichnote.viewmodel.BaseViewModel;


public abstract class BaseFrg<B extends ViewBinding, V extends BaseViewModel> extends Fragment implements View.OnClickListener {

    protected B binding;

    protected V viewModel;
    protected Context context;
    public OnMainCallBack callBack;

    public void setCallBack(OnMainCallBack callBack) {
        this.callBack = callBack;
    }

    protected Object data;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
        if (context instanceof OnMainCallBack) {
            callBack = (OnMainCallBack) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement OnMainCallBack");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = initViewBinding(inflater, container);
        viewModel = new ViewModelProvider(this).get(getClassViewModel());
        initView();
        return binding.getRoot();
    }

    protected abstract Class<V> getClassViewModel();

    @SuppressLint("PrivateResource")
    @Override
    public void onClick(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(context, androidx.appcompat.R.anim.abc_fade_in));
        clickView(view);
    }

    protected void clickView(View view) {
        // do nothing
    }

    protected abstract void initView();

    protected abstract B initViewBinding(LayoutInflater inflater, ViewGroup container);

    public void setData(Object data) {
        this.data = data;
    }

    public Storage getStorage() {
        return App.getInstance().getStorage();
    }

    protected void notify(String msg) {
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();
    }
}
