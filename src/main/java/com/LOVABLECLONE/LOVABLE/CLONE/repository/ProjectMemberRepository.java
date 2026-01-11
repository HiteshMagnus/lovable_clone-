package com.LOVABLECLONE.LOVABLE.CLONE.repository;

import com.LOVABLECLONE.LOVABLE.CLONE.entity.ProjectMember;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.ProjectMemberId;
import com.LOVABLECLONE.LOVABLE.CLONE.enums.ProjectRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, ProjectMemberId> {


    List<ProjectMember> findByIdProjectId(Long ProjectId);


@Query("Select pm.projectrole from ProjectMember pm "  + "WHERE pm.id.projectId = :projectId and pm.id.userId = :userId")
    Optional<ProjectRole> findRoleByProjectIdAndUserId(@Param("projectId") Long projectId,@Param("userId") Long userId);
}
