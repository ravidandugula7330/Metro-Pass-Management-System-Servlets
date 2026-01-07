package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.MetroPassDao;
import com.codegnan.dao.MetroPassDaoImpl;
import com.codegnan.dto.MetroPass;

public class MetroPassServiceImpl
        implements MetroPassService {

    MetroPassDao dao = new MetroPassDaoImpl();

    public String addPass(MetroPass pass) {
        return dao.save(pass);
    }

    public MetroPass getPass(int passId) {
        return dao.findById(passId);
    }

    public List<MetroPass> getAllPasses() {
        return dao.findAll();
    }

    public String updatePass(MetroPass pass) {
        return dao.update(pass);
    }

    public String deletePass(int passId) {
        return dao.delete(passId);
    }
}