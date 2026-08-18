package com.gogcompany.taktazkharid.Activities.AddressClientPost;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelDataInputAddressClient;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultListAddressClient;

import java.util.List;

public class DialogFragmentFormAddressClientView extends DialogFragment
        implements DialogFragmentFormAddressClientContract.DialogFragmentFormAddressClientView {

    DialogFragmentFormAddressClientPresenter dialogFragmentFormAddressClientPresenter;
    View view;

    ImageView btnClose;
    TextView titlePage;
    EditText valAddressFamily , valPhone , valCodePost , valAddress;
    View btnSubAddress , checkNet;
    Spinner valCityName , valCityPartName;

    boolean startSelection = false;

    int addressId;
    OnGetResultActionAddress onGetResultActionAddress;
    public DialogFragmentFormAddressClientView(int addressId , OnGetResultActionAddress onGetResultActionAddress){
        this.addressId = addressId;
        this.onGetResultActionAddress = onGetResultActionAddress;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_fragment_form_address_client , container , false);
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
        btnClose = (ImageView) view.findViewById(R.id.imageView_dialogFragmentFormAddressClient_btnClose);
        titlePage = (TextView) view.findViewById(R.id.textView_dialogFragmentFormAddressClient_titlePage);
        valAddressFamily = (EditText) view.findViewById(R.id.editText_dialogFragmentFormAddressClient_valAddressFamily);
        valPhone = (EditText) view.findViewById(R.id.editText_dialogFragmentFormAddressClient_valPhone);
        valCityName = (Spinner) view.findViewById(R.id.spinner_dialogFragmentFormAddressClient_valCityName);
        valCityPartName = (Spinner) view.findViewById(R.id.spinner_dialogFragmentFormAddressClient_valCityPartName);
        valCodePost = (EditText) view.findViewById(R.id.editText_dialogFragmentFormAddressClient_valCodePost);
        valAddress = (EditText) view.findViewById(R.id.editText_dialogFragmentFormAddressClient_valAddress);
        btnSubAddress = (View) view.findViewById(R.id.layout_dialogFragmentFormAddressClient_btnSubAddress);
        checkNet = (View) view.findViewById(R.id.layout_dialogFragmentFormAddressClient_checkNet);
    }

    private void preparationMVP() {
        dialogFragmentFormAddressClientPresenter = new DialogFragmentFormAddressClientPresenter(getContext() , addressId ,checkNet , btnSubAddress);
        dialogFragmentFormAddressClientPresenter.onAttach(this);
    }

    private void actionPage() {
        btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }


    @Override
    public void errorEmptyDataAddressClient() {
        dismiss();
    }


    @Override
    public void statusFormAddressClient(boolean isAddAddress) {
        if (isAddAddress){
            titlePage.setText(getContext().getString(R.string.dialogFragmentFormAddressClient_textView_titleAddAddressClent));
        }
        else {
            titlePage.setText(getContext().getString(R.string.dialogFragmentFormAddressClient_textView_titleEditAddressClent));
        }
    }


    @Override
    public void readyDataFormAddressClient(String familyClient, String PhoneAddress, String CodePostAddress, String address) {
        valAddressFamily.setText(familyClient);
        valPhone.setText(PhoneAddress);
        valCodePost.setText(CodePostAddress);
        valAddress.setText(address);
    }

    @Override
    public void getCitiesAddress(List<String> cities, int numItemSelected) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext() , android.R.layout.simple_spinner_item , cities);
        arrayAdapter.setDropDownViewResource( android.R.layout.simple_spinner_dropdown_item);
        valCityName.setAdapter(arrayAdapter);
        if (numItemSelected > 0){
            valCityName.setSelection(numItemSelected);
        }

        valCityName.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (startSelection){
                    dialogFragmentFormAddressClientPresenter.onClickItemCity(position);
                }
                else {
                    startSelection = true;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    @Override
    public void getCityPartsAddress(List<String> cityParts, int numItemSelected) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext() , android.R.layout.simple_spinner_item , cityParts);
        arrayAdapter.setDropDownViewResource( android.R.layout.simple_spinner_dropdown_item);
        valCityPartName.setAdapter(arrayAdapter);
        if (numItemSelected > 0){
            valCityPartName.setSelection(numItemSelected);
        }


        valCityPartName.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                dialogFragmentFormAddressClientPresenter.onClickItemCityPart(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }




    @Override
    public ModelDataInputAddressClient getDataInputAddressClient() {
        ModelDataInputAddressClient dataAddress = new ModelDataInputAddressClient();
        dataAddress.setUserAddressFamily(valAddressFamily.getText().toString());
        dataAddress.setUserAddressPhone(valPhone.getText().toString());
        dataAddress.setUserAddressCodePost(valCodePost.getText().toString());
        dataAddress.setUserAddress(valAddress.getText().toString());

        return dataAddress;
    }

    @Override
    public void getResultAddOrEditAddressClient(List<ModelResultListAddressClient> listAddressClients) {
        onGetResultActionAddress.onGetData(listAddressClients);
        dismiss();
    }

    public interface OnGetResultActionAddress{
        void onGetData(List<ModelResultListAddressClient> data);
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }


    @Override
    public void onDestroy() {
        dialogFragmentFormAddressClientPresenter.onDetach();
        super.onDestroy();
    }
}
