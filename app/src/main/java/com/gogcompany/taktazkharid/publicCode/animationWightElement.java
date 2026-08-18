package com.gogcompany.taktazkharid.publicCode;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;

public class animationWightElement extends Animation {
    private View mView;
    private Boolean open = true;

    public animationWightElement(View view) {
        mView = view;
    }

    public void doAnimation(Boolean open){
        this.open = open;
        animationWightElement anim = this;
        anim.setDuration(500);
        mView.startAnimation(anim);
    }

    public void openElement(){
        open=true;
    }
    public void closeElement(){
        open=false;
    }

    @Override
    protected void applyTransformation(float interpolatedTime, Transformation t) {

        int mWeight;
        if (open){
            mWeight = 0 + (int)(100 * interpolatedTime);
        }
        else {
            mWeight = 100 + (int)(-100 * interpolatedTime);
        }
        doChangeSizeHeight(mWeight);

    }

    private void doChangeSizeHeight(int mWeight){
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) mView.getLayoutParams();
        params.weight = mWeight;
        mView.setLayoutParams(params);
        mView.requestLayout();
    }

    @Override
    public boolean willChangeBounds() {
        return true;
    }

}
