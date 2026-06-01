package com.mihogar.controller;

import com.mihogar.dto.request.ContactRequest;
import com.mihogar.entity.Contact;
import com.mihogar.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    // POST /api/messages -> Enviar mensaje de contacto para un inmueble (HU-024)
    @PostMapping
    public ResponseEntity<Contact> enviarMensaje(@Valid @RequestBody ContactRequest request, Authentication authentication) {
        String correo = authentication.getName(); 
        Contact nuevoMensaje = contactService.enviarMensaje(request, correo);
        return new ResponseEntity<>(nuevoMensaje, HttpStatus.CREATED);
    }

    // GET /api/messages/me -> Ver los mensajes que he recibido en mis publicaciones (HU-017)
    @GetMapping("/me")
    public ResponseEntity<List<Contact>> obtenerMisMensajes(Authentication authentication) {
        String correo = authentication.getName();
        List<Contact> mensajes = contactService.obtenerMisMensajesRecibidos(correo);
        return ResponseEntity.ok(mensajes);
    }
}