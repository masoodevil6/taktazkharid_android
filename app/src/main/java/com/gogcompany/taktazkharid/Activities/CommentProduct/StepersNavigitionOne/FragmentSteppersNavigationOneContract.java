package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionOne;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListNegativeSubmitComment;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListPostiveSubmitComment;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewSubmitParamComment;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.gogcompany.taktazkharid.models.Product.ModelListDataComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultOfferComment;

import java.util.List;

public interface FragmentSteppersNavigationOneContract {
    interface FragmentSteppersNavigationOneView extends BaseView{
        void readyRecyclerViewSubmitParamComment(RecyclerViewSubmitParamComment recyclerViewSubmitParamComment);
        void readyListOfferComment(List<String> offerComment);
        void readyRecyclerViewListPostiveSubmitComment(RecyclerViewListPostiveSubmitComment recyclerViewListPostiveSubmitComment);
        void readyRecyclerViewListNegativeSubmitComment(RecyclerViewListNegativeSubmitComment recyclerViewListNegativeSubmitComment);
        void submitDataCommentClient(ModelListDataComment modelListDataComment);
    }
    interface FragmentSteppersNavigationOnePresenter extends BasePresenter<FragmentSteppersNavigationOneView>{
        void submitDataCommentClient(int OfferSelected , String titleComment , String TextComment);
    }
}
