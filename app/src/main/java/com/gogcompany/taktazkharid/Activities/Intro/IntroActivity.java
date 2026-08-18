package com.gogcompany.taktazkharid.Activities.Intro;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.LoadingCustom;

public class IntroActivity extends AppCompatActivity
        implements IntroContract.IntroView {

    IntroPresenter introPresenter;
    ImageView logo , logoText;
    LinearLayout formCheckInternet , btnRefreshCheck;

    View loadingInternet;
    LoadingCustom loadingCustom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        castViews();
        preparationMVP();

    }


    private void preparationMVP() {
        introPresenter = new IntroPresenter(IntroActivity.this);
        introPresenter.onAttach(this);
    }


    private void castViews() {
        logo = (ImageView) findViewById(R.id.imageView_introActivity_logo);
        logoText = (ImageView) findViewById(R.id.imageView_introActivity_logoText);
        formCheckInternet = (LinearLayout) findViewById(R.id.linearLayout_introActivity_formCheckInternet);
        btnRefreshCheck = (LinearLayout) findViewById(R.id.linearLayout_introActivity_btnRefreshCheck);

        loadingInternet = (View) findViewById(R.id.progress_introActivity_loadingInternet);
        loadingCustom = new LoadingCustom(IntroActivity.this , loadingInternet);
    }


    @Override
    public void getAnimationLogo(Animation animation) {
        logo.setAnimation(animation);
        logoText.setAnimation(animation);
        animation.start();
    }

    @Override
    public void isConnectedInternet() {
        formCheckInternet.setVisibility(View.GONE);
        loadingInternet.setVisibility(View.VISIBLE);
        loadingCustom.showLoadingLayout();
    }

    @Override
    public void isDisconnectedInternet() {
        formCheckInternet.setVisibility(View.VISIBLE);
        loadingInternet.setVisibility(View.GONE);
        loadingCustom.cancelAnimationLoading();
        btnRefreshCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                introPresenter.checkStateInternet();
            }
        });
    }

    @Override
    protected void onDestroy() {
        introPresenter.onDetach();
        super.onDestroy();
    }

}