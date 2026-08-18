package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionThree;

import android.content.Context;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListCommentProperty;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListParamsCommentClient;
import com.gogcompany.taktazkharid.models.Product.ModelCommentProperty;
import com.gogcompany.taktazkharid.models.Product.ModelResultCommentNegative;
import com.gogcompany.taktazkharid.models.Product.ModelResultCommentParams;
import com.gogcompany.taktazkharid.models.Product.ModelResultCommentPostive;
import com.gogcompany.taktazkharid.models.Product.ModelResultGalleryCommentSubmittedForProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;

import java.util.ArrayList;
import java.util.List;

public class FragmentSteppersNavigationThreePresenter implements FragmentSteppersNavigationThreeContract.FragmentSteppersNavigationThreePresenter {

    FragmentSteppersNavigationThreeContract.FragmentSteppersNavigationThreeView view;
    FragmentSteppersNavigationThreeModel fragmentSteppersNavigationThreeModel;

    Context context;
    ModelResultGetDataCommentProduct dataComment;
    public FragmentSteppersNavigationThreePresenter(Context context , ModelResultGetDataCommentProduct dataComment){
        this.context = context;
        this.dataComment = dataComment;
    }

    @Override
    public void onAttach(FragmentSteppersNavigationThreeContract.FragmentSteppersNavigationThreeView view) {
        this.view = view;
        fragmentSteppersNavigationThreeModel = new FragmentSteppersNavigationThreeModel(context);

        readyRecyclerViewListParamsCommentClient();
        readyRecyclerViewListCommentPostive();
        readyRecyclerViewListCommentNegative();
        readyImageSliderGalleyComment();

    }


    private void readyRecyclerViewListParamsCommentClient() {
        List<ModelResultCommentParams> params = dataComment.getDataComment().getParams();
        RecyclerViewListParamsCommentClient recyclerViewListParamsCommentClient = new RecyclerViewListParamsCommentClient(context , params);
        view.readyRecyclerViewListParamsCommentClient(recyclerViewListParamsCommentClient);
    }


    public void readyRecyclerViewListCommentPostive(){

        List<ModelResultCommentPostive> listPostiveString = dataComment.getDataComment().getCommentPostives();
        List<ModelCommentProperty> listPostive = new ArrayList<>();
        for (int i=0 ; i<listPostiveString.size() ; i++){
            if(!listPostiveString.get(i).getCommentPostiveText().equals("")){
                ModelCommentProperty itemPostive = new ModelCommentProperty();
                itemPostive.setTitleProperty(listPostiveString.get(i).getCommentPostiveText());
                itemPostive.setPostiveProperty(true);
                listPostive.add(itemPostive);
            }
        }

        RecyclerViewListCommentProperty recyclerViewListCommentProperty = new RecyclerViewListCommentProperty(context , listPostive);
        view.readyRecyclerViewListCommentPostive( listPostive , recyclerViewListCommentProperty);
    }

    public void readyRecyclerViewListCommentNegative(){

        List<ModelResultCommentNegative> listNegativeString = dataComment.getDataComment().getCommentNegative();
        List<ModelCommentProperty> listNegative = new ArrayList<>();
        for (int i=0 ; i<listNegativeString.size() ; i++){
            if(!listNegativeString.get(i).getCommentNegativeText().equals("")){
                ModelCommentProperty itemNegative = new ModelCommentProperty();
                itemNegative.setTitleProperty(listNegativeString.get(i).getCommentNegativeText());
                itemNegative.setPostiveProperty(false);
                listNegative.add(itemNegative);
            }
        }

        RecyclerViewListCommentProperty recyclerViewListCommentProperty = new RecyclerViewListCommentProperty(context , listNegative);
        view.readyRecyclerViewListCommentNegative( listNegative , recyclerViewListCommentProperty);
    }



    private void readyImageSliderGalleyComment() {
        List<ModelResultGalleryCommentSubmittedForProduct> listGalleryComment = dataComment.getDataComment().getListGalleryComment();
        SliderAdapterGalleryCommentSubmitted sliderAdapterGalleryCommentSubmitted = new SliderAdapterGalleryCommentSubmitted(context , listGalleryComment);
        view.readyImageSliderGalleyComment( listGalleryComment , sliderAdapterGalleryCommentSubmitted);
    }





    @Override
    public void onDetach() {
        view = null;
    }
}
