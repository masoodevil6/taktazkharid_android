package com.gogcompany.taktazkharid.Activities.product.DialogFragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;

import com.gogcompany.taktazkharid.R;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class DialogFragmentMoreDataProduct extends BottomSheetDialogFragment {

    View view;
    CardView btnShowChartPriceProduct , btnShowComparisionProducts , btnShareThisProduct;


    OnClickItemMoreDataProduct onClickItemMoreDataProduct;
    public DialogFragmentMoreDataProduct(OnClickItemMoreDataProduct onClickItemMoreDataProduct){
        this.onClickItemMoreDataProduct = onClickItemMoreDataProduct;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_more_data_product , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        actionPage();
    }

    private void castViews() {
        btnShowChartPriceProduct = (CardView) view.findViewById(R.id.cardView_dialogFragmentMoreDataProduct_btnShowChartPriceProduct);
        btnShowComparisionProducts = (CardView) view.findViewById(R.id.cardView_dialogFragmentMoreDataProduct_btnShowComparisionProducts);
        btnShareThisProduct = (CardView) view.findViewById(R.id.cardView_dialogFragmentMoreDataProduct_btnShareThisProduct);
    }

    private void actionPage() {
        btnShowChartPriceProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemMoreDataProduct.onClickItemChart();
                dismiss();
            }
        });
        btnShowComparisionProducts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemMoreDataProduct.onClickItemComparision();
                dismiss();
            }
        });
        btnShareThisProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemMoreDataProduct.onClickItemShare();
                dismiss();
            }
        });
    }

    public interface OnClickItemMoreDataProduct{
        void onClickItemChart();
        void onClickItemComparision();
        void onClickItemShare();
    }
}
