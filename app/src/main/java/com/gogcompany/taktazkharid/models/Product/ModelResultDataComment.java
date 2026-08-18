package com.gogcompany.taktazkharid.models.Product;

import java.util.List;

public class ModelResultDataComment {

    private List<ModelResultListParamsComment> params;
    private List<ModelResultListComments> comments;

    public List<ModelResultListParamsComment> getParams() {
        return params;
    }

    public void setParams(List<ModelResultListParamsComment> params) {
        this.params = params;
    }

    public List<ModelResultListComments> getComments() {
        return comments;
    }

    public void setComments(List<ModelResultListComments> comments) {
        this.comments = comments;
    }
}
