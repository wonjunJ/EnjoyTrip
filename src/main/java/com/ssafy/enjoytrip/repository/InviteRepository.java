package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.response.InvitationInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface InviteRepository {
    List<InvitationInfo> getInvitationToMe(User user);

    List<InvitationInfo> getInvitationFromMe(User user);
    int makeInvitation(InvitationInfo info);

    int checkInvitation(Map<String, Object> inviteMap);

    int deleteInvitation(Map<String, Object> inviteMap);

}
