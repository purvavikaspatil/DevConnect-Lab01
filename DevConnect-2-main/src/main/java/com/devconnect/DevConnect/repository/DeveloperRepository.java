package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Developer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface DeveloperRepository extends JpaRepository<Developer, Long> {
    Optional<Developer> findByEmail(String email);
    boolean existsByEmailOrPhoneNumber(String email, String phoneNumber);
    boolean existsByEmailAndDeveloperIdNot(String email, Long id);
    boolean existsByPhoneNumberAndDeveloperIdNot(String phoneNumber, Long id);

    @Query("SELECT DISTINCT d FROM Developer d LEFT JOIN FETCH d.skills")
    List<Developer> findAllWithDetails();

    @Query("SELECT DISTINCT d FROM Developer d LEFT JOIN FETCH d.skills WHERE d.developerId = :id")
    Optional<Developer> findWithSkillsById(@Param("id") Long id);

    @Query("SELECT DISTINCT d FROM Developer d JOIN d.skills s WHERE LOWER(s.name) = LOWER(:skillName)")
    List<Developer> getDeveloperBySkill(@Param("skillName") String skillName);
}
