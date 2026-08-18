package com.gogcompany.taktazkharid.Activities.AddressClientPost;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelDataInputAddressClient;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultCities;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultCitiesAndCityParts;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultCityParts;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultDataAddressAndCities;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultListAddressClient;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.ArrayList;
import java.util.List;

public class DialogFragmentFormAddressClientPresenter implements DialogFragmentFormAddressClientContract.DialogFragmentFormAddressClientPresenter {

    DialogFragmentFormAddressClientContract.DialogFragmentFormAddressClientView view;
    DialogFragmentFormAddressClientModel dialogFragmentFormAddressClientModel;

    ButtonSubmitData buttonSubmitData;
    LoadingDataLayout loadingDataLayout;
    List<ModelResultCities> cities;
    List<ModelResultCityParts> cityParts;

    int selectedCityId = 1;
    int selectedCityPartId = 1;



    Context context;
    int addressId;
    View layoutCheckExistNet;
    public DialogFragmentFormAddressClientPresenter(Context context , int addressId , View layoutCheckExistNet , View btnSubAddress ){
        this.context = context;
        this.addressId = addressId;
        this.layoutCheckExistNet = layoutCheckExistNet;
        cities = new ArrayList<>();
        cityParts = new ArrayList<>();

        buttonSubmitData = new ButtonSubmitData(
                btnSubAddress,
                context.getString(R.string.dialogFragmentFormAddressClient_textView_titleBtnSubAddrssClient),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        submitDataFormAddressClient();
                    }
                });
    }


    @Override
    public void onAttach(DialogFragmentFormAddressClientContract.DialogFragmentFormAddressClientView view) {
        this.view = view;
        dialogFragmentFormAddressClientModel = new DialogFragmentFormAddressClientModel(context);

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getFormDataAddressClient();
            }
        });
    }





    private void getFormDataAddressClient() {
        if (addressId == 0){
            getDataCitiesAndParts();
        }
        else {
            getDataAddressClient();
        }
    }

    private void getDataAddressClient() {
        dialogFragmentFormAddressClientModel.setOnGetDataAddressClient(addressId,
                new DialogFragmentFormAddressClientModel.OnGetDataAddressClient() {
                    @Override
                    public void onGetData(ModelResultDataAddressAndCities data) {
                        readyDataAddress(data);
                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                });
    }

    private void getDataCitiesAndParts() {
        dialogFragmentFormAddressClientModel.setOnDataCityAndPart(1,
                new DialogFragmentFormAddressClientModel.OnDataCityAndPart() {
                    @Override
                    public void onGetData(ModelResultCitiesAndCityParts data) {
                        readyDataCitiesAndParts(data , 1 , 1 , false);
                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                });
    }





    private void readyDataAddress(ModelResultDataAddressAndCities data) {

        if (data.getDataAddress().getUserAddressId() == 0){
            Toast.makeText(context , context.getString(R.string.errorEmptyServerDataAddressClient) , Toast.LENGTH_SHORT).show();
            view.errorEmptyDataAddressClient();
        }
        else {
            readyDataCitiesAndParts(data.getDataCities() , data.getDataAddress().getCityId() , data.getDataAddress().getClityPartId() , true);

            ModelResultListAddressClient dataAddress = data.getDataAddress();
            view.readyDataFormAddressClient(
                    dataAddress.getUserAddressFamily() ,
                    dataAddress.getUserAddressPhone() ,
                    dataAddress.getUserAddressCodePost() ,
                    dataAddress.getUserAddress()
            );
        }
    }

    private void readyDataCitiesAndParts(ModelResultCitiesAndCityParts data , int cityId , int cityPartId , boolean isAddAddress) {
        cities = data.getCities();
        cityParts = data.getCityParts();

        view.statusFormAddressClient(isAddAddress);

        List<String> listCities = readyListCities();
        int itemCitySelected = getNumItemCitySelected(cityId);
        view.getCitiesAddress(listCities , itemCitySelected);

        List<String> listCityParts = readyListCityParts();
        int itemCityPartSelected = getNumItemCityPartSelected(cityPartId);
        view.getCityPartsAddress(listCityParts , itemCityPartSelected);
    }







    @Override
    public void onClickItemCity(int itemNum) {
        int cityId = 1;
        if (itemNum <= cities.size()){
            cityId = cities.get(itemNum).getCityId();
        }
        selectedCityId = cityId;

        dialogFragmentFormAddressClientModel.setOnGetListPartCities(cityId,
                new DialogFragmentFormAddressClientModel.OnGetListPartCities() {
                    @Override
                    public void onGetData(List<ModelResultCityParts> data) {
                        cityParts = data;
                        List<String> listCityParts = readyListCityParts();

                        int cityPartId = 0;
                        if (data.size() > 0){
                            cityPartId = data.get(0).getCityPartId();
                        }
                        selectedCityPartId = cityPartId;
                        int itemCityPartSelected = getNumItemCityPartSelected(cityPartId);

                        view.getCityPartsAddress(listCityParts , itemCityPartSelected);
                    }

                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errorGetListCityPart) , Toast.LENGTH_SHORT).show();
                    }
                });
    }


    @Override
    public void onClickItemCityPart(int itemNum) {
        int cityPartId = 1;
        if (itemNum <= cityParts.size()){
            cityPartId = cityParts.get(itemNum).getCityPartId();
        }
        selectedCityPartId = cityPartId;
    }






    private List<String> readyListCities(){
        List<String> listCities = new ArrayList<>();
        for (int i=0 ; i<cities.size() ; i++){
            listCities.add(cities.get(i).getCityName());
        }

        return listCities;
    }

    private int getNumItemCitySelected(int cityId){
        int numItem = 0;

        for (int i=0 ; i<cities.size() ; i++){
            if (cityId == cities.get(i).getCityId()){
                numItem = i;
                break;
            }
        }

        return numItem;
    }






    private List<String> readyListCityParts() {
        List<String> listCityParts = new ArrayList<>();
        for (int i=0 ; i<cityParts.size() ; i++){
            listCityParts.add(cityParts.get(i).getCityPartName());
        }

        return listCityParts;
    }

    private int getNumItemCityPartSelected(int CityPartId){
        int numItem = 0;

        for (int i=0 ; i<cityParts.size() ; i++){
            if (CityPartId == cityParts.get(i).getCityPartId()){
                numItem = i;
                break;
            }
        }

        return numItem;
    }















    private void submitDataFormAddressClient() {
        ModelDataInputAddressClient dataAddress = view.getDataInputAddressClient();
        dataAddress.setUserAddressId(addressId);
        dataAddress.setUserAddressCityId(selectedCityId);
        dataAddress.setUserAddressCityPartId(selectedCityPartId);


        if (dataAddress.getUserAddressFamily().equals("") ||
                dataAddress.getUserAddressPhone().equals("") ||
                dataAddress.getUserAddress().equals("") ||
                dataAddress.getUserAddressCodePost().equals("")){

            Toast.makeText(context , context.getString(R.string.errorEmptyInputDataFormAddressClient) , Toast.LENGTH_SHORT).show();

        }
        else {
            buttonSubmitData.showProgress();
            dialogFragmentFormAddressClientModel.setOnAddOrEditAddressClient(
                    dataAddress,
                    new DialogFragmentFormAddressClientModel.OnAddOrEditAddressClient() {
                        @Override
                        public void onGetData(List<ModelResultListAddressClient> data) {
                            buttonSubmitData.showButton();
                            Toast.makeText(context , context.getString(R.string.succSendDataFormAddressClient) , Toast.LENGTH_SHORT).show();
                            view.getResultAddOrEditAddressClient(data);

                        }

                        @Override
                        public void onGetError() {
                            buttonSubmitData.showButton();
                            Toast.makeText(context , context.getString(R.string.errorSendDataFormAddressClient) , Toast.LENGTH_SHORT).show();
                        }
                    });
        }


    }



    @Override
    public void onDetach() {
        view = null;
    }
}
