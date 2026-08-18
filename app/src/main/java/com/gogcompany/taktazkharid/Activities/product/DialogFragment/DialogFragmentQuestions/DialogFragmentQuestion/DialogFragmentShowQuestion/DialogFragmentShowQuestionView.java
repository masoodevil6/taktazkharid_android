package com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentShowQuestion;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListQuestionProduct;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public class DialogFragmentShowQuestionView extends DialogFragment
        implements DialogFragmentShowQuestionContract.DialogFragmentShowQuestionView , PopupMenu.OnMenuItemClickListener {

    View view;
    DialogFragmentShowQuestionPresenter dialogFragmentShowQuestionPresenter;

    ImageView btnBack , btnFilterComment;
    RecyclerView listQuestion;
    View checkNet;
    ExtendedFloatingActionButton submitQuestion;

    String productNum;
    String productTitle;
    public DialogFragmentShowQuestionView(String productNum , String productTitle){
        this.productNum = productNum;
        this.productTitle = productTitle;
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_show_question , container , false);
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
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentDialogShowQuestion_btnBack);
        btnFilterComment = (ImageView) view.findViewById(R.id.imageView_fragmentDialogShowQuestion_btnFilterQuestion);
        checkNet = (View) view.findViewById(R.id.layout_fragmentDialogShowQuestion_checkNet);
        listQuestion = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentDialogShowQuestion_listQuestion);
        submitQuestion = (ExtendedFloatingActionButton) view.findViewById(R.id.floatActionButton_fragmentDialogShowQuestion_submitQuestion);
    }

    private void preparationMVP() {
        dialogFragmentShowQuestionPresenter = new DialogFragmentShowQuestionPresenter(
                getContext() ,
                productNum ,
                productTitle,
                checkNet ,
                getChildFragmentManager()
        );
        dialogFragmentShowQuestionPresenter.onAttach(this);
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
                showListSortQuestion(v);
            }
        });

        submitQuestion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogFragmentShowQuestionPresenter.gotoDialogSubmitQuestion();
            }
        });
    }

    private void showListSortQuestion(View view) {
        PopupMenu popupMenu = new PopupMenu(getContext() , view);
        MenuInflater menuInflater=popupMenu.getMenuInflater();
        menuInflater.inflate(R.menu.menu_sort_search_question , popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(this);
        popupMenu.show();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        int itemId = item.getItemId();
        int ItemNum = 0;
        switch (itemId){
            case R.id.item_menuSortSearchQuestion_itemOne:
                ItemNum = 0;
                break;
            case R.id.item_menuSortSearchQuestion_itemTwo:
                ItemNum = 1;
                break;
            case R.id.item_menuSortSearchQuestion_itemThree:
                ItemNum = 2;
                break;
        }

        dialogFragmentShowQuestionPresenter.onClickItemSortQuestion(ItemNum);
        return false;
    }


    @Override
    public void readyRecyclerViewListQuestionProduct(RecyclerViewListQuestionProduct recyclerViewListQuestionProduct) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listQuestion.setLayoutManager(linearLayoutManager);
        listQuestion.setAdapter(recyclerViewListQuestionProduct);
        scrollGetMoreData();
    }

    private void scrollGetMoreData() {
        listQuestion.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                dialogFragmentShowQuestionPresenter.startGetMoreQuestionProduct(linearLayoutManager);
            }
        });
    }


    @Override
    public void onDestroy() {
        dialogFragmentShowQuestionPresenter.onDetach();
        super.onDestroy();
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }


}
