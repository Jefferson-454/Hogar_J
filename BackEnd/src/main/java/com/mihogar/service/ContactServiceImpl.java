package com.mihogar.service;

import com.mihogar.dto.request.ContactRequest;
import com.mihogar.entity.Contact;
import com.mihogar.entity.Property;
import com.mihogar.entity.User;
import com.mihogar.repository.ContactRepository;
import com.mihogar.repository.PropertyRepository;
import com.mihogar.repository.UserRepository;
import com.mihogar.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Contact enviarMensaje(ContactRequest request, String correoCliente) {
        User cliente = userRepository.findByCorreo(correoCliente)
                .orElseThrow(() -> new NotFoundException("Usuario cliente no encontrado"));

        Property propiedad = propertyRepository.findById(request.getPropertyId())
                .orElseThrow(() -> new NotFoundException("Propiedad no encontrada"));

        Contact contacto = Contact.builder()
                .property(propiedad)
                .client(cliente)
                .mensaje(request.getMensaje())
                .telefonoContacto(request.getTelefonoContacto())
                .build();

        return contactRepository.save(contacto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contact> obtenerMisMensajesRecibidos(String correoOwner) {
        User owner = userRepository.findByCorreo(correoOwner)
                .orElseThrow(() -> new NotFoundException("Dueño no encontrado"));
                
        return contactRepository.findByProperty_Owner_IdOrderByCreatedAtDesc(owner.getId());
    }
}