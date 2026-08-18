package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.addressPanelSix;

import android.content.Context;
import android.view.View;

import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.Activities.AddressClientPost.DialogFragmentFormAddressClientView;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListAddressClient;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultListAddressClient;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class FragmentAddressPanelPresenter implements FragmentAddressPanelContract.FragmentAddressPanelPresenter {

    private final String BACK_STACK_DIALOG_FRAGMENT_FORM_ADDRESS = "FORM_ADDRESS_CLIENT";

    FragmentAddressPanelContract.FragmentAddressPanelView view;
    FragmentAddressPanelModel fragmentAddressPanelModel;

    LoadingDataLayout loadingDataLayout;

    Context context;
    View layoutCheckExistNet;
    FragmentManager fragmentManager;
    public FragmentAddressPanelPresenter(Context context , View layoutCheckExistNet , FragmentManager fragmentManager){
        this.context = context;
        this.layoutCheckExistNet = layoutCheckExistNet;
        this.fragmentManager = fragmentManager;
    }

    @Override
    public void onAttach(FragmentAddressPanelContract.FragmentAddressPanelView view) {
        this.view = view;
        fragmentAddressPanelModel = new FragmentAddressPanelModel(context);

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetListAddressClient();
            }
        });
    }

    private void setOnGetListAddressClient() {
        fragmentAddressPanelModel.setOnGetAllAddressClient(
                new FragmentAddressPanelModel.OnGetAllAddressClient() {
                    @Override
                    public void onGetData(List<ModelResultListAddressClient> data) {
                        readyRecyclerViewListAddressClient(data);
                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                }
        );
    }


    private void readyRecyclerViewListAddressClient(List<ModelResultListAddressClient> data) {
        RecyclerViewListAddressClient recyclerViewListAddressClient = new RecyclerViewListAddressClient(
                context, data,
                new RecyclerViewListAddressClient.OnClickItemAddressClient() {
                    @Override
                    public void onClickGoEditAddress(int addressId) {
                        gotoEditAddressClient(addressId);
                    }

                    @Override
                    public void onClickDeleteAddress(int addressId) {
                        startOnDeleteAddressClient(addressId);
                    }
                }
        );

        boolean existListAddress = false;
        if (data.size()>0){
            existListAddress = true;
        }

        boolean isFullAddress = true;
        if (data.size() < 5){
            isFullAddress = false;
        }

        view.readyRecyclerViewListAddressClient(existListAddress , isFullAddress , recyclerViewListAddressClient);
    }

    private void startOnDeleteAddressClient(int addressId){
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnDeleteAddressClient(addressId);
            }
        });
    }

    private void setOnDeleteAddressClient(int addressId){
        fragmentAddressPanelModel.setOnDeleteAddressClient(
                addressId,
                new FragmentAddressPanelModel.OnGetAllAddressClient() {
                    @Override
                    public void onGetData(List<ModelResultListAddressClient> data) {
                        readyRecyclerViewListAddressClient(data);
                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                });
    }


    @Override
    public void gotoAddNewAddressClient() {
        gotoDialogFragmentFormAddressClient(0);
    }

    private void gotoEditAddressClient(int addressId) {
        gotoDialogFragmentFormAddressClient(addressId);
    }


    private void gotoDialogFragmentFormAddressClient(int addressId){
        DialogFragmentFormAddressClientView dialogFragmentFormAddressClientView =
                new DialogFragmentFormAddressClientView(addressId,
                        new DialogFragmentFormAddressClientView.OnGetResultActionAddress() {
                            @Override
                            public void onGetData(List<ModelResultListAddressClient> data) {
                                readyRecyclerViewListAddressClient(data);
                            }
                        });

        dialogFragmentFormAddressClientView.show(fragmentManager , BACK_STACK_DIALOG_FRAGMENT_FORM_ADDRESS);
    }



    @Override
    public void onDetach() {
        view = null;
    }
}
