package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.gogcompany.taktazkharid.R;

public class FragmentPanelView extends Fragment
        implements FragmentPanelContract.FragmentPanelView {

    View view;
    FragmentPanelPresenter fragmentPanelPresenter;

    public FragmentPanelView(){

    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_panel_in_profile_home_activity, container , false);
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
        fragmentPanelPresenter = new FragmentPanelPresenter(getContext() , getParentFragmentManager());
        fragmentPanelPresenter.onAttach(this);
    }

    private void actionPage() {

    }


    @Override
    public void onDestroy() {
        fragmentPanelPresenter.onDetach();
        super.onDestroy();
    }
}
