package com.devconnect.DevConnect.service.Impl;
import com.devconnect.DevConnect.model.*;
import com.devconnect.DevConnect.repository.*;
import com.devconnect.DevConnect.service.ProjectService;
import com.dto.project.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projects; private final DeveloperRepository developers; private final SkillRepository skills;
    public ProjectServiceImpl(ProjectRepository projects,DeveloperRepository developers,SkillRepository skills){this.projects=projects;this.developers=developers;this.skills=skills;}
    @Override @Transactional(readOnly=true) public List<ProjectResponseDTO> getAllProjects(){return projects.findAllWithDetails().stream().map(ProjectResponseDTO::from).toList();}
    @Override @Transactional(readOnly=true) public ProjectResponseDTO getProjectById(Long id){return ProjectResponseDTO.from(projects.findWithDetailsById(id).orElseThrow(()->notFound("Project",id)));}
    @Override @Transactional(readOnly=true) public List<ProjectResponseDTO> getProjectsBySkill(String skill){return projects.findByTechSkill(skill).stream().map(ProjectResponseDTO::from).toList();}
    @Override @Transactional(readOnly=true) public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id){if(!developers.existsById(id))throw notFound("Developer",id);return projects.findByOwnerId(id).stream().map(ProjectResponseDTO::from).toList();}
    @Override public ProjectResponseDTO createProject(CreateProjectRequestDTO r){Project p=new Project();apply(p,r.getProjectTitle(),r.getDescription(),r.getGithubUrl(),r.getOwnerId(),r.getSkillIds());return ProjectResponseDTO.from(projects.save(p));}
    @Override public ProjectResponseDTO replaceProject(Long id,UpdateProjectRequestDTO r){Project p=projects.findWithDetailsById(id).orElseThrow(()->notFound("Project",id));apply(p,r.getProjectTitle(),r.getDescription(),r.getGithubUrl(),r.getOwnerId(),r.getSkillIds());return ProjectResponseDTO.from(projects.save(p));}
    @Override public ProjectResponseDTO patchProject(Long id,PatchProjectRequestDTO r){Project p=projects.findWithDetailsById(id).orElseThrow(()->notFound("Project",id));if(r.hasProjectTitle())p.setProjectTitle(required(r.getProjectTitle(),"projectTitle"));if(r.hasDescription())p.setDescription(required(r.getDescription(),"description"));if(r.hasGithubUrl())p.setGithubUrl(r.getGithubUrl());if(r.hasOwnerId()){if(r.getOwnerId()==null)throw bad("ownerId cannot be null");p.setOwner(findOwner(r.getOwnerId()));}if(r.hasSkillIds())p.setTechStack(resolveSkills(r.getSkillIds()));return ProjectResponseDTO.from(projects.save(p));}
    private void apply(Project p,String title,String description,String github,Long ownerId,List<Long> skillIds){p.setProjectTitle(title);p.setDescription(description);p.setGithubUrl(github);if(ownerId==null)throw bad("ownerId is required");p.setOwner(findOwner(ownerId));p.setTechStack(resolveSkills(skillIds));}
    private Developer findOwner(Long id){return developers.findById(id).orElseThrow(()->notFound("Developer",id));}
    private List<Skill> resolveSkills(List<Long> ids){if(ids==null||ids.isEmpty())return new ArrayList<>();List<Skill> result=skills.findAllById(ids);if(result.size()!=new HashSet<>(ids).size())throw bad("One or more skillIds do not exist");return result;}
    private String required(String value,String field){if(value==null||value.isBlank())throw bad(field+" cannot be null or blank");return value;}
    private ResponseStatusException bad(String m){return new ResponseStatusException(HttpStatus.BAD_REQUEST,m);}
    private ResponseStatusException notFound(String type,Object id){return new ResponseStatusException(HttpStatus.NOT_FOUND,type+" not found: "+id);}
}
