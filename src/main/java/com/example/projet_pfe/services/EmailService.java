package com.example.projet_pfe.services;

public interface EmailService {
    void envoyerEmailAcceptation(String email, String nom, String titreOffre, String entreprise) throws Exception;
    void envoyerEmailRefus(String email, String nom, String titreOffre, String entreprise) throws Exception;
    void envoyerEmailApprobationRecruteur(String email, String nom, String entreprise) throws Exception;
    void envoyerEmailRejetRecruteur(String email, String nom) throws Exception;
}