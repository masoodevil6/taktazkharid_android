package com.gogcompany.taktazkharid.Activities.Intro;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import com.gogcompany.taktazkharid.BroadCast.BroadCastCheckInternet;
import com.gogcompany.taktazkharid.Activities.Home.HomeActivity;
import com.gogcompany.taktazkharid.R;

public class IntroPresenter implements IntroContract.IntroPresenter {

    IntroContract.IntroView view;
    IntroModel introModel;

    BroadCastCheckInternet broadCastCheckInternet;
    Context context;

    public IntroPresenter(Context context){
        this.context = context;
    }


    @Override
    public void onAttach(IntroContract.IntroView view) {
        this.view = view;
        introModel = new IntroModel(context);
        createAnimationLogo();
        checkStateInternet();
    }


    @Override
    public void createAnimationLogo() {
        Animation animationShowLogo = AnimationUtils.loadAnimation(context , R.anim.anim_show_logo_left_to_right);
        view.getAnimationLogo(animationShowLogo);
    }


    @Override
    public void checkStateInternet() {
        broadCastCheckInternet = new BroadCastCheckInternet();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(broadCastCheckInternet , intentFilter);
        broadCastCheckInternet.setOnCheckStateInternet(new BroadCastCheckInternet.OnCheckStateInternet() {
            @Override
            public void isConnected() {
                view.isConnectedInternet();

                introModel.getStateConnectedClient(new IntroModel.OnGetStateConnectedClient() {
                    @Override
                    public void onCheckedFinish() {
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                Intent intent = new Intent(context , HomeActivity.class);
                                context.startActivity(intent);
                                ((Activity) context).finish();
                            }
                        }, 1000);
                    }

                    @Override
                    public void onGetError() {
                        context.unregisterReceiver(broadCastCheckInternet);
                        view.isDisconnectedInternet();
                    }
                });

            }

            @Override
            public void isDisconnected() {
                context.unregisterReceiver(broadCastCheckInternet);
                view.isDisconnectedInternet();
            }
        });
    }

    @Override
    public void onDetach() {
        context.unregisterReceiver(broadCastCheckInternet);
        this.view= null;
    }
}
