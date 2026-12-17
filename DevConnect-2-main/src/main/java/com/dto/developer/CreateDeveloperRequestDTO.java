package com.dto.developer;

import jakarta.validation.constraints.*;
import java.util.List;

public class CreateDeveloperRequestDTO {
    @NotBlank @Size(min = 2, max = 100) private String name;
    @NotBlank @Email @Size(max = 255) private String email;
    @NotBlank @Pattern(regexp = "^\\+[1-9]\\d{6,14}$") private String phoneNumber;
    @NotBlank @Size(max = 2000) private String bio;
    private String githubUrl;
    private String linkedInUrl;
    @NotNull @Min(0) @Max(60) private Double yearsOfExperience;
    private List<Long> skillIds;
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPhoneNumber(){return phoneNumber;} public void setPhoneNumber(String v){phoneNumber=v;}
    public String getBio(){return bio;} public void setBio(String v){bio=v;}
    public String getGithubUrl(){return githubUrl;} public void setGithubUrl(String v){githubUrl=v;}
    public String getLinkedInUrl(){return linkedInUrl;} public void setLinkedInUrl(String v){linkedInUrl=v;}
    public Double getYearsOfExperience(){return yearsOfExperience;} public void setYearsOfExperience(Double v){yearsOfExperience=v;}
    public List<Long> getSkillIds(){return skillIds;} public void setSkillIds(List<Long> v){skillIds=v;}
}
