package com.ssafy.enjoytrip.dto;

import com.ssafy.enjoytrip.type.ReferenceType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FileManager {

    private Integer fileManagerId;
    private Integer referenceId;
    private String referenceType;
    private Integer fileInfoId;

    public FileManager(int referenceId, int fileInfoId, ReferenceType referenceType){
        this.referenceId = referenceId;
        this.fileInfoId = fileInfoId;
        this.referenceType = ReferenceType.getName(referenceType);
    }
}
