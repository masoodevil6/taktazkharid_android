package com.gogcompany.taktazkharid.Activities.Home;

import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;

import com.gogcompany.taktazkharid.Activities.Home.FragmentBasket.FragmentBasketView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentHome.FragmentHomeView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.FragmentProfileView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.FragmentCategoryView;
import com.gogcompany.taktazkharid.Activities.Home.SearchFragmentDialog.SearchFragmentDialogView;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.adapters.HomeViewPagerAdapter;
import com.gogcompany.taktazkharid.publicCode.PopUpWindowMassage;

import java.util.ArrayList;
import java.util.List;

import static com.gogcompany.taktazkharid.Activities.Home.SearchFragmentDialog.SearchFragmentDialogView.BACK_STACK_SEARCH_DIALOG_FRAGMENT;

public class HomePresenter implements HomeContract.HomePresenter {

    private static final String BACK_STACK_TABLAYT_HOME_ACTIVITY  = "TabLayoutHomeActivity";

    HomeModel homeModel;
    HomeContract.HomeView view;
    PopUpWindowMassage popUpWindowMassage;

    Boolean isFirstActivity;
    FragmentManager fragmentManager;
    Context context;
    Lifecycle lifecycle;
    int categoryStep;
    int categoryId;
    List<Integer> tabSelected;
    boolean gotoBasketFragment;
    boolean gotoLoginFragment;
    public HomePresenter(
            Boolean isFirstActivity ,boolean gotoBasketFragment,   boolean gotoLoginFragment ,
            FragmentManager fragmentManager , Context context ,
            Lifecycle lifecycle , int categoryStep , int categoryId){

        this.fragmentManager = fragmentManager;
        this.context = context;
        this.lifecycle = lifecycle;
        this.categoryStep = categoryStep;
        this.categoryId = categoryId;
        this.isFirstActivity = isFirstActivity;
        this.gotoBasketFragment = gotoBasketFragment;
        this.gotoLoginFragment = gotoLoginFragment;
        tabSelected = new ArrayList<>();
    }

    @Override
    public void onAttach(HomeContract.HomeView view) {
        this.view = view;
        homeModel = new HomeModel();
        createFragmentAdapters();
        if (categoryStep == 0){
            showTabSelected(0 , false);
            tabSelected.add(0);
        }
        else if (categoryStep > 0){
            showTabSelected(1 , false);
            tabSelected.add(1);
        }

        if (gotoBasketFragment){
            showTabSelected(2 , false);
            tabSelected.add(2);
        }
        if (gotoLoginFragment){
            showTabSelected(3 , false);
            tabSelected.add(3);
        }

    }

    @Override
    public boolean goToCategoryFragment(){
        if (categoryStep > 0){
            showTabSelected(1 , false);
            return true;
        }
        return false;
    }

    @Override
    public boolean goToBasketFragment() {
        if (gotoBasketFragment){
            showTabSelected(2 , false);
            return true;
        }
        return false;
    }

    @Override
    public boolean goToLoginFragment() {
        if (gotoLoginFragment){
            showTabSelected(3 , false);
            return true;
        }
        return false;
    }


    @Override
    public void onDetach() {
        this.view = null;
    }



    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public Boolean setOnBackBtnSelected() {
        int index = fragmentManager.getBackStackEntryCount() - 1;
        if (index >= 0 ){
            FragmentManager.BackStackEntry backEntry = fragmentManager.getBackStackEntryAt(index);
            String tag = backEntry.getName();
            if (tag.equals(BACK_STACK_TABLAYT_HOME_ACTIVITY) && tabSelected.size() > 0){
                tabSelected.remove(tabSelected.size()-1);
                int lastTab = tabSelected.size()-1;
                if (lastTab >= 0){
                    view.gotoBackTabFragment(tabSelected.get(tabSelected.size()-1));
                }
            }
        }
        if (index == -1 && isFirstActivity){
            popUpWindowMassage = PopUpWindowMassage.getInstance(context);
            String massageExitId = "gotoOutApp";
            boolean goToExit = popUpWindowMassage.checkExistMassageIdInList(massageExitId);
            popUpWindowMassage.showMassage(massageExitId , context.getString(R.string.toastExitFromApp) , false);
            return goToExit;
        }

        return true;
    }





    @Override
    public void showTabSelected(int tabNum , boolean createBackStack){
        int grey = context.getResources().getColor(R.color.grey_700);
        //int white = context.getResources().getColor(R.color.white);
        int blue = context.getResources().getColor(R.color.lightBlue_500);

        if (createBackStack){
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.addToBackStack(BACK_STACK_TABLAYT_HOME_ACTIVITY);
            fragmentTransaction.commit();
            tabSelected.add(tabNum);
        }

        view.getDataItemTabFragment(tabNum , grey , blue);
    }


    private void createFragmentAdapters(){
        HomeViewPagerAdapter homeViewPagerAdapter = new HomeViewPagerAdapter(fragmentManager , lifecycle);
        homeViewPagerAdapter.addFragmentInList(setupFragmentHome());
        homeViewPagerAdapter.addFragmentInList(setupFragmentCategory());
        homeViewPagerAdapter.addFragmentInList(setupFragmentBasket());
        homeViewPagerAdapter.addFragmentInList(setupFragmentProfile());

        /*List<String> fragmentTitles = new ArrayList<>();
        fragmentTitles.add(context.getString(R.string.homeActivity_itemOne_tabHome));
        fragmentTitles.add(context.getString(R.string.homeActivity_itemOne_tabCategory));
        fragmentTitles.add(context.getString(R.string.homeActivity_itemOne_tabBasket));
        fragmentTitles.add(context.getString(R.string.homeActivity_itemOne_tabProfile));

        List<Drawable> fragmentIcons = new ArrayList<>();
        fragmentIcons.add(ResourcesCompat.getDrawable(context.getResources() ,R.drawable.icon_home_white , null));
        fragmentIcons.add(ResourcesCompat.getDrawable(context.getResources() ,R.drawable.icon_category_white , null));
        fragmentIcons.add(ResourcesCompat.getDrawable(context.getResources() ,R.drawable.icon_basket_white , null));
        fragmentIcons.add(ResourcesCompat.getDrawable(context.getResources() ,R.drawable.icon_profile_white , null));*/

        view.setupTabLayoutAndPagerAdapter(homeViewPagerAdapter);
    }




    private Fragment setupFragmentHome() {
        FragmentHomeView fragmentHomeView = new FragmentHomeView();
        fragmentHomeView.setOnClickSearchForm(new FragmentHomeView.OnClickSearchForm() {
            @Override
            public void onClick() {
                gotoFragmentSearch();
            }
        });
        return fragmentHomeView;
    }

    private Fragment setupFragmentCategory() {
        FragmentCategoryView fragmentCategoryView = new FragmentCategoryView(context , fragmentManager , categoryStep ,  categoryId);
        fragmentCategoryView.setOnClickSearchForm(new FragmentCategoryView.OnClickSearchForm() {
            @Override
            public void onClick() {
                gotoFragmentSearch();
            }
        });
        return fragmentCategoryView;
    }

    private Fragment setupFragmentBasket() {
        FragmentBasketView fragmentBasketView = new FragmentBasketView();
        return fragmentBasketView;
    }

    //// fragment profile
    private Fragment setupFragmentProfile() {
        FragmentProfileView fragmentProfileView = new FragmentProfileView(fragmentManager);
        return fragmentProfileView;
    }




    private void  gotoFragmentSearch(){
        SearchFragmentDialogView searchFragmentDialogView = new SearchFragmentDialogView();
        searchFragmentDialogView.show(fragmentManager , BACK_STACK_SEARCH_DIALOG_FRAGMENT);
    }

}
