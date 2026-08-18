package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionTwo;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListPicUploadComment;
import com.gogcompany.taktazkharid.models.Product.ModelListDataComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;

import java.util.List;
import java.util.Objects;

public class FragmentSteppersNavigationTwoView extends Fragment
        implements FragmentSteppersNavigationTwoContract.FragmentSteppersNavigationTwoView{

    View view;
    FragmentSteppersNavigationTwoPresenter fragmentSteppersNavigationTwoPresenter;

    CardView btnChoosePic , btnSubmitComment;
    RecyclerView listPic;
    TextView titleNotSelectPic , titleBtnSubmitComment;
    View checkNet;

    String titleBtnWithPic, titleBtnWithoutPic;


    ModelListDataComment modelListDataComment;
    OnRequestChoosePicFromActivity onRequestChoosePicFromActivity;
    public FragmentSteppersNavigationTwoView(
            ModelListDataComment modelListDataComment ,
            OnRequestChoosePicFromActivity onRequestChoosePicFromActivity){

        this.modelListDataComment = modelListDataComment;
        this.onRequestChoosePicFromActivity = onRequestChoosePicFromActivity;

    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(container.getContext()).inflate(R.layout.fragment_stepper_navigation_two_comment , container,false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        btnChoosePic = (CardView) view.findViewById(R.id.cardView_fragmentStepperNavigationTwo_choosePic);
        listPic = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentStepperNavigationTwo_listPic);
        titleNotSelectPic = (TextView) view.findViewById(R.id.textView_fragmentStepperNavigationTwo_titleNotSelectPic);
        btnSubmitComment = (CardView) view.findViewById(R.id.cardView_fragmentStepperNavigationTwo_btnSubmitComment);
        titleBtnSubmitComment = (TextView) view.findViewById(R.id.textView_fragmentStepperNavigationTwo_titleBtnSubmitComment);
        checkNet = (View) view.findViewById(R.id.layout_fragmentStepperNavigationTwoComment_checkNet);

        titleBtnWithPic = getContext().getString(R.string.commentProductActivity_textView_btnSubmitCommentWithPic);
        titleBtnWithoutPic = getContext().getString(R.string.commentProductActivity_textView_btnSubmitCommentWithoutPic);
    }

    private void preparationMVP() {
        fragmentSteppersNavigationTwoPresenter = new FragmentSteppersNavigationTwoPresenter(
                getContext() , modelListDataComment , checkNet
        );
        fragmentSteppersNavigationTwoPresenter.onAttach(this);
    }

    private void actionPage() {
        btnChoosePic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentSteppersNavigationTwoPresenter.chooseAndAddPicToListForComment();
            }
        });


        btnSubmitComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentSteppersNavigationTwoPresenter.submitDataCommentProduct();
            }
        });
    }




    @Override
    public void getPermissionChooseForGallery(String[] permissions , int RequestPermissionCod) {
        onRequestChoosePicFromActivity.onGetPermissionGetPicFromGallery(permissions ,  RequestPermissionCod);
    }

    @Override
    public void getPicFromGallery() {
        onRequestChoosePicFromActivity.onChoosePicFromGallery();
    }

    public void getListPicSelectedFromGallery(Intent data){
        fragmentSteppersNavigationTwoPresenter.getListPicFormGallery(data);
    }






    @Override
    public void readyRecyclerViewListPicUploadComment(RecyclerViewListPicUploadComment recyclerViewListPicUploadComment) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listPic.setLayoutManager(linearLayoutManager);
        listPic.setAdapter(recyclerViewListPicUploadComment);
    }

    @Override
    public void changeRecyclerViewListPicUploadComment(List<Uri> listUriImageSelected) {
        if (listUriImageSelected.size()>0){
            listPic.setVisibility(View.VISIBLE);
            titleNotSelectPic.setVisibility(View.GONE);
            titleBtnSubmitComment.setText(titleBtnWithPic);
        }
        else {
            listPic.setVisibility(View.GONE);
            titleNotSelectPic.setVisibility(View.VISIBLE);
            titleBtnSubmitComment.setText(titleBtnWithoutPic);
        }
    }


    @Override
    public void onFinishProcessSendData(ModelResultGetDataCommentProduct data) {
        onRequestChoosePicFromActivity.onFinishData(data);
    }



    public interface OnRequestChoosePicFromActivity{
        void onGetPermissionGetPicFromGallery(String[] permissions,  int RequestPermissionCod);
        void onChoosePicFromGallery();
        void onFinishData(ModelResultGetDataCommentProduct data);
    }

    @Override
    public void onDestroy() {
        fragmentSteppersNavigationTwoPresenter.onDetach();
        super.onDestroy();
    }
}
