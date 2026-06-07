package com.hmonge.my_portfolio_backend.rest;

import com.hmonge.my_portfolio_backend.model.Skill;
import com.hmonge.my_portfolio_backend.service.ISkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/skill")
@RequiredArgsConstructor
public class SkillController {

    private final ISkillService skillService;

    @GetMapping("/all")
    public List<Skill> findAll(){
        return skillService.findAll();
    }

    @GetMapping("/{id}")
    public Skill findById(@PathVariable Long id){
        Optional<Skill> info = skillService.findById(id);
        if (info.isPresent()){
            return info.get();
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Habilidad no disponible en el ID: " + id);
        }
    }

    @PostMapping
    public ResponseEntity<Skill> save(@RequestBody Skill skill){
        Skill newSkill = skillService.save(skill);
        return new ResponseEntity<>(newSkill, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Skill update(@PathVariable Long id, @RequestBody Skill skill){
        skill.setId(id);
        return skillService.save(skill);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        skillService.deleteById(id);
    }
}
