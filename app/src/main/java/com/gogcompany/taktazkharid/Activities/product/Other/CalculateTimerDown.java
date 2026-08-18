package com.gogcompany.taktazkharid.Activities.product.Other;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;

import com.gogcompany.taktazkharid.publicCode.PublicCode;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class CalculateTimerDown {

    Activity activity;
    TextView txtTimerDown;
    long totalTimer;
    Timer timer;


    public CalculateTimerDown(Activity activity  , TextView txtTimerDown , long endTime){
        this.activity = activity;
        this.txtTimerDown = txtTimerDown;

        PublicCode publicCode = PublicCode.getInstance();
        long myTime =  publicCode.getMyTime();

        totalTimer = endTime - myTime;

        if (totalTimer > 0){
            startCalculater();
        }
        else {
            txtTimerDown.setVisibility(View.GONE);
        }
    }


    private void startCalculater() {

        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                totalTimer --;
                long total= totalTimer;

                int day = (int) Math.floor(total/(60*60*24));
                total -= day*60*60*24;

                int hour = (int) Math.floor(total/(60*60));
                total -= hour*60*60;

                int minute = (int) Math.floor(total/(60));
                total -= minute*60;

                int second = (int) total;

                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        setTextTimerDown(day , hour , minute , second);
                    }
                });

            }
        }, 0 , 1000);


    }


    private void setTextTimerDown(int day , int hour , int minute , int second){
        txtTimerDown.setText( txtNumTimer(day) + " : " + txtNumTimer(hour) + " : " + txtNumTimer(minute) + " : " +  txtNumTimer(second));
    }

    private String txtNumTimer(int time){
        if (time < 10){
            return "0"+time;
        }
        return String.valueOf(time);
    }


    public void cancelTimerDown(){
        if (timer != null){
            timer.cancel();
        }
    }


}
