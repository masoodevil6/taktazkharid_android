package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionThree;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListCommentProperty;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListParamsCommentClient;
import com.gogcompany.taktazkharid.models.Product.ModelCommentProperty;
import com.gogcompany.taktazkharid.models.Product.ModelResultGalleryCommentSubmittedForProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;
import com.smarteist.autoimageslider.SliderView;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class FragmentSteppersNavigationThreeView extends Fragment
        implements FragmentSteppersNavigationThreeContract.FragmentSteppersNavigationThreeView {

    View view;
    FragmentSteppersNavigationThreePresenter fragmentSteppersNavigationThreePresenter;

    TextView titleProductFa , titleProductEn , clientComment , dateComment , titleComment , textComment , numLikeComment , numDisLikeComment;
    ImageView imgProduct;
    RecyclerView listParamsComment , listPostiveComment , listNegativeComment;
    LinearLayout layoutPostiveComment , layoutNegativeComment , layoutGalleryComment;
    SliderView listGalleryComment;

    Context context;
    ModelResultGetDataCommentProduct dataComment;
    public FragmentSteppersNavigationThreeView(Context context ,ModelResultGetDataCommentProduct dataComment){
        this.context = context;
        this.dataComment = dataComment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(context).inflate(R.layout.fragment_stepper_navigation_three_comment , container,false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
    }

    private void castViews() {
        titleProductFa = (TextView) view.findViewById(R.id.TextView_fragmentStepThreeSubComment_titleProductFa);
        titleProductEn = (TextView) view.findViewById(R.id.TextView_fragmentStepThreeSubComment_titleProductEn);
        imgProduct = (ImageView) view.findViewById(R.id.ImageView_fragmentStepThreeSubComment_imgProduct);

        listParamsComment = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentStepThreeSubComment_listParamsComment);

        clientComment = (TextView) view.findViewById(R.id.TextView_fragmentStepThreeSubComment_clientComment);
        dateComment = (TextView) view.findViewById(R.id.TextView_fragmentStepThreeSubComment_dateComment);
        titleComment = (TextView) view.findViewById(R.id.TextView_fragmentStepThreeSubComment_titleComment);
        textComment = (TextView) view.findViewById(R.id.TextView_fragmentStepThreeSubComment_textComment);
        numLikeComment = (TextView) view.findViewById(R.id.textView_fragmentStepThreeSubComment_numLikeComment);
        numDisLikeComment = (TextView) view.findViewById(R.id.textView_fragmentStepThreeSubComment_numDisLikeComment);

        layoutPostiveComment = (LinearLayout) view.findViewById(R.id.layout_fragmentStepThreeSubComment_layoutPostiveComment);
        listPostiveComment = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentStepThreeSubComment_listPostiveComment);

        layoutNegativeComment = (LinearLayout) view.findViewById(R.id.layout_fragmentStepThreeSubComment_layoutNegativeComment);
        listNegativeComment = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentStepThreeSubComment_listNegativeComment);

        layoutGalleryComment = (LinearLayout) view.findViewById(R.id.layout_fragmentStepThreeSubComment_layoutGalleryComment);
        listGalleryComment = (SliderView) view.findViewById(R.id.imageSlider_fragmentStepThreeSubComment_listGalleryComment);

        titleProductFa.setText(dataComment.getProductInfo().getProductNameFa());
        titleProductEn.setText(dataComment.getProductInfo().getProductNameEn());
        titleProductEn.setText(dataComment.getProductInfo().getProductNameEn());
        numLikeComment.setText(dataComment.getDataComment().getCommentLike() + "");
        numDisLikeComment.setText(dataComment.getDataComment().getCommentDisLike() + "");

        clientComment.setText(dataComment.getDataComment().getClient());
        dateComment.setText(dataComment.getDataComment().getCommentDate());
        titleComment.setText(dataComment.getDataComment().getCommentTitle());
        textComment.setText(dataComment.getDataComment().getCommentText());

        String productImg = URL_SITE + "public/picture/products/"+dataComment.getProductInfo().getProductNum()+"/product-600.jpg";
        Picasso.with(context).load(productImg).into(imgProduct);
    }

    private void preparationMVP() {
        fragmentSteppersNavigationThreePresenter = new FragmentSteppersNavigationThreePresenter(getContext() , dataComment);
        fragmentSteppersNavigationThreePresenter.onAttach(this);
    }



    @Override
    public void readyRecyclerViewListParamsCommentClient(RecyclerViewListParamsCommentClient recyclerViewListParamsCommentClient) {
        LinearLayoutManager linearLayoutManager =new LinearLayoutManager(getContext() , RecyclerView.VERTICAL ,false);
        listParamsComment.setLayoutManager(linearLayoutManager);
        listParamsComment.setAdapter(recyclerViewListParamsCommentClient);
    }

    @Override
    public void readyRecyclerViewListCommentPostive(
            List<ModelCommentProperty> listPostive ,
            RecyclerViewListCommentProperty recyclerViewListCommentProperty) {

        if (listPostive.size()>0){
            LinearLayoutManager linearLayoutManager =new LinearLayoutManager(getContext() , RecyclerView.VERTICAL ,false);
            listPostiveComment.setLayoutManager(linearLayoutManager);
            listPostiveComment.setAdapter(recyclerViewListCommentProperty);
        }
        else {
            layoutPostiveComment.setVisibility(View.GONE);
        }

    }


    @Override
    public void readyRecyclerViewListCommentNegative(
            List<ModelCommentProperty> listNegative,
            RecyclerViewListCommentProperty recyclerViewListCommentProperty) {

        if (listNegative.size()>0){
            LinearLayoutManager linearLayoutManager =new LinearLayoutManager(getContext() , RecyclerView.VERTICAL ,false);
            listNegativeComment.setLayoutManager(linearLayoutManager);
            listNegativeComment.setAdapter(recyclerViewListCommentProperty);
        }
        else {
            layoutNegativeComment.setVisibility(View.GONE);
        }

    }


    @Override
    public void readyImageSliderGalleyComment(
            List<ModelResultGalleryCommentSubmittedForProduct> listGallery,
            SliderAdapterGalleryCommentSubmitted sliderAdapterGalleryCommentSubmitted) {

        if (listGallery.size()>0){
            listGalleryComment.setSliderAdapter(sliderAdapterGalleryCommentSubmitted);
            listGalleryComment.setCurrentPagePosition(listGallery.size()-1);
            listGalleryComment.setAutoCycle(false);
            listGalleryComment.setIndicatorEnabled(false);
        }
        else {
            layoutGalleryComment.setVisibility(View.GONE);
        }
    }

    @Override
    public void onDestroy() {
        fragmentSteppersNavigationThreePresenter.onDetach();
        super.onDestroy();
    }
}
