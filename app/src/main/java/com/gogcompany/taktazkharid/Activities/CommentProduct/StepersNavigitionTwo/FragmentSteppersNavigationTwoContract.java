package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionTwo;

import android.content.Intent;
import android.net.Uri;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListPicUploadComment;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;

import java.util.List;

public interface FragmentSteppersNavigationTwoContract {
    interface FragmentSteppersNavigationTwoView extends BaseView{
        void readyRecyclerViewListPicUploadComment(RecyclerViewListPicUploadComment recyclerViewListPicUploadComment);
        void getPermissionChooseForGallery(String[] permissions , int RequestPermissionCod);
        void getPicFromGallery();
        void changeRecyclerViewListPicUploadComment(List<Uri> listUriImageSelected);
        void onFinishProcessSendData(ModelResultGetDataCommentProduct data);
    }
    interface FragmentSteppersNavigationTwoPresenter extends BasePresenter<FragmentSteppersNavigationTwoView>{
        void chooseAndAddPicToListForComment();
        void getListPicFormGallery(Intent data);
        void submitDataCommentProduct();
    }
}
