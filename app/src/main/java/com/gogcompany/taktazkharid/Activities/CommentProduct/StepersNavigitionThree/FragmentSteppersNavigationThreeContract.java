package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionThree;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListCommentProperty;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListParamsCommentClient;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.gogcompany.taktazkharid.models.Product.ModelCommentProperty;
import com.gogcompany.taktazkharid.models.Product.ModelResultGalleryCommentSubmittedForProduct;

import java.util.List;

public interface FragmentSteppersNavigationThreeContract {
    interface FragmentSteppersNavigationThreeView extends BaseView{
        void readyRecyclerViewListParamsCommentClient(RecyclerViewListParamsCommentClient recyclerViewListParamsCommentClient);
        void readyRecyclerViewListCommentPostive(List<ModelCommentProperty> listPostive ,RecyclerViewListCommentProperty recyclerViewListCommentProperty);
        void readyRecyclerViewListCommentNegative(List<ModelCommentProperty> listNegative ,RecyclerViewListCommentProperty recyclerViewListCommentProperty);
        void readyImageSliderGalleyComment(List<ModelResultGalleryCommentSubmittedForProduct> listGallery , SliderAdapterGalleryCommentSubmitted sliderAdapterGalleryCommentSubmitted);
    }
    interface FragmentSteppersNavigationThreePresenter extends BasePresenter<FragmentSteppersNavigationThreeView>{

    }
}
