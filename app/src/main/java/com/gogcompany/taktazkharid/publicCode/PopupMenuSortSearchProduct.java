package com.gogcompany.taktazkharid.publicCode;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;

import com.gogcompany.taktazkharid.R;

public class PopupMenuSortSearchProduct implements PopupMenu.OnMenuItemClickListener {

    int sortFilter = 0;
    PopupMenu popupMenu;
    OnclickItemPopupMenu onclickItemPopupMenu;

    public PopupMenuSortSearchProduct(Context context , View view){
        popupMenu = new PopupMenu(context , view);
        MenuInflater menuInflater = popupMenu.getMenuInflater();
        menuInflater.inflate(R.menu.menu_sort_search_product , popupMenu.getMenu());
    }

    public void showPopupMenu( OnclickItemPopupMenu onclickItemPopupMenu){
        this.onclickItemPopupMenu = onclickItemPopupMenu;
        popupMenu.setOnMenuItemClickListener(this);
        popupMenu.show();
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onMenuItemClick(MenuItem item) {
        int itemId = item.getItemId();
        String itemTitle = item.getTitle().toString();

        switch (itemId){
            case R.id.item_menuSortSearchProduct_itemZero:
                sortFilter = 0;
                break;
            case R.id.item_menuSortSearchProduct_itemOne:
                sortFilter = 1;
                break;
            case R.id.item_menuSortSearchProduct_itemTwo:
                sortFilter = 2;
                break;
            case R.id.item_menuSortSearchProduct_itemThree:
                sortFilter = 3;
                break;
            case R.id.item_menuSortSearchProduct_itemFour:
                sortFilter = 4;
                break;
            case R.id.item_menuSortSearchProduct_itemFive:
                sortFilter = 5;
                break;
        }

        onclickItemPopupMenu.onClick(sortFilter , itemTitle);
        return false;
    }

    public interface OnclickItemPopupMenu{
        void onClick(int id , String title);
    }

    public int getSortFilter(){
        return sortFilter;
    }
}
