package com.gogcompany.taktazkharid.Activities.Home.FragmentHome;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Public.RecyclerViewLastArticle;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewListNavStepSelection;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListSliderProduct;
import com.gogcompany.taktazkharid.RecyclerView.Public.RecyclerViewListSocial;

public class FragmentHomeView extends Fragment implements FragmentHomeContract.FragmentHomeView {

    FragmentHomePresenter fragmentHomePresenter;
    View view;

    View searchCategoryAndProduct;
    OnClickSearchForm onClickSearchForm;

    View layoutCheckExistNet;
    RecyclerView listNavStepThree , listSliderProduct , listNavStepTwo ,listArticle, listSocial;
    public FragmentHomeView(){

    }



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_home_in_home_activity , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        pageAction();
    }


    private void castViews() {
        searchCategoryAndProduct = (View) view.findViewById(R.id.layout_fragmentHome_searchCategoryAndProduct);
        layoutCheckExistNet = view.findViewById(R.id.layout_fragmentHome_checkNet);
        listNavStepThree = view.findViewById(R.id.recyclerView_fragmentHome_listNavStepThree);
        listSliderProduct = view.findViewById(R.id.recyclerView_fragmentHome_listSliderProduct);
        listNavStepTwo = view.findViewById(R.id.recyclerView_fragmentHome_listNavStepTwo);
        listArticle = view.findViewById(R.id.recyclerView_fragmentHome_listArticle);
        listSocial = view.findViewById(R.id.recyclerView_fragmentHome_listSocial);
    }

    private void preparationMVP() {
        fragmentHomePresenter = new FragmentHomePresenter(getContext() , layoutCheckExistNet);
        fragmentHomePresenter.onAttach(this);
    }

    private void pageAction() {
        searchCategoryAndProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickSearchForm.onClick();
            }
        });
    }

    public void setOnClickSearchForm(OnClickSearchForm onClickSearchForm){
        this.onClickSearchForm = onClickSearchForm;
    }

    public interface OnClickSearchForm{
        void onClick();
    }



    @Override
    public void setupRecyclerViewNavStepThree(RecyclerViewListNavStepSelection recyclerViewListNavStepThree){
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.HORIZONTAL , false);
        listNavStepThree.setLayoutManager(linearLayoutManager);
        listNavStepThree.setAdapter(recyclerViewListNavStepThree);
    }

    @Override
    public void setupRecyclerViewNavStepTwo(RecyclerViewListNavStepSelection recyclerViewListNavStepTwo){
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.HORIZONTAL , false);
        listNavStepTwo.setLayoutManager(linearLayoutManager);
        listNavStepTwo.setAdapter(recyclerViewListNavStepTwo);
    }

    @Override
    public void setupRecyclerViewListProduct(RecyclerViewListSliderProduct recyclerViewListSliderProduct) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listSliderProduct.setLayoutManager(linearLayoutManager);
        listSliderProduct.setAdapter(recyclerViewListSliderProduct);
    }

    @Override
    public void setupRecyclerViewListSocial(RecyclerViewListSocial recyclerViewListSocial) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listSocial.setLayoutManager(linearLayoutManager);
        listSocial.setAdapter(recyclerViewListSocial);
    }

    @Override
    public void setupRecyclerViewLastArticle(RecyclerViewLastArticle recyclerViewLastArticle) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listArticle.setLayoutManager(linearLayoutManager);
        listArticle.setAdapter(recyclerViewLastArticle);
    }


    @Override
    public void onDestroy() {
        fragmentHomePresenter.onDetach();
        super.onDestroy();
    }
}
