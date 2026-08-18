package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentComents;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListCommentProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListParamsComments;
import com.gogcompany.taktazkharid.models.Product.ModelResultListParamsComment;

import java.util.List;

public class DialogFragmentCommentsView extends DialogFragment
        implements DialogFragmentCommentsContract.DialogFragmentCommentsView, PopupMenu.OnMenuItemClickListener {

    View view;
    ImageView btnBack , btnFilterComment;
    RecyclerView listParams , listComment;
    View checkNet;
    NestedScrollView scrollView;

    DialogFragmentCommentsPresenter dialogFragmentCommentsPresenter;

    String productNum;
    List<ModelResultListParamsComment> commentParams;

    public DialogFragmentCommentsView(String productNum , List<ModelResultListParamsComment> commentParams){
        this.productNum = productNum;
        this.commentParams = commentParams;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_data_comment , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentDialogComment_btnBack);
        btnFilterComment = (ImageView) view.findViewById(R.id.imageView_fragmentDialogComment_btnFilterComment);
        listParams = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentDialogComment_listParams);
        listComment = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentDialogComment_listComment);
        checkNet = (View) view.findViewById(R.id.layout_fragmentDialogComment_checkNet);
        scrollView = (NestedScrollView) view.findViewById(R.id.scrollView_fragmentDialogComment);
    }


    private void preparationMVP() {
        dialogFragmentCommentsPresenter = new DialogFragmentCommentsPresenter(getContext() , productNum , commentParams , checkNet);
        dialogFragmentCommentsPresenter.onAttach(this);
    }


    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        btnFilterComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showListSortComment(v);
            }
        });
    }


    @Override
    public void readyRecyclerViewListParamsComments(RecyclerViewListParamsComments recyclerViewListParamsComments) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listParams.setLayoutManager(linearLayoutManager);
        listParams.setAdapter(recyclerViewListParamsComments);
    }

    private void showListSortComment(View view){
        PopupMenu popupMenu = new PopupMenu(getContext() , view);
        MenuInflater menuInflater=popupMenu.getMenuInflater();
        menuInflater.inflate(R.menu.menu_sort_search_comment , popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(this);
        popupMenu.show();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        int itemId = item.getItemId();
        int ItemNum = 0;
        switch (itemId){
            case R.id.item_menuSortSearchComment_itemOne:
                ItemNum = 0;
                break;
            case R.id.item_menuSortSearchComment_itemTwo:
                ItemNum = 1;
                break;
            case R.id.item_menuSortSearchComment_itemThree:
                ItemNum = 2;
                break;
        }

        listCommentGoToScrollYZero();
        dialogFragmentCommentsPresenter.onClickItemSortComment(ItemNum);
        return false;
    }

    @Override
    public void readyRecyclerViewListCommentProduct(RecyclerViewListCommentProduct recyclerViewListCommentProduct) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listComment.setLayoutManager(linearLayoutManager);
        listComment.setAdapter(recyclerViewListCommentProduct);

        scrollGetMoreData();
    }

    private void scrollGetMoreData() {

        scrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
            @Override
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                dialogFragmentCommentsPresenter.startGetMoreCommentProduct(v ,  scrollY , oldScrollY);
            }
        });
    }

    public void listCommentGoToScrollYZero() {
        listComment.setScrollY(0);
    }

    @Override
    public void onDestroy() {
        dialogFragmentCommentsPresenter.onDetach();
        super.onDestroy();
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }


}
