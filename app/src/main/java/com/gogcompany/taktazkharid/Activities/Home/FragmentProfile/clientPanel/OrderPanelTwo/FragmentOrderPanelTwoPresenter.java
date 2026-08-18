package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo;

import android.content.Context;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.InfoOrderClient.FragmentInfoOrderClientView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.ListOrderClient.FragmentListOrderClientView;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultDataOrderClient;
import com.gogcompany.taktazkharid.publicCode.PublicCodeFragmentManager;

public class FragmentOrderPanelTwoPresenter implements FragmentOrderPanelTwoContract.FragmentOrderPanelTwoPresenter {

    FragmentOrderPanelTwoContract.FragmentOrderPanelTwoView view;

    PublicCodeFragmentManager publicCodeFragmentManager;

    Context context;
    FragmentManager fragmentManager;
    public FragmentOrderPanelTwoPresenter(Context context , FragmentManager fragmentManager , int viewFragmentId){
        this.context = context;
        this.fragmentManager = fragmentManager;

        publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , viewFragmentId);
        Fragment fragmentPanel =  getFragmentListOrderClientView();
        prepareFragmentPanelOrder(fragmentPanel , "");
    }



    private void prepareFragmentPanelOrder(Fragment fragmentPanel , String panel) {
        if (fragmentPanel != null){
            publicCodeFragmentManager.commitFragment(fragmentPanel , panel);
        }
    }

    private FragmentListOrderClientView getFragmentListOrderClientView(){
        FragmentListOrderClientView fragmentListOrderClientView = new FragmentListOrderClientView(new FragmentListOrderClientView.OnGetOrderClient() {
            @Override
            public void onGetOrder(ModelResultDataOrderClient orderClient) {
                Fragment fragmentPanel =  getFragmentInfoOrderClientView(orderClient);
                prepareFragmentPanelOrder(fragmentPanel , "infoOrder");
            }
        });
        return fragmentListOrderClientView;
    }

    private FragmentInfoOrderClientView getFragmentInfoOrderClientView(ModelResultDataOrderClient orderClient){
        FragmentInfoOrderClientView fragmentInfoOrderClientView = new FragmentInfoOrderClientView(orderClient);
        return fragmentInfoOrderClientView;
    }




    @Override
    public void onAttach(FragmentOrderPanelTwoContract.FragmentOrderPanelTwoView view) {
        this.view = view;
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
