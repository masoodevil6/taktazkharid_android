package com.gogcompany.taktazkharid.Activities.CommentProduct;

import android.content.Intent;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface CommentProductContract {
    interface CommentProductView extends BaseView{
        void checkExistCommentSubmitted(boolean existComment);
        void gotoNextStep();
        void onGetPermissionGetPicFromGallery(String[] permissions,  int RequestPermissionCod);
        void requestGetPicFromGallery(Intent intent);
    }
    interface CommentProductPresenter extends BasePresenter<CommentProductView>{
        void sendDataListChoosePicFormGallery(Intent data);
    }
}
