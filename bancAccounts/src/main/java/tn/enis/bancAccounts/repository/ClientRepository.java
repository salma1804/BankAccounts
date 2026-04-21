package tn.enis.bancAccounts.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import tn.enis.bancAccounts.entity.Client;


public interface ClientRepository extends JpaRepository<Client, Integer> {}
