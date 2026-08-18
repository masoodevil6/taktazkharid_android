package com.gogcompany.taktazkharid.Activities.Home.SearchFragmentDialog;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultSearchBrand;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultSearchCategory;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewResultSearchProduct;
import com.gogcompany.taktazkharid.RecyclerView.Public.RecyclerViewSearchHistory;

public class SearchFragmentDialogView extends DialogFragment
        implements SearchFragmentDialogContract.SearchFragmentDialogView {

    public static final String BACK_STACK_SEARCH_DIALOG_FRAGMENT = "SEARCH_CATEGORY_AND_PRODUCT";

    View view;
    SearchFragmentDialogPresenter searchFragmentDialogPresenter;

    InputMethodManager imm;

    EditText searcher;
    View layoutCheckExistNet;
    ImageView iconBack;

    RelativeLayout LayoutResultProductSearch , layoutResultBrandSearch , layoutResultCategorySearch;
    RecyclerView listSearchHistory , listProductSearch , listBrand , listCategory;
    LinearLayout layoutNotExistResultSearch , layoutResultSearch;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_search_in_home_activity, container , false);
        return view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setStyle(DialogFragment.STYLE_NORMAL,
                android.R.style.Theme_Black_NoTitleBar_Fullscreen);

        castViews();
        preparationMVP();
        actionPage();
    }


    private void castViews() {
        searcher = (EditText) view.findViewById(R.id.editText_fragmentSearch_searcher);
        layoutCheckExistNet = (View) view.findViewById(R.id.layout_fragmentSearchData_checkNet);
        listSearchHistory = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentSearch_listSearchHistory);

        layoutResultSearch = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentSearch_resultSearch);

        LayoutResultProductSearch = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentSearch_resultProductSearch);
        listProductSearch = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentSearch_listProductSearch);

        layoutResultBrandSearch = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentSearch_resultBrandSearch);
        listBrand = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentSearch_listBrand);

        layoutResultCategorySearch = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentSearch_resultCategorySearch);
        listCategory = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentSearch_listCategory);

        layoutNotExistResultSearch = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentSearch_notExistResultSearch);

        iconBack = (ImageView) view.findViewById(R.id.imageView_fragmentSearch_iconBack);
    }

    private void preparationMVP() {
        searchFragmentDialogPresenter = new SearchFragmentDialogPresenter(getContext() , layoutCheckExistNet);
        searchFragmentDialogPresenter.onAttach(this);
    }

    private void actionPage() {
        searcher.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (event.getAction() == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_ENTER) {
                    doSearchWordInserted(searcher.getText().toString().length());
                    return true;
                }
                return false;
            }
        });

        iconBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
                imm.toggleSoftInput(InputMethodManager.HIDE_IMPLICIT_ONLY, 0);
            }
        });
    }


    private void doSearchWordInserted(int lengthWord){
        if (lengthWord >= 3){
            searchFragmentDialogPresenter.searchDataInserted(searcher.getText().toString() , true);
            imm.toggleSoftInput(InputMethodManager.HIDE_IMPLICIT_ONLY, 0);
        }
    }



    @Override
    public void getResultSearchUser(String search ,  Boolean attach ,RecyclerViewSearchHistory recyclerViewSearchHistory) {
        if (/*!search.equals("") ||*/ attach){
            searcher.setText(search);
        }
        LinearLayoutManager linearLayoutManagerForSearchHistory = new LinearLayoutManager(getContext() , RecyclerView.HORIZONTAL , false);
        listSearchHistory.setLayoutManager(linearLayoutManagerForSearchHistory);
        listSearchHistory.setAdapter(recyclerViewSearchHistory);
    }

    @Override
    public void getResultSearch(RecyclerViewResultSearchProduct recyclerViewResultSearchProduct ,
                                RecyclerViewResultSearchBrand recyclerViewResultSearchBrand ,
                                RecyclerViewResultSearchCategory recyclerViewResultSearchCategory) {
        if (recyclerViewResultSearchProduct != null || recyclerViewResultSearchBrand != null || recyclerViewResultSearchCategory !=null){
            layoutNotExistResultSearch.setVisibility(View.GONE);
            layoutResultSearch.setVisibility(View.VISIBLE);
            ShowResultSearchProductList(recyclerViewResultSearchProduct);
            ShowResultSearchBrandList(recyclerViewResultSearchBrand);
            ShowResultSearchCategoryList(recyclerViewResultSearchCategory);
        }
        else {
            layoutNotExistResultSearch.setVisibility(View.VISIBLE);
            layoutResultSearch.setVisibility(View.GONE);
        }
        imm.toggleSoftInput(InputMethodManager.HIDE_IMPLICIT_ONLY, 0);
    }


    private void ShowResultSearchProductList(RecyclerViewResultSearchProduct recyclerViewResultSearchProduct){
        if (recyclerViewResultSearchProduct == null){
            LayoutResultProductSearch.setVisibility(View.GONE);
        }
        else {
            LayoutResultProductSearch.setVisibility(View.VISIBLE);
            LinearLayoutManager linearLayoutManagerForSearchProduct = new LinearLayoutManager(getContext() , RecyclerView.HORIZONTAL , false);
            listProductSearch.setLayoutManager(linearLayoutManagerForSearchProduct);
            listProductSearch.setAdapter(recyclerViewResultSearchProduct);
        }
    }

    private void ShowResultSearchBrandList( RecyclerViewResultSearchBrand recyclerViewResultSearchBrand){
        if (recyclerViewResultSearchBrand == null){
            layoutResultBrandSearch.setVisibility(View.GONE);
        }
        else {
            layoutResultBrandSearch.setVisibility(View.VISIBLE);
            LinearLayoutManager linearLayoutManagerForSearchBrand = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listBrand.setLayoutManager(linearLayoutManagerForSearchBrand);
            listBrand.setAdapter(recyclerViewResultSearchBrand);
        }
    }

    private void ShowResultSearchCategoryList( RecyclerViewResultSearchCategory recyclerViewResultSearchCategory){
        if (recyclerViewResultSearchCategory == null){
            layoutResultCategorySearch.setVisibility(View.GONE);
        }
        else {
            layoutResultCategorySearch.setVisibility(View.VISIBLE);
            LinearLayoutManager linearLayoutManagerForSearchCategory = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listCategory.setLayoutManager(linearLayoutManagerForSearchCategory);
            listCategory.setAdapter(recyclerViewResultSearchCategory);
        }
    }




    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }

    @Override
    public void onStart() {
        super.onStart();
        searcher.requestFocus();
        imm = (InputMethodManager) getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.toggleSoftInput(InputMethodManager.SHOW_FORCED, 0);
        layoutNotExistResultSearch.setVisibility(View.GONE);
        layoutResultSearch.setVisibility(View.GONE);
    }

    @Override
    public void onDestroy() {
        searchFragmentDialogPresenter.onDetach();
        super.onDestroy();
    }
}
