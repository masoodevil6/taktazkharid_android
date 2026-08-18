package com.gogcompany.taktazkharid.Activities.product.DialogFragment;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.PublicCode;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class DialogFragmentShareProduct extends BottomSheetDialogFragment {

    PublicCode publicCode;

    View view;
    CardView copyLink , shareLinkWhatsUp , shareLinkMessage , shareLinkFacebook , shareLinkTwitter , shareLinkTelegram;

    Context context;
    String urlShare;
    public DialogFragmentShareProduct(Context context , String urlShare){
        this.context = context;
        this.urlShare = urlShare;
        publicCode = PublicCode.getInstance(context);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view =inflater.inflate(R.layout.dialog_fragment_share_product , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        actionPage();
    }

    private void castViews() {

        copyLink = (CardView) view.findViewById(R.id.cardView_dialogFragmentShareProduct_copyLink);
        shareLinkWhatsUp = (CardView) view.findViewById(R.id.cardView_dialogFragmentShareProduct_shareLinkWhatsUp);
        shareLinkMessage = (CardView) view.findViewById(R.id.cardView_dialogFragmentShareProduct_shareLinkMessage);
        shareLinkFacebook = (CardView) view.findViewById(R.id.cardView_dialogFragmentShareProduct_shareLinkFacebook);
        shareLinkTwitter = (CardView) view.findViewById(R.id.cardView_dialogFragmentShareProduct_shareLinkTwitter);

    }

    private void actionPage() {

        copyLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setLinkToClipBoard();
            }
        });

        shareLinkWhatsUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setLinkShareInWhatsUp();
            }
        });

        shareLinkMessage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setLinkShareInMessage();
            }
        });


        shareLinkFacebook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setLinkShareInFacebook();
            }
        });


        shareLinkTwitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setLinkShareInTwitter();
            }
        });




    }


    private void setLinkToClipBoard(){
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("clip board link product", urlShare);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(context, context.getString(R.string.succLinkCopyInClipBoard), Toast.LENGTH_SHORT).show();
    }

    private void setLinkShareInWhatsUp(){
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

    private void setLinkShareInMessage(){
        String smsBody = urlShare;
        Intent sendIntent = new Intent(Intent.ACTION_VIEW);
        sendIntent.putExtra("sms_body", smsBody);
        sendIntent.setType("vnd.android-dir/mms-sms");
        context.startActivity(sendIntent);
    }

    private void setLinkShareInFacebook(){

        Intent faIntent = new Intent(Intent.ACTION_SEND);
        faIntent.setType("text/plain");
        faIntent.setPackage("com.facebook.katana");
        if (faIntent != null) {
            faIntent.putExtra(Intent.EXTRA_TEXT, urlShare);
            context.startActivity(Intent.createChooser(faIntent, "Share with"));
        } else{
            Toast.makeText(context, "facebook not Installed", Toast.LENGTH_SHORT).show();
        }

    }

    private void setLinkShareInTwitter(){

        Intent faIntent = new Intent(Intent.ACTION_SEND);
        faIntent.setType("text/plain");
        faIntent.setPackage("com.twitter.android");
        if (faIntent != null) {
            faIntent.putExtra(Intent.EXTRA_TEXT, urlShare);
            context.startActivity(Intent.createChooser(faIntent, "Share with"));
        } else{
            Toast.makeText(context, "twitter not Installed", Toast.LENGTH_SHORT).show();
        }

    }


}
