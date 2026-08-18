package com.gogcompany.taktazkharid.core;

public interface BasePresenter<V extends BaseView> {
    void onAttach(V view);
    void onDetach();
}
