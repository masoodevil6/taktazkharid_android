package com.gogcompany.taktazkharid.Activities.Intro;

import android.view.animation.Animation;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface IntroContract{

    interface IntroView extends BaseView {
        void getAnimationLogo(Animation animation);
        void isConnectedInternet();
        void isDisconnectedInternet();
    }

    interface IntroPresenter extends BasePresenter<IntroView> {
        void createAnimationLogo();
        void checkStateInternet();
    }
}
