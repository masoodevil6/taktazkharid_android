package com.gogcompany.taktazkharid.Activities.AddressClientPost;

import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelDataInputAddressClient;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultListAddressClient;

import java.util.List;

public interface DialogFragmentFormAddressClientContract {
    interface DialogFragmentFormAddressClientView extends BaseView{
        void errorEmptyDataAddressClient();

        void statusFormAddressClient(boolean isAddAddress);
        void readyDataFormAddressClient(String familyClient , String PhoneAddress ,String CodePostAddress ,String address);
        void getCitiesAddress(List<String> cities , int numItemSelected);
        void getCityPartsAddress(List<String> cityParts , int numItemSelected);

        ModelDataInputAddressClient getDataInputAddressClient();

        void getResultAddOrEditAddressClient(List<ModelResultListAddressClient> listAddressClients);
    }
    interface DialogFragmentFormAddressClientPresenter extends BasePresenter<DialogFragmentFormAddressClientView>{

        void onClickItemCity(int itemNum);
        void onClickItemCityPart(int itemNum);
    }
}
