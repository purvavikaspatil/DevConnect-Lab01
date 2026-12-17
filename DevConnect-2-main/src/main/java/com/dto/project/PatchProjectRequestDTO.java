package com.dto.project;
import java.util.List;
/** Omitted properties are unchanged. Explicit null clears githubUrl; required fields reject null. */
public class PatchProjectRequestDTO {
    private String projectTitle,description,githubUrl; private Long ownerId; private List<Long> skillIds;
    private boolean titleSet,descriptionSet,githubSet,ownerSet,skillsSet;
    public String getProjectTitle(){return projectTitle;} public void setProjectTitle(String v){projectTitle=v;titleSet=true;} public boolean hasProjectTitle(){return titleSet;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;descriptionSet=true;} public boolean hasDescription(){return descriptionSet;}
    public String getGithubUrl(){return githubUrl;} public void setGithubUrl(String v){githubUrl=v;githubSet=true;} public boolean hasGithubUrl(){return githubSet;}
    public Long getOwnerId(){return ownerId;} public void setOwnerId(Long v){ownerId=v;ownerSet=true;} public boolean hasOwnerId(){return ownerSet;}
    public List<Long> getSkillIds(){return skillIds;} public void setSkillIds(List<Long> v){skillIds=v;skillsSet=true;} public boolean hasSkillIds(){return skillsSet;}
}
