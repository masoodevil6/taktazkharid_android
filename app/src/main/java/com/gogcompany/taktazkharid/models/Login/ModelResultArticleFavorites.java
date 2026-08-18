package com.gogcompany.taktazkharid.models.Login;

import com.google.gson.annotations.SerializedName;

public class ModelResultArticleFavorites {

    @SerializedName("user_Favorites_article_id")
    private int userFavoritesArticleId;

    @SerializedName("article_child_id")
    private int articleChildId;
    @SerializedName("article_child_title_fa")
    private String articleChildTitleFa;
    @SerializedName("article_child_title_en")
    private String articleChildTitleEn;
    @SerializedName("article_child_description")
    private String articleChildDescription;
    @SerializedName("article_child_date_published")
    private String articleChildDatePublish;
    @SerializedName("article_child_part")
    private String articleChildPart;

    @SerializedName("article_parent_id")
    private int articleParentId;
    @SerializedName("article_parent_title_fa")
    private String articleParentTitleFa;
    @SerializedName("article_parent_title_en")
    private String articleParentTitleEn;

    @SerializedName("category_article_id")
    private int categoryArticleId;
    @SerializedName("category_article_title_fa")
    private String categoryArticleTitleFa;
    @SerializedName("category_article_title_en")
    private String categoryArticleTitleEn;


    public int getUserFavoritesArticleId() {
        return userFavoritesArticleId;
    }

    public void setUserFavoritesArticleId(int userFavoritesArticleId) {
        this.userFavoritesArticleId = userFavoritesArticleId;
    }


    public int getArticleChildId() {
        return articleChildId;
    }

    public void setArticleChildId(int articleChildId) {
        this.articleChildId = articleChildId;
    }

    public String getArticleChildTitleFa() {
        return articleChildTitleFa;
    }

    public void setArticleChildTitleFa(String articleChildTitleFa) {
        this.articleChildTitleFa = articleChildTitleFa;
    }

    public String getArticleChildTitleEn() {
        return articleChildTitleEn;
    }

    public void setArticleChildTitleEn(String articleChildTitleEn) {
        this.articleChildTitleEn = articleChildTitleEn;
    }

    public String getArticleChildDescription() {
        return articleChildDescription;
    }

    public void setArticleChildDescription(String articleChildDescription) {
        this.articleChildDescription = articleChildDescription;
    }

    public String getArticleChildDatePublish() {
        return articleChildDatePublish;
    }

    public void setArticleChildDatePublish(String articleChildDatePublish) {
        this.articleChildDatePublish = articleChildDatePublish;
    }

    public String getArticleChildPart() {
        return articleChildPart;
    }

    public void setArticleChildPart(String articleChildPart) {
        this.articleChildPart = articleChildPart;
    }

    public int getArticleParentId() {
        return articleParentId;
    }

    public void setArticleParentId(int articleParentId) {
        this.articleParentId = articleParentId;
    }

    public String getArticleParentTitleFa() {
        return articleParentTitleFa;
    }

    public void setArticleParentTitleFa(String articleParentTitleFa) {
        this.articleParentTitleFa = articleParentTitleFa;
    }

    public String getArticleParentTitleEn() {
        return articleParentTitleEn;
    }

    public void setArticleParentTitleEn(String articleParentTitleEn) {
        this.articleParentTitleEn = articleParentTitleEn;
    }

    public int getCategoryArticleId() {
        return categoryArticleId;
    }

    public void setCategoryArticleId(int categoryArticleId) {
        this.categoryArticleId = categoryArticleId;
    }

    public String getCategoryArticleTitleFa() {
        return categoryArticleTitleFa;
    }

    public void setCategoryArticleTitleFa(String categoryArticleTitleFa) {
        this.categoryArticleTitleFa = categoryArticleTitleFa;
    }

    public String getCategoryArticleTitleEn() {
        return categoryArticleTitleEn;
    }

    public void setCategoryArticleTitleEn(String categoryArticleTitleEn) {
        this.categoryArticleTitleEn = categoryArticleTitleEn;
    }
}
