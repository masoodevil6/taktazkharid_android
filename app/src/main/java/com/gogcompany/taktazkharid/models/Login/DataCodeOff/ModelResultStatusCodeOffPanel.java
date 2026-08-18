package com.gogcompany.taktazkharid.models.Login.DataCodeOff;

import java.util.List;

public class ModelResultStatusCodeOffPanel {

    private int statusSearch;
    private List<ModelResultListCodeOffPanel> listCodeOff;

    public int getStatusSearch() {
        return statusSearch;
    }

    public void setStatusSearch(int statusSearch) {
        this.statusSearch = statusSearch;
    }

    public List<ModelResultListCodeOffPanel> getListCodeOff() {
        return listCodeOff;
    }

    public void setListCodeOff(List<ModelResultListCodeOffPanel> listCodeOff) {
        this.listCodeOff = listCodeOff;
    }
}
