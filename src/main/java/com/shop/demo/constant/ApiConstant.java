package com.shop.demo.constant;

public class ApiConstant {
    private  ApiConstant() {
    }
    public static class Products {
        public static final String BASE_URL = "/api/v1/products";
        public static final String DETAIL = "/detail";
        public static final String GET_BY_COLOR = "/color";
        public static final String GET_BY_NAME_AND_PRICE = "/price";
        public static final String GET_BY_NAME = "/name";
        public static final String FILTER = "/filter";
    }
}
