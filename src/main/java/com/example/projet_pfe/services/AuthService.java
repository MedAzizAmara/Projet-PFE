package com.example.projet_pfe.services;
import com.example.projet_pfe.dto.LoginRequest;
import com.example.projet_pfe.dto.LoginResponse;
import com.example.projet_pfe.dto.RegisterCandidatRequest;
import com.example.projet_pfe.dto.RegisterRecruteurRequest;
import org.springframework.web.multipart.MultipartFile;

public interface AuthService {
    LoginResponse inscrireCandidat(RegisterCandidatRequest request);
    LoginResponse inscrireRecruteur(RegisterRecruteurRequest request, MultipartFile patente) throws Exception;
    LoginResponse connecter(LoginRequest request);
}