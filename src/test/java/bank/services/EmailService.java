package test.java.bank.services;

import test.java.bank.domain.EmailMessage;

public class EmailService {

    // O método que AccountSteps está tentando chamar
    // Ele precisa retornar um EmailMessage
    public EmailMessage findEmailFor(String emailAddress) {
        // TODO: Aqui entraria o código real para checar um email
        System.out.println("TÉCNICO: Buscando email para " + emailAddress);

        // Por enquanto, retorna um email falso para o teste não quebrar
        return new EmailMessage("Welcome to Flying High!", "Your new account number is: 12345");
    }
}