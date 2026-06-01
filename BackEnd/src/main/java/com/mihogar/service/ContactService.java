package com.mihogar.service;

import com.mihogar.dto.request.ContactRequest;
import com.mihogar.entity.Contact;
import java.util.List;

public interface ContactService {
    Contact enviarMensaje(ContactRequest request, String correoCliente);
    List<Contact> obtenerMisMensajesRecibidos(String correoOwner);
}