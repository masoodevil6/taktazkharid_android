package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionOne;

import android.content.Context;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListNegativeSubmitComment;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListPostiveSubmitComment;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewSubmitParamComment;
import com.gogcompany.taktazkharid.models.Product.ModelItemSubmitParamComment;
import com.gogcompany.taktazkharid.models.Product.ModelListDataComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultCommentParams;
import com.gogcompany.taktazkharid.models.Product.ModelResultOfferComment;

import java.util.ArrayList;
import java.util.List;

public class FragmentSteppersNavigationOnePresenter implements FragmentSteppersNavigationOneContract.FragmentSteppersNavigationOnePresenter {

    FragmentSteppersNavigationOneContract.FragmentSteppersNavigationOneView view;
    FragmentSteppersNavigationOneModel fragmentSteppersNavigationOneModel;

    RecyclerViewSubmitParamComment recyclerViewSubmitParamComment;
    RecyclerViewListPostiveSubmitComment recyclerViewListPostiveSubmitComment;
    RecyclerViewListNegativeSubmitComment recyclerViewListNegativeSubmitComment;

    Context context;
    String productNum;
    List<ModelResultCommentParams> listParams;
    List<ModelResultOfferComment> listOfferComment;
    public FragmentSteppersNavigationOnePresenter(Context context ,String productNum , List<ModelResultCommentParams> listParams , List<ModelResultOfferComment> listOfferComment){
        this.context = context;
        this.productNum = productNum;
        this.listParams = listParams;
        this.listOfferComment = listOfferComment;
    }

    @Override
    public void onAttach(FragmentSteppersNavigationOneContract.FragmentSteppersNavigationOneView view) {
        this.view = view;
        fragmentSteppersNavigationOneModel = new FragmentSteppersNavigationOneModel(context);

        readyRecyclerViewSubmitParamComment();
        readyListOfferComment();
        readyRecyclerViewListPostiveSubmitComment();
        readyRecyclerViewListNegativeSubmitComment();
    }



    private void readyRecyclerViewSubmitParamComment() {
        recyclerViewSubmitParamComment = new RecyclerViewSubmitParamComment(context , listParams);
        view.readyRecyclerViewSubmitParamComment(recyclerViewSubmitParamComment);
    }


    private void readyListOfferComment() {

        List<ModelResultOfferComment> listOffers = new ArrayList<>();

        ModelResultOfferComment itemDefaultOffer = new ModelResultOfferComment();
        itemDefaultOffer.setCommentOfferId(0);
        itemDefaultOffer.setCommentOfferTitle(context.getString(R.string.commentProductActivity_itemSpinner_itemDefault_offerComment));
        listOffers.add(itemDefaultOffer);

        listOffers.addAll(listOffers.size() , listOfferComment);

        listOfferComment.clear();
        listOfferComment = listOffers;

        List<String> listTitleOffers = new ArrayList<>();
        for (int i=0 ; i< listOfferComment.size() ; i++){
            listTitleOffers.add(listOfferComment.get(i).getCommentOfferTitle());
        }

        view.readyListOfferComment(listTitleOffers);

    }

    private void readyRecyclerViewListPostiveSubmitComment() {
        recyclerViewListPostiveSubmitComment = new RecyclerViewListPostiveSubmitComment(context);
        view.readyRecyclerViewListPostiveSubmitComment(recyclerViewListPostiveSubmitComment);
    }

    private void readyRecyclerViewListNegativeSubmitComment() {
        recyclerViewListNegativeSubmitComment = new RecyclerViewListNegativeSubmitComment(context);
        view.readyRecyclerViewListNegativeSubmitComment(recyclerViewListNegativeSubmitComment);
    }

    @Override
    public void submitDataCommentClient(int OfferSelected , String titleComment , String textComment) {

        if (titleComment.equals("")){
            Toast.makeText(context , context.getString(R.string.errEmptySubmitTitleComment) , Toast.LENGTH_SHORT).show();
        }
        else if (textComment.equals("")){
            Toast.makeText(context , context.getString(R.string.errEmptySubmitTextComment) , Toast.LENGTH_SHORT).show();
        }
        else {

            List<ModelItemSubmitParamComment> listParams = recyclerViewSubmitParamComment.getListParams();
            int offerId = listOfferComment.get(OfferSelected).getCommentOfferId();
            List<String> listPostive = recyclerViewListPostiveSubmitComment.getListPostiveSubmitComment();
            List<String> listNegative = recyclerViewListNegativeSubmitComment.getListNegativeSubmitComment();

            ModelListDataComment dataComment = new ModelListDataComment();
            dataComment.setProductNum(productNum);
            dataComment.setTitleComment(titleComment);
            dataComment.setTextComment(textComment);
            dataComment.setOfferId(offerId);
            dataComment.setListParams(listParams);
            dataComment.setListPostive(listPostive);
            dataComment.setListNegative(listNegative);

            view.submitDataCommentClient(dataComment);
        }
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
