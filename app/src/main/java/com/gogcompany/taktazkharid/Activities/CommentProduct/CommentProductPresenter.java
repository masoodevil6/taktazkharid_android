package com.gogcompany.taktazkharid.Activities.CommentProduct;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.provider.MediaStore;
import android.view.View;

import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionOne.FragmentSteppersNavigationOneView;
import com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionThree.FragmentSteppersNavigationThreeContract;
import com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionThree.FragmentSteppersNavigationThreeView;
import com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionTwo.FragmentSteppersNavigationTwoView;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelListDataComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;
import com.gogcompany.taktazkharid.publicCode.NavLayout.LayoutListNav;
import com.gogcompany.taktazkharid.publicCode.PublicCodeFragmentManager;

public class CommentProductPresenter implements CommentProductContract.CommentProductPresenter {

    private final String BACK_STACK_FRAGMENT_STEP_TWO_COMMENT  = "STEP_TWO_SUBMIT_COMMENT";

    CommentProductContract.CommentProductView view;
    CommentProductModel commentProductModel;

    LoadingDataLayout loadingDataLayout;
    PublicCodeFragmentManager publicCodeFragmentManager;

    FragmentSteppersNavigationTwoView fragmentSteppersNavigationTwo;

    Context context;
    String productNum;
    FragmentManager fragmentManager;
    View checkNet , listNav;
    public CommentProductPresenter(Context context , String productNum , FragmentManager  fragmentManager ,
                                   View checkNet , View listNav){
        this.context = context;
        this.productNum = productNum;
        this.fragmentManager = fragmentManager;
        this.checkNet = checkNet;
        this.listNav = listNav;
    }

    @Override
    public void onAttach(CommentProductContract.CommentProductView view) {
        this.view = view;
        commentProductModel = new CommentProductModel(context , productNum);

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetDataCommentProduct();
            }
        });
    }

    private void setOnGetDataCommentProduct() {
        commentProductModel.setOnGetDataCommentProduct(new CommentProductModel.OnGetDataCommentProduct() {
            @Override
            public void onGetData(ModelResultGetDataCommentProduct data) {
                new LayoutListNav(context , listNav , data.getNav());
                checkDataCommentProduct(data);
                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void onGetError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }



    private void checkDataCommentProduct(ModelResultGetDataCommentProduct data){
        boolean existComment = false;
        if (data.getDataComment().getCommentId() > 0){
            existComment = true;
        }

        view.checkExistCommentSubmitted(existComment);

        publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.frameLayout_productCommentActivity_fragmentComment);

        if (existComment){
            onFinishFragmentSubmittedComment(data);
        }
        else {
            onStartFragmentForSubmitComment(data);
        }
    }




    private void onStartFragmentForSubmitComment(ModelResultGetDataCommentProduct data){
        FragmentSteppersNavigationOneView fragmentSteppersNavigationOneView =
                new FragmentSteppersNavigationOneView(context, data,
                        new FragmentSteppersNavigationOneView.OnSubmitDataCommentClient() {
                            @Override
                            public void onSendData(ModelListDataComment modelListDataComment) {
                                onGotoFragmentForUploadPicComment(modelListDataComment);
                                view.gotoNextStep();
                            }
                        });

        publicCodeFragmentManager.commitFragment(fragmentSteppersNavigationOneView , "");
    }





    private void onGotoFragmentForUploadPicComment(ModelListDataComment modelListDataComment ){

        fragmentSteppersNavigationTwo = new FragmentSteppersNavigationTwoView(
                modelListDataComment,
                new FragmentSteppersNavigationTwoView.OnRequestChoosePicFromActivity() {

                    @Override
                    public void onGetPermissionGetPicFromGallery(String[] permissions,  int RequestPermissionCod) {
                        view.onGetPermissionGetPicFromGallery(permissions , RequestPermissionCod);
                    }

                    @Override
                    public void onChoosePicFromGallery() {
                        requestGetPicFromGallery();
                    }

                    @Override
                    public void onFinishData(ModelResultGetDataCommentProduct data) {
                        onFinishFragmentSubmittedComment(data);
                        view.gotoNextStep();
                    }
                });

        publicCodeFragmentManager.commitFragment(fragmentSteppersNavigationTwo , BACK_STACK_FRAGMENT_STEP_TWO_COMMENT);

    }

    @SuppressLint("IntentReset")
    private void requestGetPicFromGallery() {

        Intent intent = new Intent(
                Intent.ACTION_GET_CONTENT ,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI
        );
        intent.setType("image/*");
        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
        view.requestGetPicFromGallery(intent);
    }

    @Override
    public void sendDataListChoosePicFormGallery(Intent data) {
        fragmentSteppersNavigationTwo.getListPicSelectedFromGallery(data);
    }





    private void onFinishFragmentSubmittedComment(ModelResultGetDataCommentProduct dataComment){
        publicCodeFragmentManager.deleteBackStackFragment(BACK_STACK_FRAGMENT_STEP_TWO_COMMENT);
        FragmentSteppersNavigationThreeView fragmentSteppersNavigationThreeView = new FragmentSteppersNavigationThreeView(context , dataComment);
        publicCodeFragmentManager.commitFragment(fragmentSteppersNavigationThreeView , "");
    }


    @Override
    public void onDetach() {
        view = null;
    }


}
