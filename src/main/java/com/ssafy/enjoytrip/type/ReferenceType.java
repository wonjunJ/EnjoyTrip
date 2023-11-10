package com.ssafy.enjoytrip.type;

public enum ReferenceType {
    BOARD("board"),
    HOTPLACE("hot_place");

    private String reference_name;

    ReferenceType(String reference_name) {
        this.reference_name = reference_name;
    }

    public static String getName(ReferenceType referenceType){
        return referenceType.reference_name;
    }
}
