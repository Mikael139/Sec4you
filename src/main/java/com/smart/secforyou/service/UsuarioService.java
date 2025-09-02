package com.smart.secforyou.service;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.smart.secforyou.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final Firestore firestore;

    public UsuarioService(Firestore firestore) {
        this.firestore = firestore;
    }

    public void salvarUsuario(String id, Usuario usuario) throws ExecutionException, InterruptedException {
        CollectionReference usuarios = firestore.collection("usuarios");

        if (id == null || id.isEmpty()) {
            usuarios.add(usuario).get();
        } else {
            usuarios.document(id).set(usuario).get();
        }
    }

    // Lista todos os usuários
    public List<Usuario> listarUsuarios() throws ExecutionException, InterruptedException {
        ApiFuture<QuerySnapshot> future = firestore.collection("usuarios").get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        return documents.stream()
                .map(doc -> doc.toObject(Usuario.class))
                .collect(Collectors.toList());
    }

    // Buscar usuário por ID
    public Usuario buscarUsuario(String id) throws ExecutionException, InterruptedException {
        DocumentReference docRef = firestore.collection("usuarios").document(id);
        return docRef.get().get().toObject(Usuario.class);
    }

    // Deletar usuário
    public void deletarUsuario(String id) throws ExecutionException, InterruptedException {
        firestore.collection("usuarios").document(id).delete().get();
    }
}
