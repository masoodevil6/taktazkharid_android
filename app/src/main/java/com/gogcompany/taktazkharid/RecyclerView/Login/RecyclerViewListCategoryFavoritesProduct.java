package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultCategoriesInListFavoriteProduct;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewListCategoryFavoritesProduct extends RecyclerView.Adapter<RecyclerViewListCategoryFavoritesProduct.ItemCategoryFavoriteProduct> {

    List<ItemViewCategoryFavorites> listViewCategoryFavorites;

    Context context;
    List<ModelResultCategoriesInListFavoriteProduct> categories;
    onClickCategoryFavoritesProduct onClickCategoryFavoritesProduct;
    public RecyclerViewListCategoryFavoritesProduct(
            Context context ,
            List<ModelResultCategoriesInListFavoriteProduct>  categories,
            onClickCategoryFavoritesProduct onClickCategoryFavoritesProduct){
        this.context = context;
        this.categories = categories;
        this.onClickCategoryFavoritesProduct = onClickCategoryFavoritesProduct;
        listViewCategoryFavorites = new ArrayList<>();
    }

    @NonNull
    @Override
    public ItemCategoryFavoriteProduct onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_category_favorites_product , parent , false);
        ItemCategoryFavoriteProduct itemCategoryFavoriteProduct = new ItemCategoryFavoriteProduct(view);
        return itemCategoryFavoriteProduct;
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onBindViewHolder(@NonNull ItemCategoryFavoriteProduct holder, int position) {
        ModelResultCategoriesInListFavoriteProduct itemCategory = categories.get(position);
        int categoryId = itemCategory.getCategoryId();
        String categoryTitle = itemCategory.getCategoryTitle();

        addToListCategoryFavoriteProduct(categoryId , holder.itemCategory);

        holder.titleItemCategory.setText(categoryTitle);
        holder.itemCategory.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                setOnSelectCategoryFavoriteProduct(categoryId);
                onClickCategoryFavoritesProduct.onClickCategory(categoryId);
            }
        });

    }

    @Override
    public int getItemCount() {
        return categories.size();
    }


    public interface onClickCategoryFavoritesProduct{
        void onClickCategory(int categoryId);
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void addToListCategoryFavoriteProduct(int categoryId , CardView itemCategory){
        boolean existCategory= false;
        for (int i=0 ; i<listViewCategoryFavorites.size() ; i++){
            if (listViewCategoryFavorites.get(i).getCategoryId() == categoryId){
                existCategory = true;
            }
        }
        if (!existCategory){
            ItemViewCategoryFavorites itemViewCategoryFavorites = new ItemViewCategoryFavorites();
            itemViewCategoryFavorites.setCategoryId(categoryId);
            itemViewCategoryFavorites.setItemCategory(itemCategory);
            listViewCategoryFavorites.add(itemViewCategoryFavorites);
            setOnSelectCategoryFavoriteProduct(0);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void setOnSelectCategoryFavoriteProduct(int categoryId){
        int colorWhite = context.getColor(R.color.white);
        int colorBlue = context.getColor(R.color.lightBlue_300);

        for (int i=0 ; i<listViewCategoryFavorites.size() ; i++){
            ItemViewCategoryFavorites itemViewCategoryFavorites = listViewCategoryFavorites.get(i);
            CardView itemCategory = itemViewCategoryFavorites.getItemCategory();
            if (itemViewCategoryFavorites.getCategoryId() == categoryId){
                itemCategory.setCardBackgroundColor(colorBlue);
            }
            else {
                itemCategory.setCardBackgroundColor(colorWhite);
            }
        }

    }



    class ItemCategoryFavoriteProduct extends RecyclerView.ViewHolder{
        CardView itemCategory;
        TextView titleItemCategory;
        public ItemCategoryFavoriteProduct(@NonNull View itemView) {
            super(itemView);

            itemCategory = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListCategoryFavoritesProduct_itemCategory);
            titleItemCategory = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCategoryFavoritesProduct_titleItemCategory);
        }
    }

    private class ItemViewCategoryFavorites{
        private int categoryId;
        private CardView itemCategory;

        public int getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(int categoryId) {
            this.categoryId = categoryId;
        }

        public CardView getItemCategory() {
            return itemCategory;
        }

        public void setItemCategory(CardView itemCategory) {
            this.itemCategory = itemCategory;
        }
    }
}
