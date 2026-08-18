package com.gogcompany.taktazkharid.models.Public;

import com.gogcompany.taktazkharid.models.Category.ModelResultCategoryInfo;
import com.gogcompany.taktazkharid.models.Product.ModelListSliderProducts;
import com.gogcompany.taktazkharid.models.Product.ModelListSpicalProducts;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ModelResultHomeActivity {

    List<ModelListSliderProducts> sliderShowProducts;
    List<ModelListSpicalProducts> spicalProducts;
    ModelSelectionNavigation selectionNavigation;
    @SerializedName("socialNetworkSite")
    List<ModelSocial> socials;
    List<ModelResultLastArticle> lastArticles;

    public List<ModelListSliderProducts> getSliderShowProducts() {
        return sliderShowProducts;
    }

    public void setSliderShowProducts(List<ModelListSliderProducts> sliderShowProducts) {
        this.sliderShowProducts = sliderShowProducts;
    }

    public List<ModelListSpicalProducts> getSpicalProducts() {
        return spicalProducts;
    }

    public void setSpicalProducts(List<ModelListSpicalProducts> spicalProducts) {
        this.spicalProducts = spicalProducts;
    }

    public ModelSelectionNavigation getSelectionNavigation() {
        return selectionNavigation;
    }

    public void setSelectionNavigation(ModelSelectionNavigation selectionNavigation) {
        this.selectionNavigation = selectionNavigation;
    }

    public List<ModelSocial> getSocials() {
        return socials;
    }

    public void setSocials(List<ModelSocial> socials) {
        this.socials = socials;
    }

    public List<ModelResultLastArticle> getLastArticles() {
        return lastArticles;
    }

    public void setLastArticles(List<ModelResultLastArticle> lastArticles) {
        this.lastArticles = lastArticles;
    }

    public class ModelSelectionNavigation {
        private List<ModelResultCategoryInfo> step_2;
        private List<ModelResultCategoryInfo> step_3;
        private List<ModelResultCategoryInfo> step_4;

        public List<ModelResultCategoryInfo> getStep_2() {
            return step_2;
        }

        public void setStep_2(List<ModelResultCategoryInfo> step_2) {
            this.step_2 = step_2;
        }

        public List<ModelResultCategoryInfo> getStep_3() {
            return step_3;
        }

        public void setStep_3(List<ModelResultCategoryInfo> step_3) {
            this.step_3 = step_3;
        }

        public List<ModelResultCategoryInfo> getStep_4() {
            return step_4;
        }

        public void setStep_4(List<ModelResultCategoryInfo> step_4) {
            this.step_4 = step_4;
        }
    }
}
