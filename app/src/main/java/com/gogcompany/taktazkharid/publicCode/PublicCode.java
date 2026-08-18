package com.gogcompany.taktazkharid.publicCode;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.icu.text.NumberFormat;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.core.graphics.ColorUtils;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PublicCode {
    private static PublicCode publicCode;

    Context context;
    private PublicCode(Context context){
        this.context = context;
    }
    private PublicCode(){
    }

    public static PublicCode getInstance(Context context){
        if (publicCode == null){
            publicCode = new PublicCode(context);
        }
        return publicCode;
    }
    public static PublicCode getInstance(){
        if (publicCode == null){
            publicCode = new PublicCode();
        }
        return publicCode;
    }




    @RequiresApi(api = Build.VERSION_CODES.N)
    public String numberFormat(int amount){
        return NumberFormat.getNumberInstance(Locale.US).format(amount);
    }




    public Bitmap getBitMapFromUrl(String imageuri){
        HttpURLConnection connection=null;
        try {
            URL url=new URL(imageuri);
            connection= (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream is=connection.getInputStream();
            Bitmap mybitmap= BitmapFactory.decodeStream(is);
            return mybitmap;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }


    public boolean isDark(int color) {
        return ColorUtils.calculateLuminance(color) < 0.5;
    }


    public long getMyTime(){
        return new Date().getTime()/1000;
    }






    public void copyLinkInClipBoard(String label , String urlShare){
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText(label, urlShare);
        clipboard.setPrimaryClip(clip);
    }

    public void copyLinkShareInWhatsUp(String urlShare){

        Intent waIntent = new Intent(Intent.ACTION_SEND);
        waIntent.setType("text/plain");
        waIntent.setPackage("com.whatsapp");
        if (waIntent != null) {
            waIntent.putExtra(Intent.EXTRA_TEXT, urlShare);
            context.startActivity(Intent.createChooser(waIntent, "Share with"));
        } else{
            Toast.makeText(context, "WhatsApp not Installed", Toast.LENGTH_SHORT).show();
        }
    }

    public void copyLinkShareInMessage(String urlShare){

        String smsBody = urlShare;
        Intent sendIntent = new Intent(Intent.ACTION_VIEW);
        sendIntent.putExtra("sms_body", smsBody);
        sendIntent.setType("vnd.android-dir/mms-sms");
        context.startActivity(sendIntent);

    }





    public void drawTriangleTop(Canvas canvas, Paint paint , int x, int y, int width) {

        int halfWidth = width / 2;

        Path path = new Path();
        path.moveTo(x, y - halfWidth); // Top
        path.lineTo(x - halfWidth, y + halfWidth); // Bottom left
        path.lineTo(x + halfWidth, y + halfWidth); // Bottom right
        path.lineTo(x, y - halfWidth); // Back to Top
        path.close();

        canvas.drawPath(path, paint);
    }

    public void drawTriangleBottom(Canvas canvas, Paint paint , int x, int y, int width) {

        int halfWidth = width / 2;

        Path path = new Path();
        path.moveTo(x, y + halfWidth); // Top
        path.lineTo(x - halfWidth, y - halfWidth); // Bottom left
        path.lineTo(x + halfWidth, y - halfWidth); // Bottom right
        path.lineTo(x, y + halfWidth); // Back to Top
        path.close();

        canvas.drawPath(path, paint);
    }

    public void drawVerticalLine(Canvas canvas, Paint paint , int x, int y) {

        canvas.drawLine(x , 0 , x , y , paint);

    }










    ///// ==============================
    public boolean checkLanguageStringFa(String input){
        String pat = "[A-Za-z0-9\\s+=_*/.><!#%$^&()|\":'{},]";
        Pattern pattern = Pattern.compile(pat);
        Matcher matcher = pattern.matcher(input);

        return  !matcher.matches();
    }

    /*public boolean checkFormatEmail(String input){
        //String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        String regex = "^([\\w-\\.]{3,}@(?!gmail.com)(?!yahoo.com)(?!hotmail.com)([\\w-]+\\.)+com)?$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        return  matcher.matches();
    }*/


}
