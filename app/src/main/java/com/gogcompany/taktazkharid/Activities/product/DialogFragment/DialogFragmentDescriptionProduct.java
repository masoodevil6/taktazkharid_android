package com.gogcompany.taktazkharid.Activities.product.DialogFragment;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.gogcompany.taktazkharid.R;

public class DialogFragmentDescriptionProduct extends DialogFragment {

    View view;
    ImageView btnExitFromDescription;
    TextView txtDescriptionProduct;

    Context context;
    String descriptionProduct;
    public DialogFragmentDescriptionProduct(Context context , String descriptionProduct){
        this.context = context;
        this.descriptionProduct = descriptionProduct;
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_form_description_product , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        actionPage();
    }

    private void castViews() {
        btnExitFromDescription = (ImageView) view.findViewById(R.id.imageView_dialogFragmentDescriptionProduct_btnExitFromDescription);
        txtDescriptionProduct = (TextView) view.findViewById(R.id.textView_dialogFragmentDescriptionProduct_txtDescriptionProduct);
    }

    private void actionPage() {
        Spanned description = Html.fromHtml(descriptionProduct);
        txtDescriptionProduct.setText(description);

        btnExitFromDescription.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }
}
