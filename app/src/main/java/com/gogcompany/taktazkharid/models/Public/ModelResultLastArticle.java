package com.gogcompany.taktazkharid.models.Public;

import com.google.gson.annotations.SerializedName;

public class ModelResultLastArticle {

    @SerializedName("article_parent_id")
    private int article_parent_id;

    @SerializedName("article_parent_title_en")
    private String articleParentTitleEn;

    @SerializedName("article_parent_title_fa")
    private String articleParentTitleFa;

    @SerializedName("article_child_id")
    private int article_child_id;

    @SerializedName("article_child_title_fa")
    private String articleChildTitleFa;

    @SerializedName("article_child_description")
    private String articleChildDescription;

    @SerializedName("article_child_date_published")
    private String articleChildDatePublished;

    @SerializedName("article_child_period_readding")
    private String articleChildPeriodReadding;

    @SerializedName("article_child_url")
    private String articleChildUrl;

    public int getArticle_parent_id() {
        return article_parent_id;
    }

    public void setArticle_parent_id(int article_parent_id) {
        this.article_parent_id = article_parent_id;
    }

    public String getArticleParentTitleEn() {
        return articleParentTitleEn;
    }

    public void setArticleParentTitleEn(String articleParentTitleEn) {
        this.articleParentTitleEn = articleParentTitleEn;
    }

    public String getArticleParentTitleFa() {
        return articleParentTitleFa;
    }

    public void setArticleParentTitleFa(String articleParentTitleFa) {
        this.articleParentTitleFa = articleParentTitleFa;
    }

    public int getArticle_child_id() {
        return article_child_id;
    }

    public void setArticle_child_id(int article_child_id) {
        this.article_child_id = article_child_id;
    }

    public String getArticleChildTitleFa() {
        return articleChildTitleFa;
    }

    public void setArticleChildTitleFa(String articleChildTitleFa) {
        this.articleChildTitleFa = articleChildTitleFa;
    }

    public String getArticleChildDescription() {
        return articleChildDescription;
    }

    public void setArticleChildDescription(String articleChildDescription) {
        this.articleChildDescription = articleChildDescription;
    }

    public String getArticleChildDatePublished() {
        return articleChildDatePublished;
    }

    public void setArticleChildDatePublished(String articleChildDatePublished) {
        this.articleChildDatePublished = articleChildDatePublished;
    }

    public String getArticleChildPeriodReadding() {
        return articleChildPeriodReadding;
    }

    public void setArticleChildPeriodReadding(String articleChildPeriodReadding) {
        this.articleChildPeriodReadding = articleChildPeriodReadding;
    }

    public String getArticleChildUrl() {
        return articleChildUrl;
    }

    public void setArticleChildUrl(String articleChildUrl) {
        this.articleChildUrl = articleChildUrl;
    }
}
