package com.hmonge.my_portfolio_backend.rest;

import com.hmonge.my_portfolio_backend.model.Experience;
import com.hmonge.my_portfolio_backend.service.IExperienceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/experience")
public class ExperienceController {

    private final IExperienceService experienceService;

    public ExperienceController(IExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    @GetMapping("/all")
    public List<Experience> findAll(){
        return experienceService.findAll();
    }

    @GetMapping("/{id}")
    public Experience findById(@PathVariable Long id){
        Optional<Experience> info = experienceService.findById(id);
        if (info.isPresent()){
            return info.get();
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Experiencia no disponible en el ID: " + id);
        }
    }

    @PostMapping
    public ResponseEntity<Experience> save(@RequestBody Experience experience){
        Experience newExperience = experienceService.save(experience);
        return new ResponseEntity<>(newExperience, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Experience update(@PathVariable Long id, @RequestBody Experience experience){
        experience.setId(id);
        return experienceService.save(experience);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        experienceService.deleteById(id);
    }
}
