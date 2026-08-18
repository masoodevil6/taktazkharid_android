package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionOne;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListNegativeSubmitComment;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListPostiveSubmitComment;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewSubmitParamComment;
import com.gogcompany.taktazkharid.models.Product.ModelListDataComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultOfferComment;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class FragmentSteppersNavigationOneView extends Fragment
        implements FragmentSteppersNavigationOneContract.FragmentSteppersNavigationOneView{

    View view;
    FragmentSteppersNavigationOnePresenter fragmentSteppersNavigationOnePresenter;

    TextView titleProductFa , titleProductEn;
    Spinner valueOfferComment;
    ImageView imgProduct;
    RecyclerView listParamsComment , listPostiveComment , listNegativeComment;
    EditText valueTitleComment , valueTextComment;
    CardView btnSubmitCommentProduct;

    ModelResultGetDataCommentProduct data;
    Context context;
    OnSubmitDataCommentClient onSubmitDataCommentClient;
    public FragmentSteppersNavigationOneView(Context context,ModelResultGetDataCommentProduct data , OnSubmitDataCommentClient onSubmitDataCommentClient){
        this.data = data;
        this.context = context;
        this.onSubmitDataCommentClient = onSubmitDataCommentClient;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(context).inflate(R.layout.fragment_stepper_navigation_one_comment , container,false);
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
        titleProductFa = (TextView) view.findViewById(R.id.TextView_fragmentStepOneSubComment_titleProductFa);
        titleProductEn = (TextView) view.findViewById(R.id.TextView_fragmentStepOneSubComment_titleProductEn);
        imgProduct = (ImageView) view.findViewById(R.id.ImageView_fragmentStepOneSubComment_imgProduct);
        listParamsComment = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentStepOneSubComment_listParamsComment);
        valueTitleComment = (EditText) view.findViewById(R.id.editView_fragmentStepOneSubComment_valueTitleComment);
        valueTextComment = (EditText) view.findViewById(R.id.editView_fragmentStepOneSubComment_valueTextComment);
        valueOfferComment = (Spinner) view.findViewById(R.id.spinner_fragmentStepOneSubComment_valueOfferComment);
        listPostiveComment = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentStepOneSubComment_listPostiveComment);
        listNegativeComment = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentStepOneSubComment_listNegativeComment);
        btnSubmitCommentProduct = (CardView) view.findViewById(R.id.cardView_productCommentActivity_btnSubmitCommentProduct);

        ///-----------------------
        titleProductFa.setText(data.getProductInfo().getProductNameFa());
        titleProductEn.setText(data.getProductInfo().getProductNameEn());
        titleProductEn.setText(data.getProductInfo().getProductNameEn());

        String productImg = URL_SITE + "public/picture/products/"+data.getProductInfo().getProductNum()+"/product-600.jpg";
        Picasso.with(context).load(productImg).into(imgProduct);
    }

    private void preparationMVP() {
        fragmentSteppersNavigationOnePresenter =
                new FragmentSteppersNavigationOnePresenter(
                        getContext() , data.getProductInfo().getProductNum() ,
                        data.getParams() , data.getOfferComment()
                );
        fragmentSteppersNavigationOnePresenter.onAttach(this);

    }

    private void actionPage() {
        btnSubmitCommentProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentSteppersNavigationOnePresenter.submitDataCommentClient(
                        valueOfferComment.getSelectedItemPosition() ,
                        valueTitleComment.getText().toString() ,
                        valueTextComment.getText().toString());
            }
        });
    }


    @Override
    public void readyRecyclerViewSubmitParamComment(RecyclerViewSubmitParamComment recyclerViewSubmitParamComment) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        listParamsComment.setLayoutManager(linearLayoutManager);
        listParamsComment.setAdapter(recyclerViewSubmitParamComment);
    }

    @Override
    public void readyListOfferComment(List<String> offerComment) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext() , android.R.layout.simple_spinner_item , offerComment);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        valueOfferComment.setAdapter(arrayAdapter);
    }

    @Override
    public void readyRecyclerViewListPostiveSubmitComment(RecyclerViewListPostiveSubmitComment recyclerViewListPostiveSubmitComment) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        listPostiveComment.setLayoutManager(linearLayoutManager);
        listPostiveComment.setAdapter(recyclerViewListPostiveSubmitComment);
    }

    @Override
    public void readyRecyclerViewListNegativeSubmitComment(RecyclerViewListNegativeSubmitComment recyclerViewListNegativeSubmitComment) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        listNegativeComment.setLayoutManager(linearLayoutManager);
        listNegativeComment.setAdapter(recyclerViewListNegativeSubmitComment);
    }

    @Override
    public void submitDataCommentClient(ModelListDataComment modelListDataComment) {
        onSubmitDataCommentClient.onSendData(modelListDataComment);
    }

    public interface OnSubmitDataCommentClient{
        void onSendData(ModelListDataComment modelListDataComment);
    }

    @Override
    public void onDestroy() {
        fragmentSteppersNavigationOnePresenter.onDetach();
        super.onDestroy();
    }
}
