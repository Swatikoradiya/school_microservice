package com.example.schoolservice.service;

import com.example.schoolservice.entity.School;

import java.util.List;

public interface SchoolService {

    School addSchool(School school);

    List<School> getAllSchool();

    School fetchSchoolById(int id);
}
