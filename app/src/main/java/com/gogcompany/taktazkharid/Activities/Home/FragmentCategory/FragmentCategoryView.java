package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.R;

public class FragmentCategoryView extends Fragment implements FragmentCategoryContract.FragmentCategoryView {

    FragmentCategoryPresenter fragmentCategoryPresenter;
    View view;

    View searchCategoryAndProduct;
    OnClickSearchForm onClickSearchForm;

    FragmentManager fragmentManager;
    int categoryStep;
    int categoryId;
    Context context;
    public FragmentCategoryView(Context context , FragmentManager fragmentManager , int categoryStep , int categoryId){
        this.fragmentManager = fragmentManager;
        this.categoryStep = categoryStep;
        this.categoryId = categoryId;
        this.context = context;
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_category_in_home_activity , container , false);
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
        searchCategoryAndProduct = (View) view.findViewById(R.id.layout_fragmentCategory_searchCategoryAndProduct);
    }

    private void preparationMVP() {
        fragmentCategoryPresenter = new FragmentCategoryPresenter(
                context ,
                fragmentManager ,
                R.id.frameLayout_fragmentCategory_formFragment ,
                categoryStep ,
                categoryId
        );
        fragmentCategoryPresenter.onAttach(this);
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
    public void onDestroy() {
        fragmentCategoryPresenter.onDetach();
        super.onDestroy();
    }
}
