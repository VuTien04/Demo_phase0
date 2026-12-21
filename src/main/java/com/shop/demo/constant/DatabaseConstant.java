package com.shop.demo.constant;

public class DatabaseConstant {
    private DatabaseConstant(){};

    public static class Product{
        public static final String TABLE = "products";
        public static final String NAME = "name";
        public static final String PRICE = "price";
        public static final String DESCRIPTION = "description";
        public static final String COLOR = "color";
    }

    public static class Variants{
        public static final String TABLE = "variants";
        public static final String VARIANT_NO = "variant_no";
        public static final String NAME = "name";
        public static final String SKU = "sku";
        public static final String PRICE = "price";
        public static final String DESCRIPTION = "description";
        public static final String COLOR = "color";
        public static final String IS_DELETED = "is_deleted";
        public static final String STOCK = "stock";
        public static final String IMAGE = "image";
        public static final String VIDEO = "video";
        public static final String STATUS = "status";
    }
}
