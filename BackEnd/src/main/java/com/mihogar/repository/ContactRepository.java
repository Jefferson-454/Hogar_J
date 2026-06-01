package com.mihogar.repository;

import com.mihogar.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    
    // HU-017: Buscar mensajes dirigidos a las propiedades de un dueño (owner) específico
    List<Contact> findByProperty_Owner_IdOrderByCreatedAtDesc(Long ownerId);
    
    // Buscar mensajes que un cliente específico ha enviado
    List<Contact> findByClient_IdOrderByCreatedAtDesc(Long clientId);
}