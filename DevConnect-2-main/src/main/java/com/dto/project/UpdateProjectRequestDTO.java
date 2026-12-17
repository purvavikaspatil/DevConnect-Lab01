package com.dto.project;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
public class UpdateProjectRequestDTO {
    @NotBlank private String projectTitle;
    @NotBlank private String description;
    @NotNull private Long ownerId;
    private String githubUrl;
    private List<Long> skillIds;
    public String getProjectTitle(){return projectTitle;} public void setProjectTitle(String v){projectTitle=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public Long getOwnerId(){return ownerId;} public void setOwnerId(Long v){ownerId=v;}
    public String getGithubUrl(){return githubUrl;} public void setGithubUrl(String v){githubUrl=v;}
    public List<Long> getSkillIds(){return skillIds;} public void setSkillIds(List<Long> v){skillIds=v;}
}
