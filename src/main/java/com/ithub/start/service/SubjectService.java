package com.ithub.start.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ithub.start.dao.SubjectRepository;
import com.ithub.start.dto.SubjectCardDTO;
import com.ithub.start.entity.Subject;

@Service
public class SubjectService {

    @Autowired 
    private SubjectRepository sr;

    public void save(Subject subject) {
        sr.save(subject);
    }

    public List<SubjectCardDTO> getAllSubjectCards() {

        List<Subject> subjects = sr.findAll();
        System.out.println(subjects);
        List<SubjectCardDTO> dtoList = new ArrayList<>();

        for (Subject s : subjects) {
            dtoList.add(new SubjectCardDTO(
                    s.getId(),
                    s.getName(),
                    s.getShortDescription()
            ));
        }

        return dtoList;
    }
    public Subject getSubjectById(Long id) {

        return sr.findById(id).orElse(null);
    }
    
    public void deleteSubject(Long id) {
        sr.deleteById(id);
    }

	
}