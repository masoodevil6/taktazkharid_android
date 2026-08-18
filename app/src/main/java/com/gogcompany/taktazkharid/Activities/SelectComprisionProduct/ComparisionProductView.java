package com.gogcompany.taktazkharid.Activities.SelectComprisionProduct;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListSelectProductComparision;
import com.gogcompany.taktazkharid.models.Product.ModelResultBrandCategory;
import com.gogcompany.taktazkharid.models.Product.ModelResultProductSearch;

import java.util.List;

public class ComparisionProductView extends DialogFragment
        implements ComparisionProductContract.ComparisionProductView , AdapterView.OnItemSelectedListener {

    ImageView iconBack;
    LinearLayout layoutSearcher , OffFocusSearcher;
    Spinner selectBrand;
    EditText searcher;
    InputMethodManager imm;
    View checkNet;
    CoordinatorLayout layoutDataProducts;
    RecyclerView listProduct;

    ComparisionProductPresenter comparisionProductPresenter;
    View view;

    String productSelected;
    int categoryId;
    OnClickItemProductComparision onClickItemProductComparision;
    public ComparisionProductView(int categoryId ,String productSelected,  OnClickItemProductComparision onClickItemProductComparision){
        this.categoryId = categoryId;
        this.productSelected = productSelected;
        this.onClickItemProductComparision = onClickItemProductComparision;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_add_coparision_product , container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        CastViews();
        preparationMVP();
        actionPage();
    }

    private void CastViews() {
        checkNet = (View) view.findViewById(R.id.layout_fragmentAddComparisionProduct_checkNet);
        layoutDataProducts = (CoordinatorLayout) view.findViewById(R.id.coordinator_fragmentAddComparisionProduct_layoutDataProducts);

        iconBack = (ImageView) view.findViewById(R.id.imageView_fragmentAddComparisionProduct_iconBack);

        imm = (InputMethodManager) getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
        layoutSearcher = (LinearLayout) view.findViewById(R.id.layout_fragmentAddComparisionProduct_searcher);
        OffFocusSearcher = (LinearLayout) view.findViewById(R.id.layout_fragmentAddComparisionProduct_OffFocusSearcher);
        searcher = (EditText) view.findViewById(R.id.editText_fragmentAddComparisionProduct_searcher);

        selectBrand = (Spinner) view.findViewById(R.id.spinner_fragmentAddComparisionProduct_selectBrand);

        listProduct = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentAddComparisionProduct_listProduct);
    }

    private void preparationMVP() {
        comparisionProductPresenter = new ComparisionProductPresenter(getContext() , categoryId , productSelected , checkNet);
        comparisionProductPresenter.onAttach(this);
    }

    private void actionPage() {
        iconBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        layoutSearcher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OffFocusSearcher.setVisibility(View.GONE);
                searcher.setVisibility(View.VISIBLE);
                searcher.requestFocus();
                imm.showSoftInput(searcher, InputMethodManager.SHOW_IMPLICIT);
            }
        });

        searcher.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (event.getAction() == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_ENTER) {
                    comparisionProductPresenter.addTextSearchProduct(searcher.getText().toString());
                    return true;
                }
                return false;
            }
        });

        selectBrand.setOnItemSelectedListener(this);
    }


    @Override
    public void readyLayoutComparisionProduct(List<String> listBrands) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(
                getContext() ,
                android.R.layout.simple_spinner_item,
                listBrands
        );
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        selectBrand.setAdapter(arrayAdapter);
    }

    @Override
    public void readyRecyclerViewSelectProductComparision(RecyclerViewListSelectProductComparision recyclerViewListSelectProductComparision) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listProduct.setLayoutManager(linearLayoutManager);
        listProduct.setAdapter(recyclerViewListSelectProductComparision);
        scrollGetMoreData();
    }


    private void scrollGetMoreData() {
        listProduct.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                comparisionProductPresenter.startGetMoreProductComparision(linearLayoutManager);
            }
        });
    }

    @Override
    public void setOnClickItemProductComparision(String productNum, String productTitle) {
        onClickItemProductComparision.onClickItem(productNum , productTitle);
    }

    @Override
    public void clearTextSearchProduct() {
        searcher.setText("");
    }



    @Override
    public void onDestroy() {
        comparisionProductPresenter.onDetach();
        super.onDestroy();
    }


    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        comparisionProductPresenter.selectBrandSearchProduct(position);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }



    public interface OnClickItemProductComparision{
        void onClickItem(String productNum, String productTitle);
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }

}
