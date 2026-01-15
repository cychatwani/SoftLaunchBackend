package com.chirag.projects.softlaunch_backend.service;

import com.chirag.projects.softlaunch_backend.dto.member.InviteMemberRequest;
import com.chirag.projects.softlaunch_backend.dto.member.MemberResponse;
import com.chirag.projects.softlaunch_backend.entity.ProjectMember;

import java.util.List;

public interface ProjectMemberService {
    List<ProjectMember> getProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, InviteMemberRequest request, Long userId);

    MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
