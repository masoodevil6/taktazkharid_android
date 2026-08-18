package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CodeOffPanelFive;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListCodeOffClientPanel;
import com.gogcompany.taktazkharid.models.Login.DataCodeOff.ModelResultListCodeOffPanel;
import com.gogcompany.taktazkharid.models.Login.DataCodeOff.ModelResultStatusCodeOffPanel;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.util.List;

public class FragmentCodeOffClientPanelPresenter implements FragmentCodeOffClientPanelContract.FragmentCodeOffClientPanelPresenter {

    FragmentCodeOffClientPanelContract.FragmentCodeOffClientPanelView view;
    FragmentCodeOffClientPanelModel fragmentCodeOffClientPanelModel;

    LoadingDataLayout loadingDataLayout;

    ButtonSubmitData buttonSearchCodeOff;

    RecyclerViewListCodeOffClientPanel recyclerViewListCodeOffClientPanel;
    List<ModelResultListCodeOffPanel> listCodeOff;
    int pageSearch = 1;
    boolean loadingMoreData= false;
    boolean completeLoadingMoreData = false;
    Handler handler;

    Context context;
    View layoutCheckExistNet;
    public FragmentCodeOffClientPanelPresenter(Context context , View layoutCheckExistNet , View searchCodeOff){
        this.context = context;
        this.layoutCheckExistNet = layoutCheckExistNet;
        handler = new Handler();

        buttonSearchCodeOff = new ButtonSubmitData(
                searchCodeOff,
                context.getString(R.string.fragmentCodeOffClientPanel_textView_btnSearchCodeOff),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        doSearchCodeOff();
                    }
                });
    }



    @Override
    public void onAttach(FragmentCodeOffClientPanelContract.FragmentCodeOffClientPanelView view) {
        this.view = view;
        fragmentCodeOffClientPanelModel = new FragmentCodeOffClientPanelModel(context);

        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetListCodeOffClient(true , false);
            }
        });
    }

    private void setOnGetListCodeOffClient(boolean isForStart , boolean existLoading) {
        fragmentCodeOffClientPanelModel.setOnGetListCodeOffClient(pageSearch,
                new FragmentCodeOffClientPanelModel.OnGetListCodeOffClient() {
                    @Override
                    public void onGetData(List<ModelResultListCodeOffPanel> data) {

                        if (isForStart){
                            prepareGetDataRecyclerViewListCodeOffClientPanel(data);
                        }
                        else {
                            if (existLoading){
                                onGetMoreCodeOff(data);
                            }
                            else {
                                completeGetData(data);
                            }
                        }

                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                });
    }

    private void prepareGetDataRecyclerViewListCodeOffClientPanel(List<ModelResultListCodeOffPanel> data){
        listCodeOff = data;
        readyRecyclerViewListCodeOffClientPanel(data);
    }

    private void readyRecyclerViewListCodeOffClientPanel(List<ModelResultListCodeOffPanel> data) {

        recyclerViewListCodeOffClientPanel = new RecyclerViewListCodeOffClientPanel(context , listCodeOff);

        boolean existCodeOff = true;
        if (data.size() == 0){
            existCodeOff = false;
        }

        view.readyRecyclerViewListCodeOffClientPanel(existCodeOff , recyclerViewListCodeOffClientPanel);
    }

    @Override
    public void startGetMoreCodeOffPanel(LinearLayoutManager linearLayoutManager) {
        if (!loadingMoreData) {
            if (linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == listCodeOff.size() - 1) {
                //bottom of list!
                if (!completeLoadingMoreData){
                    getMoreCodeOff();
                    loadingMoreData = true;
                }
            }
        }
    }

    private void getMoreCodeOff() {
        listCodeOff.add(null);
        recyclerViewListCodeOffClientPanel.notifyItemInserted(listCodeOff.size() - 1);

        ////
        pageSearch ++;
        setOnGetListCodeOffClient(false , true);
    }

    private void onGetMoreCodeOff(List<ModelResultListCodeOffPanel> data) {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                listCodeOff.remove(listCodeOff.size() - 1);
                int scrollPosition = listCodeOff.size();
                recyclerViewListCodeOffClientPanel.notifyItemRemoved(scrollPosition);

                completeGetData(data);

            }
        }, 2000);
    }

    private void completeGetData(List<ModelResultListCodeOffPanel> data) {
        if (data.size() == 0){
            completeLoadingMoreData = true;
        }
        else {
            listCodeOff.addAll(listCodeOff.size() , data);
            recyclerViewListCodeOffClientPanel.notifyDataSetChanged();
        }
        loadingMoreData = false;
    }




    private void doSearchCodeOff() {
        String codeOff = view.getInputSearchCodeOff();

        fragmentCodeOffClientPanelModel.setOnSearchCodeOff(codeOff,
                new FragmentCodeOffClientPanelModel.OnSearchCodeOff() {
                    @Override
                    public void onGetData(ModelResultStatusCodeOffPanel data) {
                        if (data.getStatusSearch() == 1){
                            pageSearch = 1;
                            completeLoadingMoreData = false;
                            Toast.makeText(context , context.getString(R.string.succSearchCodeOffPanel) , Toast.LENGTH_SHORT).show();
                            prepareGetDataRecyclerViewListCodeOffClientPanel(data.getListCodeOff());
                        }
                        else {
                            Toast.makeText(context , context.getString(R.string.searchNotExistCodeOffPanel) , Toast.LENGTH_SHORT).show();
                        }

                    }

                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errorSearchCodeOffPanel) , Toast.LENGTH_SHORT).show();
                    }
                });
    }



    @Override
    public void onDetach() {
        view = null;
    }
}
