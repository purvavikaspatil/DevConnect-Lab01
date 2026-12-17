package com.dto.developer;
import com.devconnect.DevConnect.model.Developer;
import java.time.LocalDateTime;
import java.util.List;
public class DeveloperResponseDTO {
    private Long id; private String name,email,bio,githubUrl,linkedinUrl; private Double yearsOfExperience; private List<String> skills; private int activeProjectCount; private LocalDateTime createdAt,updatedAt;
    public static DeveloperResponseDTO from(Developer d){DeveloperResponseDTO r=new DeveloperResponseDTO();r.id=d.getDeveloperId();r.name=d.getName();r.email=d.getEmail();r.bio=d.getBio();r.githubUrl=d.getGitHubURL();r.linkedinUrl=d.getLinkedInURL();r.yearsOfExperience=d.getYearsOfExperience();r.skills=d.getSkills()==null?List.of():d.getSkills().stream().map(s->s.getName()).sorted().toList();r.activeProjectCount=d.getProjectsOwned()==null?0:d.getProjectsOwned().size();r.createdAt=d.getCreatedAt();r.updatedAt=d.getUpdatedAt();return r;}
    public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;} public String getBio(){return bio;} public String getGithubUrl(){return githubUrl;} public String getLinkedinUrl(){return linkedinUrl;} public Double getYearsOfExperience(){return yearsOfExperience;} public List<String> getSkills(){return skills;} public int getActiveProjectCount(){return activeProjectCount;} public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
