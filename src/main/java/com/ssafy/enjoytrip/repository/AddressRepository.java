package com.ssafy.enjoytrip.repository;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AddressRepository {

    List<String> findCodeFromAddress(String address);
}
