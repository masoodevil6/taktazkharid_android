package com.gogcompany.taktazkharid.Activities.SelectComprisionProduct;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListSelectProductComparision;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.gogcompany.taktazkharid.models.Product.ModelResultBrandCategory;
import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;

import java.util.List;

public interface ComparisionProductContract {
    interface ComparisionProductView extends BaseView{
        void readyLayoutComparisionProduct(List<String> listBrands);
        void readyRecyclerViewSelectProductComparision(RecyclerViewListSelectProductComparision recyclerViewListSelectProductComparision);
        void clearTextSearchProduct();
        void setOnClickItemProductComparision(String productNum, String productTitle);
    }
    interface ComparisionProductPresenter extends BasePresenter<ComparisionProductView>{
        void addTextSearchProduct(String titleProduct);
        void selectBrandSearchProduct(int positionBrand);
        void startGetMoreProductComparision(LinearLayoutManager linearLayoutManager);
    }
}
