package com.hmonge.my_portfolio_backend.rest;

import com.hmonge.my_portfolio_backend.model.Education;
import com.hmonge.my_portfolio_backend.service.IEducationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/education")
@RequiredArgsConstructor
public class EducationController {

    private final IEducationService educationService;

    @GetMapping("/all")
    public List<Education> findAll(){
        return educationService.findAll();
    }

    @GetMapping("/{id}")
    public Education findById(@PathVariable Long id){
        Optional<Education> info = educationService.findById(id);
        if (info.isPresent()){
            return info.get();
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Educacion no disponible en el ID: " + id);
        }
    }

    @PostMapping
    public ResponseEntity<Education> save(@RequestBody Education education){
        Education newEducation = educationService.save(education);
        return new ResponseEntity<>(newEducation, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Education update(@PathVariable Long id, @RequestBody Education education){
        education.setId(id);
        return educationService.save(education);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        educationService.deleteById(id);
    }
}
