package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MessageClientPanelEight;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListMessageClient;

public class FragmentMessageClientPanelView extends Fragment
        implements FragmentMessageClientPanelContract.FragmentMessageClientPanelView {

    FragmentMessageClientPanelPresenter fragmentMessageClientPanelPresenter;
    View view;

    ImageView btnBack;
    RecyclerView listMessages;
    LinearLayout layoutEmptyListMessage;
    View checkNet;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_message_client_panel , container , false);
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
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentMessageClientPanel_btnBack);
        listMessages = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentMessageClientPanel_listMessages);
        layoutEmptyListMessage = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentMessageClientPanel_layoutEmptyListMessage);
        checkNet = (View) view.findViewById(R.id.layout_fragmentMessageClientPanel_checkNet);
    }

    private void preparationMVP() {
        fragmentMessageClientPanelPresenter = new FragmentMessageClientPanelPresenter(getContext() , checkNet);
        fragmentMessageClientPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
    }

    @Override
    public void readyRecyclerViewListMessageClient(boolean existMessageClient, RecyclerViewListMessageClient recyclerViewListMessageClient) {
        if (existMessageClient){
            layoutEmptyListMessage.setVisibility(View.GONE);
            listMessages.setVisibility(View.VISIBLE);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listMessages.setLayoutManager(linearLayoutManager);
            listMessages.setAdapter(recyclerViewListMessageClient);
            scrollGetMoreData();
        }
        else {
            layoutEmptyListMessage.setVisibility(View.VISIBLE);
            listMessages.setVisibility(View.GONE);
        }
    }

    private void scrollGetMoreData() {
        listMessages.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                fragmentMessageClientPanelPresenter.startGetMoreListMessageClient(linearLayoutManager);
            }
        });
    }

    @Override
    public void onDestroy() {
        fragmentMessageClientPanelPresenter.onDetach();
        super.onDestroy();
    }
}
