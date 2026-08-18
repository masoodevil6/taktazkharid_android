package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory;

import android.content.Context;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepOne.FragmentCategoryStepOneView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepTwo.FragmentCategoryStepTwoView;
import com.gogcompany.taktazkharid.publicCode.PublicCodeFragmentManager;

public class FragmentCategoryPresenter implements FragmentCategoryContract.FragmentCategoryPresenter {

    private static final String BACK_STACK_CATEGORY_FRAGMENT = "FormCategoryStep";
    FragmentCategoryContract.FragmentCategoryView view;
    FragmentCategoryModel fragmentCategoryModel;
    PublicCodeFragmentManager publicCodeFragmentManager;

    FragmentManager fragmentManager;
    int ViewFragmentId;
    int categoryStep;
    int categoryId;
    Context context;
    public FragmentCategoryPresenter(Context context ,FragmentManager fragmentManager , int ViewFragmentId , int categoryStep , int categoryId){
        this.fragmentManager = fragmentManager;
        this.ViewFragmentId = ViewFragmentId;
        this.categoryStep = categoryStep;
        this.categoryId = categoryId;
        this.context = context;
    }


    @Override
    public void onAttach(FragmentCategoryContract.FragmentCategoryView view) {
        this.view = view;
        fragmentCategoryModel = new FragmentCategoryModel();
        publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager ,ViewFragmentId);

        if (categoryStep == 0 || categoryStep == 1){
            Fragment fragment = getFragmentCategoryStepOne();
            publicCodeFragmentManager.commitFragment(fragment , "");
        }
        else if (categoryStep == 2 && categoryId > 0){
            Fragment fragment = getFragmentCategoryStepTwo(categoryId);
            publicCodeFragmentManager.commitFragment(fragment , "");
        }

    }




    private FragmentCategoryStepOneView getFragmentCategoryStepOne(){
        FragmentCategoryStepOneView fragmentCategoryStepOneView =
                new FragmentCategoryStepOneView(context , new FragmentCategoryStepOneView.OnFinishCategoryStepOne() {
            @Override
            public void OnFinish(int categoryId) {
                FragmentCategoryStepTwoView fragmentCategoryStepTwoView = getFragmentCategoryStepTwo(categoryId);
                publicCodeFragmentManager.commitFragment(fragmentCategoryStepTwoView , BACK_STACK_CATEGORY_FRAGMENT);
            }
        });
        return fragmentCategoryStepOneView;
    }

    private FragmentCategoryStepTwoView getFragmentCategoryStepTwo(int categoryId){
        FragmentCategoryStepTwoView fragmentCategoryStepTwoView = new FragmentCategoryStepTwoView(context , categoryId);
        return fragmentCategoryStepTwoView;
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
