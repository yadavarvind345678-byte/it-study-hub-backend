package com.ithub.start.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.ithub.start.dto.LoginRequest;
import com.ithub.start.dto.SubjectCardDTO;

import com.ithub.start.entity.Note;
import com.ithub.start.entity.Pyq;
import com.ithub.start.entity.Subject;
import com.ithub.start.entity.User;
import com.ithub.start.entity.Video;

import com.ithub.start.security.JwtUtil;

import com.ithub.start.service.Service1;
import com.ithub.start.service.SubjectService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api")
public class Controller {

    @Autowired
    private Service1 sr;

    @Autowired
    private SubjectService ss;

    @Autowired
    private JwtUtil jwtUtil;

    // ================= SUBJECT =================

    @PostMapping("/subjects")
    public String saveSubject(

            @RequestParam("name") String name,

            @RequestParam("shortDescription") String shortDescription,

            @RequestParam("fullDescription") String fullDescription,

            @RequestParam("videos") String videosJson,

            @RequestParam("notes") String notesJson,

            @RequestParam("pyqs") String pyqsJson,

            @RequestParam(value = "noteFiles", required = false)
            List<MultipartFile> noteFiles,

            @RequestParam(value = "pyqFiles", required = false)
            List<MultipartFile> pyqFiles

    ) throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        List<Video> videos = mapper.readValue(
                videosJson,
                new TypeReference<List<Video>>() {}
        );

        List<Note> notes = mapper.readValue(
                notesJson,
                new TypeReference<List<Note>>() {}
        );

        List<Pyq> pyqs = mapper.readValue(
                pyqsJson,
                new TypeReference<List<Pyq>>() {}
        );

        // SET NOTE PDF
        if (noteFiles != null) {

            for (int i = 0; i < noteFiles.size(); i++) {

                notes.get(i).setPdf(
                        noteFiles.get(i).getBytes()
                );
            }
        }

        // SET PYQ PDF
        if (pyqFiles != null) {

            for (int i = 0; i < pyqFiles.size(); i++) {

                pyqs.get(i).setPdf(
                        pyqFiles.get(i).getBytes()
                );
            }
        }

        Subject subject = new Subject();

        subject.setName(name);
        subject.setShortDescription(shortDescription);
        subject.setFullDescription(fullDescription);

        subject.setVideos(videos);
        subject.setNotes(notes);
        subject.setPyqs(pyqs);

        ss.save(subject);

        return "Subject Created Successfully";
    }

    @GetMapping("/subjects1")
    public List<SubjectCardDTO> getAllSubjects() {
        return ss.getAllSubjectCards();
    }
    
    @GetMapping("/subjects1/{id}")
    public Subject getSubjectById(
            @PathVariable Long id) {

        return ss.getSubjectById(id);
    }
    
    @DeleteMapping("/subjects/{id}")
    public String deleteSubject(@PathVariable Long id) {
        ss.deleteSubject(id);
        return "Deleted Successfully";
    }

    // ================= USER =================

    @PostMapping("/UserRegistration")
    public String registerUser(@RequestBody User user) {

        sr.saveRegisteration(user);

        return jwtUtil.generateToken(user.getEmail());
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest request) {

        if (request.getEmail().equals("admin@gmail.com")
                && request.getPassword().equals("admin123")) {

            return jwtUtil.generateToken(request.getEmail());
        }

        User user = sr.login(
                request.getEmail(),
                request.getPassword()
        );

        if (user != null) {

            return jwtUtil.generateToken(user.getEmail());
        }

        return "Invalid Email or Password";
    }
}