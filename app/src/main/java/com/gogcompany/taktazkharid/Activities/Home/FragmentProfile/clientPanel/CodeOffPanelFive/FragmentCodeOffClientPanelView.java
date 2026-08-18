package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CodeOffPanelFive;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListCodeOffClientPanel;

public class FragmentCodeOffClientPanelView extends Fragment
        implements FragmentCodeOffClientPanelContract.FragmentCodeOffClientPanelView{

    View view;
    FragmentCodeOffClientPanelPresenter fragmentCodeOffClientPanelPresenter;

    ImageView btnBack;
    CardView btnTabSearchCodeOff , btnTabListCodeOff;
    TextView titleTabSearchCodeOff , titleTabListCodeOff;
    LinearLayout layoutListCodeOff;
    RelativeLayout layoutSearchCodeOff;
    View checkNet;

    EditText valSearchCodeOff;
    View searchCodeOff;

    RecyclerView listCodeOff;
    LinearLayout layoutEmptyListCodeOff;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_code_off_client_panel , container , false);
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
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentCodeOffClientPanel_btnBack);

        btnTabSearchCodeOff = (CardView) view.findViewById(R.id.cardView_fragmentCodeOffClientPanel_btnTabSearchCodeOff);
        btnTabListCodeOff = (CardView) view.findViewById(R.id.cardView_fragmentCodeOffClientPanel_btnTabListCodeOff);
        titleTabSearchCodeOff = (TextView) view.findViewById(R.id.textView_fragmentCodeOffClientPanel_titleTabSearchCodeOff);
        titleTabListCodeOff = (TextView) view.findViewById(R.id.textView_fragmentCodeOffClientPanel_titleTabListCodeOff);
        layoutSearchCodeOff = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentCodeOffClientPanel_searchCodeOff);
        layoutListCodeOff = (LinearLayout) view.findViewById(R.id.LinearLayout_fragmentCodeOffClientPanel_ListCodeOff);

        checkNet = (View) view.findViewById(R.id.layout_fragmentCodeOffClientPanel_checkNet);

        valSearchCodeOff = (EditText) view.findViewById(R.id.editText_fragmentCodeOffClientPanel_valSearchCodeOff);
        searchCodeOff = (View) view.findViewById(R.id.layout_fragmentCodeOffClientPanel_searchCodeOff);

        listCodeOff = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentCodeOffClientPanel_listCodeOff);
        layoutEmptyListCodeOff = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentCodeOffClientPanel_layoutEmptyListCodeOff);
    }

    private void preparationMVP() {
        fragmentCodeOffClientPanelPresenter = new FragmentCodeOffClientPanelPresenter(getContext() , checkNet , searchCodeOff);
        fragmentCodeOffClientPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });

        btnTabSearchCodeOff.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                selectTabCodeOffPanel("searchCodeOff");
            }
        });
        btnTabListCodeOff.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                selectTabCodeOffPanel("listCodeOff");
            }
        });
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void selectTabCodeOffPanel(String tabName) {
        int colorSelectedTab = getContext().getColor(R.color.lightBlue_300);
        int colorDisSelectedTab = getContext().getColor(R.color.white);
        int colorDisSelectedText = getContext().getColor(R.color.grey_600);

        btnTabSearchCodeOff.setCardBackgroundColor(colorDisSelectedTab);
        btnTabListCodeOff.setCardBackgroundColor(colorDisSelectedTab);
        titleTabSearchCodeOff.setTextColor(colorDisSelectedText);
        titleTabListCodeOff.setTextColor(colorDisSelectedText);
        layoutSearchCodeOff.setVisibility(View.GONE);
        layoutListCodeOff.setVisibility(View.GONE);
        if (tabName.equals("searchCodeOff")){
            btnTabSearchCodeOff.setCardBackgroundColor(colorSelectedTab);
            titleTabSearchCodeOff.setTextColor(colorDisSelectedTab);
            layoutSearchCodeOff.setVisibility(View.VISIBLE);
        }
        else if (tabName.equals("listCodeOff")){
            btnTabListCodeOff.setCardBackgroundColor(colorSelectedTab);
            titleTabListCodeOff.setTextColor(colorDisSelectedTab);
            layoutListCodeOff.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public String getInputSearchCodeOff() {
        return valSearchCodeOff.getText().toString();
    }

    @Override
    public void readyRecyclerViewListCodeOffClientPanel(boolean existCodeOff, RecyclerViewListCodeOffClientPanel recyclerViewListCodeOffClientPanel) {

        if (existCodeOff){
            layoutEmptyListCodeOff.setVisibility(View.GONE);
            listCodeOff.setVisibility(View.VISIBLE);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listCodeOff.setLayoutManager(linearLayoutManager);
            listCodeOff.setAdapter(recyclerViewListCodeOffClientPanel);
            scrollGetMoreData();
        }
        else {
            layoutEmptyListCodeOff.setVisibility(View.VISIBLE);
            listCodeOff.setVisibility(View.GONE);
        }

    }

    private void scrollGetMoreData() {
        listCodeOff.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                fragmentCodeOffClientPanelPresenter.startGetMoreCodeOffPanel(linearLayoutManager);
            }
        });
    }


    @Override
    public void onDestroy() {
        fragmentCodeOffClientPanelPresenter.onDetach();
        super.onDestroy();
    }
}
