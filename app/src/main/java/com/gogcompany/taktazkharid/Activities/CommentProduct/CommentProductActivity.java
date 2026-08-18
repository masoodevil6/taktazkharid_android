package com.gogcompany.taktazkharid.Activities.CommentProduct;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;

import com.aceinteract.android.stepper.StepperNavigationView;
import com.gogcompany.taktazkharid.R;

import java.util.List;


public class CommentProductActivity extends AppCompatActivity
        implements CommentProductContract.CommentProductView  {

    CommentProductPresenter commentProductPresenter;

    String productNum;

    Toolbar toolBar;
    ImageView btnBack;
    StepperNavigationView stepper;
    View checkNet , listNav;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comment_product);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {
        productNum = getIntent().getExtras().getString("productNum" , "");
    }

    private void castViews() {
        checkNet = (View) findViewById(R.id.layout_commentProductActivity_checkNet);
        listNav = (View) findViewById(R.id.layout_productActivity_listNav);
        toolBar = (Toolbar) findViewById(R.id.toolBar_productCommentActivity);
        btnBack = (ImageView) findViewById(R.id.imageView_productCommentActivity_btnBack);
        stepper = (StepperNavigationView) findViewById(R.id.stepperNavigation_productCommentActivity_stepper);
    }

    private void preparationMVP() {
        commentProductPresenter = new CommentProductPresenter(
                CommentProductActivity.this , productNum , getSupportFragmentManager() ,
                checkNet , listNav
        );
        commentProductPresenter.onAttach(this);

    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }


    @Override
    public void checkExistCommentSubmitted(boolean existComment) {
        if (existComment){
            stepper.goToNextStep();
            stepper.goToNextStep();
        }
    }

    @Override
    public void gotoNextStep() {
        stepper.goToNextStep();
    }

    @Override
    public void onBackPressed() {
        if (  stepper.getCurrentStep() > 0) {
            stepper.goToPreviousStep();
        }

        super.onBackPressed();
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onGetPermissionGetPicFromGallery(String[] permissions, int RequestPermissionCod) {
        //ActivityCompat.requestPermissions(this, permissions, RequestPermissionCod);
        requestPermissions(permissions , RequestPermissionCod);
    }



    @Override
    public void requestGetPicFromGallery(Intent intent) {
        startActivityForResult.launch(intent);
    }

    ActivityResultLauncher<Intent> startActivityForResult =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    this::onActivityResult);

    private void onActivityResult( ActivityResult result) {
        if (result.getResultCode() == AppCompatActivity.RESULT_OK && result.getData() != null) {
            Intent data = result.getData();
            commentProductPresenter.sendDataListChoosePicFormGallery(data);
        }
    }




    @Override
    protected void onDestroy() {
        commentProductPresenter.onDetach();
        super.onDestroy();
    }


}