package com.nour.poste.repos;

import com.nour.poste.entities.Poste;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PosteRepository  extends JpaRepository<Poste, Long> {
    Poste findByPosCode(String code);
}
