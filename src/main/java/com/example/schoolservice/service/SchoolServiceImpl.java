package com.example.schoolservice.service;

import com.example.schoolservice.entity.School;
import com.example.schoolservice.repository.SchoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchoolServiceImpl implements SchoolService {

    @Autowired
    SchoolRepository schoolRepository;

    @Override
    public School addSchool(School school) {
        return schoolRepository.save(school);
    }

    @Override
    public List<School> getAllSchool() {
        return schoolRepository.findAll();
    }

    @Override
    public School fetchSchoolById(int id) {
        return schoolRepository.findById(id).orElseThrow(() -> new RuntimeException("School not found"));
    }
}
