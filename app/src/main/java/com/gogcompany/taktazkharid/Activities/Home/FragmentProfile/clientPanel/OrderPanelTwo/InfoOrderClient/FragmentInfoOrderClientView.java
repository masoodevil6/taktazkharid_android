package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient;

import android.media.Image;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListPackageBasket;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultDataOrderClient;

public class FragmentInfoOrderClientView extends Fragment
        implements FragmentInfoOrderClientContract.FragmentInfoOrderClientView {

    FragmentInfoOrderClientPresenter fragmentInfoOrderClientPresenter;
    View view;

    ImageView btnBack;
    View layoutStatusOrderClient , layoutInfoPaymentOrderClient , layoutInfoTransactionOrderClient , layoutInfoPostOrderClient ;
    LinearLayout layoutUserCommentOrderClient , layoutSelectStatusOrderClient , layoutFormSubmit , layoutFormLastUserComment;
    CardView btnPaymentOrder , btnCancelOrder , btnUserCommentOrder;
    RecyclerView listBasketOrder;
    EditText userCommentOrder;
    TextView textUserComment;

    ModelResultDataOrderClient orderClient;
    public FragmentInfoOrderClientView(ModelResultDataOrderClient orderClient){
        this.orderClient = orderClient;
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_info_order_client , container , false);
        return view;
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }


    private void castViews() {
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentInfoOrderClient_btnBack);
        layoutStatusOrderClient = (View) view.findViewById(R.id.view_layoutStatusOrderClient_layoutStatusOrderClient);

        layoutSelectStatusOrderClient = (LinearLayout) view.findViewById(R.id.linearLayout_layoutStatusOrderClient_layoutSelectStatusOrderClient);
        btnPaymentOrder = (CardView) view.findViewById(R.id.cardView_layoutStatusOrderClient_btnPaymentOrder);
        btnCancelOrder = (CardView) view.findViewById(R.id.cardView_layoutStatusOrderClient_btnCancelOrder);

        listBasketOrder = (RecyclerView) view.findViewById(R.id.recyclerView_layoutStatusOrderClient_listBasketOrder);

        layoutInfoPaymentOrderClient = (View) view.findViewById(R.id.view_layoutStatusOrderClient_layoutInfoPaymentOrderClient);
        layoutInfoTransactionOrderClient = (View) view.findViewById(R.id.view_layoutStatusOrderClient_layoutInfoTransactionOrderClient);
        layoutInfoPostOrderClient = (View) view.findViewById(R.id.view_layoutStatusOrderClient_layoutInfoPostOrderClient);

        layoutUserCommentOrderClient = (LinearLayout) view.findViewById(R.id.linearLayout_layoutStatusOrderClient_layoutUserCommentOrderClient);
        btnUserCommentOrder = (CardView) view.findViewById(R.id.cardView_layoutStatusOrderClient_btnUserCommentOrder);
        userCommentOrder = (EditText) view.findViewById(R.id.editView_layoutStatusOrderClient_userCommentOrder);

        layoutFormSubmit = (LinearLayout) view.findViewById(R.id.linearLayout_layoutStatusOrderClient_layoutFormSubmit);
        layoutFormLastUserComment = (LinearLayout) view.findViewById(R.id.linearLayout_layoutStatusOrderClient_layoutFormLastUserComment);
        textUserComment = (TextView) view.findViewById(R.id.textView_fragmentInfoOrderClient_textUserComment);
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void preparationMVP() {
        fragmentInfoOrderClientPresenter = new FragmentInfoOrderClientPresenter(
                getContext() , orderClient ,
                layoutStatusOrderClient , layoutInfoPaymentOrderClient , layoutInfoTransactionOrderClient , layoutInfoPostOrderClient);
        fragmentInfoOrderClientPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
        btnPaymentOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentInfoOrderClientPresenter.onClickPaymentOrderClient();
            }
        });
        btnCancelOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentInfoOrderClientPresenter.onClickCancelOrderClient();
            }
        });
        btnUserCommentOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentInfoOrderClientPresenter.onClickUserCommentOrderClient(userCommentOrder.getText().toString());
            }
        });
    }

    @Override
    public void visibleFormCancelOrPaymentOrderClient(boolean visible) {
        if (visible){
            layoutSelectStatusOrderClient.setVisibility(View.VISIBLE);
        }
        else {
            layoutSelectStatusOrderClient.setVisibility(View.GONE);
        }
    }

    @Override
    public void visibleFormUserCimmentOrderClient(boolean visibleUserComment , String orderComment) {
        if (visibleUserComment){
            layoutUserCommentOrderClient.setVisibility(View.VISIBLE);

            if (orderComment.equals("")){
                layoutFormSubmit.setVisibility(View.VISIBLE);
                layoutFormLastUserComment.setVisibility(View.GONE);
            }
            else {
                layoutFormSubmit.setVisibility(View.GONE);
                layoutFormLastUserComment.setVisibility(View.VISIBLE);
                textUserComment.setText(orderComment);
            }
        }
        else {
            layoutUserCommentOrderClient.setVisibility(View.GONE);
        }
    }

    @Override
    public void readyRecyclerViewListPackageBasket(RecyclerViewListPackageBasket recyclerViewListPackageBasket) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listBasketOrder.setLayoutManager(linearLayoutManager);
        listBasketOrder.setAdapter(recyclerViewListPackageBasket);
    }

    @Override
    public void onDestroy() {
        fragmentInfoOrderClientPresenter.onDetach();
        super.onDestroy();
    }
}
