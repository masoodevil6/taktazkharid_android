package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultListProductInListFavoriteProduct;
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultProductsInListFavoriteProduct;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewFormListProductFavoritesProduct extends RecyclerView.Adapter<RecyclerViewFormListProductFavoritesProduct.ItemFormListProduct> {

    List<ItemRecyclerListProductFavorites> listProductFavorites;

    Context context;
    List<ModelResultListProductInListFavoriteProduct> listProducts;
    OnClickItemFavoritesProduct onClickItemFavoritesProduct;
    public RecyclerViewFormListProductFavoritesProduct(Context context ,
                                                       List<ModelResultListProductInListFavoriteProduct> listProducts,
                                                       OnClickItemFavoritesProduct onClickItemFavoritesProduct){
        this.context = context;
        this.listProducts = listProducts;
        this.onClickItemFavoritesProduct = onClickItemFavoritesProduct;
        listProductFavorites = new ArrayList<>();
    }

    @NonNull
    @Override
    public ItemFormListProduct onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_form_list_product_favorites_product , parent , false);
        ItemFormListProduct itemFormListProduct = new ItemFormListProduct(view);
        return itemFormListProduct;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemFormListProduct holder, int position) {
        ModelResultListProductInListFavoriteProduct itemListProduct =  listProducts.get(position);
        int categoryId = itemListProduct.getCategoryId();
        List<ModelResultProductsInListFavoriteProduct> listProducts = itemListProduct.getProducts();

        addToListProductFavorites(categoryId , holder.listProduct);

        RecyclerViewListProductFavoritesProduct recyclerViewListProductFavoritesProduct =
                new RecyclerViewListProductFavoritesProduct(context, listProducts,
                        new RecyclerViewListProductFavoritesProduct.OnClickItemFavoritesProduct() {
                            @Override
                            public void onClickGoToProduct(String productNum) {
                                onClickItemFavoritesProduct.onClickGoToProduct(productNum);
                            }

                            @Override
                            public void onClickDeleteProductFromListFavorites(String productNum) {
                                onClickItemFavoritesProduct.onClickDeleteProductFromListFavorites(productNum);
                            }
                        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        holder.listProduct.setLayoutManager(linearLayoutManager);
        holder.listProduct.setAdapter(recyclerViewListProductFavoritesProduct);
    }

    @Override
    public int getItemCount() {
        return listProducts.size();
    }

    public interface OnClickItemFavoritesProduct{
        void onClickGoToProduct(String productNum);
        void onClickDeleteProductFromListFavorites(String productNum);
    }

    private void addToListProductFavorites(int categoryId , RecyclerView listProduct){
        boolean existListProduct = false;
        for (int i=0; i< listProductFavorites.size(); i++){
            if (listProductFavorites.get(i).getCategoryId() == categoryId){
                existListProduct = true;
            }
        }
        if (!existListProduct){
            ItemRecyclerListProductFavorites itemList = new ItemRecyclerListProductFavorites();
            itemList.setCategoryId(categoryId);
            itemList.setListProduct(listProduct);
            listProductFavorites.add(itemList);
            setOnClickItemCategoryFavoritesProduct(0);
        }
    }

    public void setOnClickItemCategoryFavoritesProduct(int categoryId){

        for (int i=0; i< listProductFavorites.size(); i++){
            ItemRecyclerListProductFavorites itemList = listProductFavorites.get(i);
            RecyclerView listProduct = itemList.getListProduct();

            if (itemList.getCategoryId() == categoryId){
                listProduct.setVisibility(View.VISIBLE);
                ViewGroup.LayoutParams layoutParams = listProduct.getLayoutParams();
                layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT;
                listProduct.setLayoutParams(layoutParams);

            }
            else {
                listProduct.setVisibility(View.GONE);
                ViewGroup.LayoutParams layoutParams = listProduct.getLayoutParams();
                layoutParams.height = 0;
                listProduct.setLayoutParams(layoutParams);

            }
        }
    }




    class ItemFormListProduct extends RecyclerView.ViewHolder{
        RecyclerView listProduct;
        public ItemFormListProduct(@NonNull View itemView) {
            super(itemView);
            listProduct = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewFormListProductFavoritesProduct_listProduct);
        }
    }

    class ItemRecyclerListProductFavorites{
        private int categoryId;
        private RecyclerView listProduct;

        public int getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(int categoryId) {
            this.categoryId = categoryId;
        }

        public RecyclerView getListProduct() {
            return listProduct;
        }

        public void setListProduct(RecyclerView listProduct) {
            this.listProduct = listProduct;
        }
    }

}
