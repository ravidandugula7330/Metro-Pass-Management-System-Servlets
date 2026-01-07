package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.MetroPass;

public interface MetroPassService {

    String addPass(MetroPass pass);
    MetroPass getPass(int passId);
    List<MetroPass> getAllPasses();
    String updatePass(MetroPass pass);
    String deletePass(int passId);
}