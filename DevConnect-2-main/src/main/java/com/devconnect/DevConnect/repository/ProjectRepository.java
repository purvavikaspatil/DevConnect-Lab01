package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    @Query("SELECT DISTINCT p FROM Project p LEFT JOIN FETCH p.techStack LEFT JOIN FETCH p.owner")
    List<Project> findAllWithDetails();

    @Query("SELECT DISTINCT p FROM Project p LEFT JOIN FETCH p.techStack LEFT JOIN FETCH p.owner WHERE p.projectId = :id")
    java.util.Optional<Project> findWithDetailsById(@Param("id") Long id);

    @Query("SELECT DISTINCT p FROM Project p JOIN p.techStack s LEFT JOIN FETCH p.owner WHERE LOWER(s.name) = LOWER(:skill)")
    List<Project> findByTechSkill(@Param("skill") String skill);

    @Query("SELECT DISTINCT p FROM Project p LEFT JOIN FETCH p.techStack WHERE p.owner.developerId = :developerId")
    List<Project> findByOwnerId(@Param("developerId") Long developerId);
}
