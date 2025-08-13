package com.example.schoolservice.controller;

import com.example.schoolservice.decorator.DataResponse;
import com.example.schoolservice.decorator.ListResponse;
import com.example.schoolservice.decorator.Response;
import com.example.schoolservice.entity.School;
import com.example.schoolservice.service.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/school")
public class SchoolController {

    @Autowired
    SchoolService schoolService;

    @PostMapping("/add")
    public DataResponse<School> addSchool(@RequestBody School school) {
        DataResponse<School> dataResponse = new DataResponse<School>();
        try {
            dataResponse.setData(schoolService.addSchool(school));
            dataResponse.setStatus(Response.getSuccessResponse("School created successfully"));
        } catch (Exception e) {
            dataResponse.setStatus(Response.getBadRequestResponse(e.getMessage()));
        }
        return dataResponse;
    }

    @GetMapping("/get/{id}")
    public DataResponse<School> fetchSchoolById(@PathVariable int id) {
        DataResponse<School> dataResponse = new DataResponse<>();
        try {
            dataResponse.setData(schoolService.fetchSchoolById(id));
            dataResponse.setStatus(Response.getSuccessResponse("School fetched successfully"));
        } catch (Exception e) {
            dataResponse.setStatus(Response.getBadRequestResponse(e.getMessage()));
        }
        return dataResponse;
    }

    @GetMapping("/get")
    public ListResponse<School> getAllSchool() {
        ListResponse<School> listResponse = new ListResponse<>();
        try {
            listResponse.setData(schoolService.getAllSchool());
            listResponse.setStatus(Response.getSuccessResponse("School fetched successfully"));
        } catch (Exception e) {
            listResponse.setStatus(Response.getBadRequestResponse(e.getMessage()));
        }
        return listResponse;
    }
}
