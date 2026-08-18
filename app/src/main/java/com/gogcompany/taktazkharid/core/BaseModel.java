package com.gogcompany.taktazkharid.core;

import android.content.Context;
import android.content.SharedPreferences;

import com.gogcompany.taktazkharid.publicCode.PublicCode;

import static com.gogcompany.taktazkharid.core.G.clientIsLogin;

public class BaseModel {

    Context context;
    public BaseModel(Context context){
        this.context = context;
    }

    protected String[] getDataLastLogin(){
        SharedPreferences sharedPreferences = context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
        String email = sharedPreferences.getString("clientEmail" , "");
        String token = sharedPreferences.getString("clientToken" , "");
        return new String[]{email, token};
    }

    public void setupDataLogin(String clientEmail , String clientToken){
        SharedPreferences sharedPreferences = context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("clientEmail" , clientEmail)
                .putString("clientToken" , clientToken)
                .apply();
    }

    protected void existFromPanelClient(){
        SharedPreferences sharedPreferences = context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("clientEmail" , "")
                .putString("clientToken" , "")
                .apply();
        clientIsLogin = false;
    }


    public long getCookieBasket(){
        SharedPreferences sharedPreferences = context.getSharedPreferences("otherData" , Context.MODE_PRIVATE);
        long geyCookie = sharedPreferences.getLong("myCookie" , 0);
        if (geyCookie > 0){
            return geyCookie;
        }
        else {
            PublicCode publicCode = PublicCode.getInstance();
            long newCookie = publicCode.getMyTime();
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putLong("myCookie", newCookie);
            editor.apply();

            return newCookie;
        }
    }




}
