package com.gogcompany.taktazkharid.Activities.Home.SearchFragmentDialog;

import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultSearchBrand;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultSearchCategory;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultSearchProduct;
import com.gogcompany.taktazkharid.RecyclerView.Public.RecyclerViewSearchHistory;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface SearchFragmentDialogContract {
    interface SearchFragmentDialogView extends BaseView{
        void getResultSearchUser(String search ,  Boolean attach , RecyclerViewSearchHistory recyclerViewSearchHistory);
        void getResultSearch(RecyclerViewResultSearchProduct recyclerViewResultSearchProduct , RecyclerViewResultSearchBrand recyclerViewResultSearchBrand , RecyclerViewResultSearchCategory recyclerViewResultSearchCategory);
    }
    interface SearchFragmentDialogPresenter extends BasePresenter<SearchFragmentDialogView>{
        void searchDataInserted(String search , Boolean attach);
    }
}
