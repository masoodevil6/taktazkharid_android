package com.gogcompany.taktazkharid.Activities.product;

import com.gogcompany.taktazkharid.Activities.product.Galery.SliderAdapterGalery;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListAttrSelectedProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListColorProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListLikerProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListPropertiesProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListShowFirstComment;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.gogcompany.taktazkharid.models.Product.ModelResultInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultPriceInfoProduct;

public interface ProductContract  {
    interface ProductView extends BaseView{
        void onGetAdapterSliderGalleryMainProduct(int listSize , SliderAdapterGalery adapterGalery);

        void showGalleryProduct();
        void hideGalleryProduct();

        void getInfoProduct(ModelResultInfoProduct productInfo , ModelResultPriceInfoProduct infoPrice);

        void readyRecyclerViewListPropertiesProduct(RecyclerViewListPropertiesProduct recyclerViewListPropertiesProduct);

        void readyDataPriceProduct(Boolean existProduct, ModelResultPriceInfoProduct infoPrice);

        void readyRecyclerViewListColorProduct(RecyclerViewListColorProduct recyclerViewListColorProduct);
        void hideListColorProduct();

        void showFormAddOrNegProductFromBasket();
        void updateNumProductInBasket(int num);

        void readyRecyclerViewListLikerProduct(boolean showList , RecyclerViewListLikerProduct recyclerViewListLikerProduct);

        void readyRecyclerViewListAttrSelectedProduct(boolean showList , RecyclerViewListAttrSelectedProduct recyclerViewListAttrSelectedProduct);

        void showStatePostProduct(int productPostExpress , int productPayLocation);

        void showStateFavoriteProduct(boolean selected);

        void readyRecyclerViewListShowFirstComment(boolean showListComment ,RecyclerViewListShowFirstComment recyclerViewListShowFirstComment);

    }
    interface ProductPresenter extends BasePresenter<ProductView>{
        void stateBackStake();
        void addToBasket();
        void negativeToBasket();
        void showFormListAttr();
        void showFormDescriptionProduct();

        void gotoStatePostProductPage();
        void gotoBasketFragmentHomeActivity();

        void onSelectFavoriteProduct();

        void showDialogMoreDataProduct();

        void gotoSubmitCommentProduct();

        void showDialogQuestionsProduct();

        void showDialogSurveyProduct();
    }
}
