package com.gogcompany.taktazkharid.publicCode;

import android.content.Context;
import android.graphics.drawable.Drawable;

import androidx.core.content.ContextCompat;

import com.gogcompany.taktazkharid.R;

public class ListAvatarPanelClient {

    Context context;
    public ListAvatarPanelClient(Context context){
        this.context = context;
    }

    public Drawable getAvatarWhitAvatarId(int userAvatar) {
        Drawable drawableAvatar = null;
        switch (userAvatar) {
            case 0:
                drawableAvatar = ContextCompat.getDrawable(context, R.drawable.face_one);
                break;
            case 1:
                drawableAvatar = ContextCompat.getDrawable(context, R.drawable.face_two);
                break;
            case 2:
                drawableAvatar = ContextCompat.getDrawable(context, R.drawable.face_three);
                break;
            case 3:
                drawableAvatar = ContextCompat.getDrawable(context, R.drawable.face_four);
                break;
            case 4:
                drawableAvatar = ContextCompat.getDrawable(context, R.drawable.face_five);
                break;
            case 5:
                drawableAvatar = ContextCompat.getDrawable(context, R.drawable.face_six);
                break;
            case 6:
                drawableAvatar = ContextCompat.getDrawable(context, R.drawable.face_seven);
                break;
            case 7:
                drawableAvatar = ContextCompat.getDrawable(context, R.drawable.face_eight);
                break;
        }
        return drawableAvatar;
    }
}
