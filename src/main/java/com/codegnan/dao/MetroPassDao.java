package com.codegnan.dao;

import java.util.List;

import com.codegnan.dto.MetroPass;

public interface MetroPassDao {

    String save(MetroPass pass);
    MetroPass findById(int passId);
    List<MetroPass> findAll();
    String update(MetroPass pass);
    String delete(int passId);
}
