package com.hmonge.my_portfolio_backend.repository;

import com.hmonge.my_portfolio_backend.model.PersonalInfo;

import java.util.List;
import java.util.Optional;

public interface IPersonalInfoRepository {
    PersonalInfo save(PersonalInfo personalInfo);
    Optional<PersonalInfo> findById(int id);
    List<PersonalInfo> findAll();
    void deleteById(int id);
}
