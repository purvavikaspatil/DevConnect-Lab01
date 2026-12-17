package com.dto.developer;
import java.util.List;
/** PATCH: omitted properties remain unchanged; explicit null clears optional URL fields and is rejected for required fields. */
public class PatchDeveloperRequestDTO {
    private String name,email,phoneNumber,bio,githubUrl,linkedInUrl; private Double yearsOfExperience; private List<Long> skillIds;
    private boolean nameSet,emailSet,phoneSet,bioSet,githubSet,linkedInSet,experienceSet,skillsSet;
    public String getName(){return name;} public void setName(String v){name=v;nameSet=true;} public boolean hasName(){return nameSet;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;emailSet=true;} public boolean hasEmail(){return emailSet;}
    public String getPhoneNumber(){return phoneNumber;} public void setPhoneNumber(String v){phoneNumber=v;phoneSet=true;} public boolean hasPhoneNumber(){return phoneSet;}
    public String getBio(){return bio;} public void setBio(String v){bio=v;bioSet=true;} public boolean hasBio(){return bioSet;}
    public String getGithubUrl(){return githubUrl;} public void setGithubUrl(String v){githubUrl=v;githubSet=true;} public boolean hasGithubUrl(){return githubSet;}
    public String getLinkedInUrl(){return linkedInUrl;} public void setLinkedInUrl(String v){linkedInUrl=v;linkedInSet=true;} public boolean hasLinkedInUrl(){return linkedInSet;}
    public Double getYearsOfExperience(){return yearsOfExperience;} public void setYearsOfExperience(Double v){yearsOfExperience=v;experienceSet=true;} public boolean hasYearsOfExperience(){return experienceSet;}
    public List<Long> getSkillIds(){return skillIds;} public void setSkillIds(List<Long> v){skillIds=v;skillsSet=true;} public boolean hasSkillIds(){return skillsSet;}
}
