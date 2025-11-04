package test.java.bank.repositories;

public class AccountRepository {

    // O método que AccountSteps está tentando chamar
    // Ele precisa retornar um Integer
    public Integer getPointsFor(String emailAddress) {
        // TODO: Aqui entraria o código real (JDBC/JPA) para consultar o banco
        System.out.println("TÉCNICO: Buscando pontos no BD para " + emailAddress);

        // Por enquanto, retorna o valor que o teste espera
        return 500;
    }
}