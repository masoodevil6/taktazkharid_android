package com.gogcompany.taktazkharid.publicCode;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import com.nineoldandroids.animation.ValueAnimator;

public class AnimationChangeHeightElement{

    private final View mView;
    private final int heightElement;
    ValueAnimator valueAnimatorOpen , valueAnimatorClose;
    public AnimationChangeHeightElement(View view) {
        mView = view;

        ViewGroup parent = (ViewGroup) mView.getParent();
        heightElement = parent.getHeight();


        valueAnimatorOpen = ValueAnimator.ofInt(0 , 100);
        valueAnimatorOpen.setDuration(250);
        valueAnimatorOpen.setRepeatMode(Animation.RESTART);
        valueAnimatorOpen.setInterpolator(new LinearInterpolator());

        valueAnimatorClose = ValueAnimator.ofFloat(100 , 0);
        valueAnimatorOpen.setDuration(250);
        valueAnimatorOpen.setRepeatMode(Animation.RESTART);
        valueAnimatorOpen.setInterpolator(new LinearInterpolator());

    }


    public void doActionAnimation(Boolean goOpening){
        if (goOpening){
            openElement();
        }
        else {
            closeElement();
        }
    }

    private void openElement(){
        valueAnimatorOpen.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                int newHeight = 0 + ((heightElement * (int) animation.getAnimatedValue())/100);
                doChangeSizeHeight(newHeight);
            }
        });
        valueAnimatorOpen.start();
    }
    private void closeElement(){
        valueAnimatorOpen.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                int newHeight = heightElement - ((heightElement * (int) animation.getAnimatedValue())/100);
                doChangeSizeHeight(newHeight);
            }
        });
        valueAnimatorOpen.start();
    }

    private void doChangeSizeHeight(int newHeight){
        ViewGroup.LayoutParams params = mView.getLayoutParams();
        params.height = newHeight;
        mView.setLayoutParams(params);
    }

}