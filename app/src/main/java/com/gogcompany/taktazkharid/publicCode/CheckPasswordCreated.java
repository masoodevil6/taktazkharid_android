package com.gogcompany.taktazkharid.publicCode;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.core.content.res.ResourcesCompat;

import com.gogcompany.taktazkharid.R;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CheckPasswordCreated {

    EditText valuePassword , repeatPassword;
    ImageView paramOne , paramTwo , paramThree , paramFour , paramFive , paramSix;
    TextView txtParamOne , txtParamTwo , txtParamThree , txtParamFour , txtParamFive , txtParamSix;
    Drawable tik , notCurrent;
    int green , red;

    Context context;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public CheckPasswordCreated(Context context, View view){
        this.context = context;
        valuePassword = (EditText) view.findViewById(R.id.editText_layoutCheckPasswordCreated_valuePassword);
        repeatPassword = (EditText) view.findViewById(R.id.editText_layoutCheckPasswordCreated_repeatPassword);

        paramOne = (ImageView) view.findViewById(R.id.imageView_layoutCheckPasswordCreated_paramOne);
        txtParamOne = (TextView) view.findViewById(R.id.textView_layoutCheckPasswordCreated_paramOne);

        paramTwo = (ImageView) view.findViewById(R.id.imageView_layoutCheckPasswordCreated_paramTwo);
        txtParamTwo = (TextView) view.findViewById(R.id.textView_layoutCheckPasswordCreated_paramTwo);

        paramThree = (ImageView) view.findViewById(R.id.imageView_layoutCheckPasswordCreated_paramThree);
        txtParamThree = (TextView) view.findViewById(R.id.textView_layoutCheckPasswordCreated_paramThree);

        paramFour = (ImageView) view.findViewById(R.id.imageView_layoutCheckPasswordCreated_paramFour);
        txtParamFour = (TextView) view.findViewById(R.id.textView_layoutCheckPasswordCreated_paramFour);

        paramFive = (ImageView) view.findViewById(R.id.imageView_layoutCheckPasswordCreated_paramFive);
        txtParamFive = (TextView) view.findViewById(R.id.textView_layoutCheckPasswordCreated_paramFive);

        paramSix = (ImageView) view.findViewById(R.id.imageView_layoutCheckPasswordCreated_paramSix);
        txtParamSix = (TextView) view.findViewById(R.id.textView_layoutCheckPasswordCreated_paramSix);

        tik = context.getDrawable(R.drawable.icon_tik_green);
        notCurrent = context.getDrawable(R.drawable.icon_not_current_red);

        green = ResourcesCompat.getColor(context.getResources() , R.color.lightGreen_400 , null);
        red = ResourcesCompat.getColor(context.getResources() , R.color.red_400 , null);

        valuePassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String password = valuePassword.getText().toString();
                checkParamOnePassword(password);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }



    @RequiresApi(api = Build.VERSION_CODES.M)
    public String checkPasswordInserted(){
        boolean checkPattern = true;
        String password = valuePassword.getText().toString();
        PopUpWindowMassage popUpWindowMassage = new PopUpWindowMassage(context);
        checkPattern = checkParamOnePassword(password);

        if (checkPattern){
            String repeatPass = repeatPassword.getText().toString();
            if (!repeatPass.equals("")){
                if (password.equals(repeatPass)){
                    return password;
                }
                else {
                    popUpWindowMassage.showMassage(context.getString(R.string.errorRepeatPasswordCreated));
                    return "";
                }
            }
            else {
                popUpWindowMassage.showMassage(context.getString(R.string.errorEmptyRepeatPasswordCreated));
                return "";
            }
        }
        else {
            popUpWindowMassage.showMassage(context.getString(R.string.errorPasswordCreated));
            return "";
        }
    }

    private boolean checkParamOnePassword(String password){
        String pat = ".*[a-zA-Z]{1,}.*";
        Pattern pattern = Pattern.compile(pat);
        Matcher matcher = pattern.matcher(password);
        boolean checkPattern = checkParamTwoPassword(password);
        if (matcher.matches()){
            paramOne.setImageDrawable(tik);
            txtParamOne.setTextColor(green);
            return checkPattern;
        }

        else {
            paramOne.setImageDrawable(notCurrent);
            txtParamOne.setTextColor(red);
            return false;
        }

    }

    private boolean checkParamTwoPassword(String password){
        String pat = ".*[0-9]{1,}.*";
        Pattern pattern = Pattern.compile(pat);
        Matcher matcher = pattern.matcher(password);
        boolean checkPattern = checkParamThreePassword(password);
        if (matcher.matches()){
            paramTwo.setImageDrawable(tik);
            txtParamTwo.setTextColor(green);
            return checkPattern;
        }
        else {
            paramTwo.setImageDrawable(notCurrent);
            txtParamTwo.setTextColor(red);
            return false;
        }
    }

    private boolean checkParamThreePassword(String password) {
        String pat = ".*@.*";
        Pattern pattern = Pattern.compile(pat);
        Matcher matcher = pattern.matcher(password);
        boolean checkPattern = checkParamFourPassword(password);
        if (matcher.matches()){
            paramThree.setImageDrawable(tik);
            txtParamThree.setTextColor(green);
            return checkPattern;
        }
        else {
            paramThree.setImageDrawable(notCurrent);
            txtParamThree.setTextColor(red);
            return false;
        }
    }

    private boolean checkParamFourPassword(String password) {
        String pat = "[\\w\\@]{8,}";
        Pattern pattern = Pattern.compile(pat);
        Matcher matcher = pattern.matcher(password);
        boolean checkPattern = checkParamFivePassword(password);
        if (matcher.matches()){
            paramFour.setImageDrawable(tik);
            txtParamFour.setTextColor(green);
            return checkPattern;
        }
        else {
            paramFour.setImageDrawable(notCurrent);
            txtParamFour.setTextColor(red);
            return false;
        }
    }

    private boolean checkParamFivePassword(String password) {
        String pat = ".*[\\s+=_*/.><!#%$^&()|\":'{},].*";
        Pattern pattern = Pattern.compile(pat);
        Matcher matcher = pattern.matcher(password);
        boolean checkPattern = checkParamSixPassword(password);
        if (!matcher.matches()){
            paramFive.setImageDrawable(tik);
            txtParamFive.setTextColor(green);
            return checkPattern;
        }
        else {
            paramFive.setImageDrawable(notCurrent);
            txtParamFive.setTextColor(red);
            return false;
        }
    }

    private boolean checkParamSixPassword(String password) {
        String pat = ".*[^a-zA-Z0-9\\@].*";
        Pattern pattern = Pattern.compile(pat);
        Matcher matcher = pattern.matcher(password);
        if (!matcher.matches()){
            paramSix.setImageDrawable(tik);
            txtParamSix.setTextColor(green);
            return true;
        }
        else {
            paramSix.setImageDrawable(notCurrent);
            txtParamSix.setTextColor(red);
            return false;
        }
    }


}
