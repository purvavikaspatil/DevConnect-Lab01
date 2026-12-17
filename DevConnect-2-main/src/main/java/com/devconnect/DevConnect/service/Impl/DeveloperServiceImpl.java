package com.devconnect.DevConnect.service.Impl;

import com.dto.developer.*;
import com.devconnect.DevConnect.model.*;
import com.devconnect.DevConnect.repository.*;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developers; private final SkillRepository skills;
    public DeveloperServiceImpl(DeveloperRepository developers, SkillRepository skills){this.developers=developers;this.skills=skills;}
    @Override @Transactional(readOnly=true) public List<DeveloperResponseDTO> getAllDevelopers(){return developers.findAllWithDetails().stream().map(DeveloperResponseDTO::from).toList();}
    @Override @Transactional(readOnly=true) public DeveloperResponseDTO getDeveloperById(Long id){return DeveloperResponseDTO.from(developers.findWithSkillsById(id).orElseThrow(()->notFound("Developer",id)));}
    @Override @Transactional(readOnly=true) public List<DeveloperResponseDTO> getDevelopersBySkill(String skill){return developers.getDeveloperBySkill(skill).stream().map(DeveloperResponseDTO::from).toList();}
    @Override public DeveloperResponseDTO createDeveloper(CreateDeveloperRequestDTO r){
        if(developers.existsByEmailOrPhoneNumber(r.getEmail(),r.getPhoneNumber())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email or phone number already exists");
        Developer d=new Developer();d.setName(r.getName());d.setEmail(r.getEmail());d.setPhoneNumber(r.getPhoneNumber());d.setBio(r.getBio());d.setGitHubURL(r.getGithubUrl());d.setLinkedInURL(r.getLinkedInUrl());d.setYearsOfExperience(r.getYearsOfExperience());d.setSkills(resolveSkills(r.getSkillIds()));return DeveloperResponseDTO.from(developers.save(d));
    }
    @Override public DeveloperResponseDTO replaceDeveloper(Long id,UpdateDeveloperRequestDTO r){
        Developer d=developers.findWithSkillsById(id).orElseThrow(()->notFound("Developer",id));
        checkUnique(r.getEmail(),r.getPhoneNumber(),id);d.setName(r.getName());d.setEmail(r.getEmail());d.setPhoneNumber(r.getPhoneNumber());d.setBio(r.getBio());d.setGitHubURL(r.getGithubUrl());d.setLinkedInURL(r.getLinkedInUrl());d.setYearsOfExperience(r.getYearsOfExperience());d.setSkills(resolveSkills(r.getSkillIds()));return DeveloperResponseDTO.from(developers.save(d));
    }
    @Override public DeveloperResponseDTO patchDeveloper(Long id,PatchDeveloperRequestDTO r){
        Developer d=developers.findWithSkillsById(id).orElseThrow(()->notFound("Developer",id));
        String email=r.hasEmail()?required(r.getEmail(),"email"):d.getEmail();String phone=r.hasPhoneNumber()?required(r.getPhoneNumber(),"phoneNumber"):d.getPhoneNumber();checkUnique(email,phone,id);
        if(r.hasName())d.setName(required(r.getName(),"name"));if(r.hasEmail())d.setEmail(email);if(r.hasPhoneNumber())d.setPhoneNumber(phone);if(r.hasBio())d.setBio(required(r.getBio(),"bio"));if(r.hasGithubUrl())d.setGitHubURL(r.getGithubUrl());if(r.hasLinkedInUrl())d.setLinkedInURL(r.getLinkedInUrl());if(r.hasYearsOfExperience()){if(r.getYearsOfExperience()==null||r.getYearsOfExperience()<0||r.getYearsOfExperience()>60)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"yearsOfExperience must be between 0 and 60");d.setYearsOfExperience(r.getYearsOfExperience());}if(r.hasSkillIds())d.setSkills(resolveSkills(r.getSkillIds()));return DeveloperResponseDTO.from(developers.save(d));
    }
    private void checkUnique(String email,String phone,Long id){if(developers.existsByEmailAndDeveloperIdNot(email,id)||developers.existsByPhoneNumberAndDeveloperIdNot(phone,id))throw new ResponseStatusException(HttpStatus.CONFLICT,"Email or phone number already belongs to another developer");}
    private List<Skill> resolveSkills(List<Long> ids){if(ids==null||ids.isEmpty())return new ArrayList<>();List<Skill> found=skills.findAllById(ids);if(found.size()!=new HashSet<>(ids).size())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"One or more skillIds do not exist");return found;}
    private String required(String v,String field){if(v==null||v.isBlank())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,field+" cannot be null or blank");return v;}
    private ResponseStatusException notFound(String type,Object id){return new ResponseStatusException(HttpStatus.NOT_FOUND,type+" not found: "+id);}
}
