package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.R;

public class FragmentOrderPanelTwoView extends Fragment
        implements FragmentOrderPanelTwoContract.FragmentOrderPanelTwoView {

    FragmentOrderPanelTwoPresenter fragmentOrderPanelTwoPresenter;
    View view;


    FragmentManager fragmentManager;
    public FragmentOrderPanelTwoView(FragmentManager fragmentManager){
        this.fragmentManager = fragmentManager;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_order_panel_two , container , false);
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

    }

    private void preparationMVP() {
        fragmentOrderPanelTwoPresenter = new FragmentOrderPanelTwoPresenter(getContext() , fragmentManager , R.id.frameLayout_fragmentOrderPanelTwo_viewFragment);
        fragmentOrderPanelTwoPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void onDestroy() {
        fragmentOrderPanelTwoPresenter.onDetach();
        super.onDestroy();
    }
}
