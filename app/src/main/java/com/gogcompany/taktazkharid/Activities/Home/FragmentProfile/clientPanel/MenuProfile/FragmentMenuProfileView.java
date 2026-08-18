package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.gogcompany.taktazkharid.R;

public class FragmentMenuProfileView extends Fragment
        implements FragmentMenuProfileContract.FragmentMenuProfileView , View.OnClickListener {

    FragmentMenuProfilePresenter fragmentMenuProfilePresenter;
    View view;

    ImageView avatarClient;
    TextView nameClient , numPriceClient;
    CardView btnChangePassword , btnExitProfile;
    CardView btnPanelProfileClient , btnListOrderClient , btnListFavoritesClient , btnListCommentClient , btnListCodeOffClient ,
            btnListAddressClient , btnListFavoritesArticlesClient ,btnListMyMessageClient ,  btnUpgradeMyPriceClient;
    View checkNet;


    OnClickItemPanelClient onClickItemPanelClient;
    public FragmentMenuProfileView(OnClickItemPanelClient onClickItemPanelClient){
        this.onClickItemPanelClient = onClickItemPanelClient;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_menu_profile , container , false);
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
        avatarClient = (ImageView) view.findViewById(R.id.imageView_fragmentMenuProfile_avatarClient);
        nameClient = (TextView) view.findViewById(R.id.textView_fragmentMenuProfile_nameClient);
        numPriceClient = (TextView) view.findViewById(R.id.textView_fragmentMenuProfile_numPriceClient);
        btnChangePassword = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnChangePassword);
        btnExitProfile = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnExitProfile);
        checkNet = (View) view.findViewById(R.id.layout_fragmentMenuProfile_checkNet);

        btnPanelProfileClient = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnPanelProfileClient);
        btnPanelProfileClient.setOnClickListener(this);
        btnListOrderClient = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnListOrderClient);
        btnListOrderClient.setOnClickListener(this);
        btnListFavoritesClient = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnListFavoritesClient);
        btnListFavoritesClient.setOnClickListener(this);
        btnListCommentClient = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnListCommentClient);
        btnListCommentClient.setOnClickListener(this);
        btnListCodeOffClient = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnListCodeOffClient);
        btnListCodeOffClient.setOnClickListener(this);
        btnListAddressClient = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnListAddressClient);
        btnListAddressClient.setOnClickListener(this);
        btnListFavoritesArticlesClient = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnListFavoritesArticlesClient);
        btnListFavoritesArticlesClient.setOnClickListener(this);
        btnListMyMessageClient = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnListMyMessageClient);
        btnListMyMessageClient.setOnClickListener(this);
        btnUpgradeMyPriceClient = (CardView) view.findViewById(R.id.cardView_fragmentMenuProfile_btnUpgradeMyPriceClient);
        btnUpgradeMyPriceClient.setOnClickListener(this);
    }

    private void preparationMVP() {
        fragmentMenuProfilePresenter = new FragmentMenuProfilePresenter(getContext() , getActivity(), getChildFragmentManager() , checkNet);
        fragmentMenuProfilePresenter.onAttach(this);
    }

    private void actionPage() {
        avatarClient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentMenuProfilePresenter.gotoFragmentDialogChangeAvatar();
            }
        });

        btnChangePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentMenuProfilePresenter.gotoFragmentDialogChangePassword();
            }
        });

        btnExitProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentMenuProfilePresenter.doExitProfile();
            }
        });

    }



    @Override
    public void getInfoClientProfile(String userName , String userPrice) {
        nameClient.setText(userName);
        numPriceClient.setText(userPrice);
    }

    @Override
    public void getAvatarPanelClient(Drawable drawableAvatar) {
        avatarClient.setImageDrawable(drawableAvatar);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {

        int viewId = v.getId();
        switch (viewId){
            case R.id.cardView_fragmentMenuProfile_btnPanelProfileClient:
                onClickItemPanelClient.onClickPanel("panelProfileClient");
                break;
            case R.id.cardView_fragmentMenuProfile_btnListOrderClient:
                onClickItemPanelClient.onClickPanel("panelListOrderClient");
                break;
            case R.id.cardView_fragmentMenuProfile_btnListFavoritesClient:
                onClickItemPanelClient.onClickPanel("ListFavoritesProductClient");
                break;
            case R.id.cardView_fragmentMenuProfile_btnListCommentClient:
                onClickItemPanelClient.onClickPanel("ListCommentClient");
                break;
            case R.id.cardView_fragmentMenuProfile_btnListCodeOffClient:
                onClickItemPanelClient.onClickPanel("ListCodeOffClient");
                break;
            case R.id.cardView_fragmentMenuProfile_btnListAddressClient:
                onClickItemPanelClient.onClickPanel("ListAddressClient");
                break;
            case R.id.cardView_fragmentMenuProfile_btnListFavoritesArticlesClient:
                onClickItemPanelClient.onClickPanel("ListFavoriteArticleClient");
                break;
            case R.id.cardView_fragmentMenuProfile_btnListMyMessageClient:
                onClickItemPanelClient.onClickPanel("ListMyMessageClient");
                break;
            case R.id.cardView_fragmentMenuProfile_btnUpgradeMyPriceClient:
                onClickItemPanelClient.onClickPanel("upgradeMyPriceClient");
                break;
        }
    }

    public interface OnClickItemPanelClient{
        void onClickPanel(String panelTitle);
    }


    @Override
    public void onDestroy() {
        fragmentMenuProfilePresenter.onDetach();
        super.onDestroy();
    }
}
