package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.TripMember;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TripPlanRepository {
    int registerTourPlan(TripPlan request);
    int connectTourMember(TripMember tripInfo);

    List<TripPlan> getUsersPlan(User user);
}
