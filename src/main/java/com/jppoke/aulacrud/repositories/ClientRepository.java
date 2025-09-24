package com.jppoke.aulacrud.repositories;

import com.jppoke.aulacrud.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
