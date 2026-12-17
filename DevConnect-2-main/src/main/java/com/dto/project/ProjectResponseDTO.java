package com.dto.project;
import com.devconnect.DevConnect.model.Project;
import java.time.LocalDateTime;
import java.util.List;
public class ProjectResponseDTO {
    private Long id,ownerId; private String projectTitle,description,githubUrl,ownerName; private List<String> techStack; private LocalDateTime createdAt;
    public static ProjectResponseDTO from(Project p){ProjectResponseDTO d=new ProjectResponseDTO();d.id=p.getProjectId();d.projectTitle=p.getProjectTitle();d.description=p.getDescription();d.githubUrl=p.getGithubUrl();d.createdAt=p.getCreatedAt();if(p.getOwner()!=null){d.ownerId=p.getOwner().getDeveloperId();d.ownerName=p.getOwner().getName();}d.techStack=p.getTechStack()==null?List.of():p.getTechStack().stream().map(s->s.getName()).sorted().toList();return d;}
    public Long getId(){return id;} public Long getOwnerId(){return ownerId;} public String getProjectTitle(){return projectTitle;} public String getDescription(){return description;} public String getGithubUrl(){return githubUrl;} public String getOwnerName(){return ownerName;} public List<String> getTechStack(){return techStack;} public LocalDateTime getCreatedAt(){return createdAt;}
}
