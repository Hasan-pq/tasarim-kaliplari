package Flyweight;

public class FoodCategory {

    private String categoryName;
    private String icon;
    private String storageInfo;

    public FoodCategory(String categoryName, String icon, String storageInfo) {
        this.categoryName = categoryName;
        this.icon = icon;
        this.storageInfo = storageInfo;
    }
}
