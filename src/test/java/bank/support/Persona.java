package test.java.bank.support;


public class Persona {


    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String status;

    public Persona() {
    }

    /**
     * Este é o "método de fábrica" que constrói uma Persona com dados
     * pré-definidos, baseado no nome.
     */
    public static Persona withName(String name) {
        System.out.println("SUPORTE: Carregando dados da persona " + name);

        Persona persona = new Persona();


        if (name.equalsIgnoreCase("Jane")) {
            persona.firstName = "Jane";
            persona.lastName = "Smith";
            persona.email = "jane@acme.com";
            persona.password = "s3cr3t";
            persona.status = "Standard";
        }

        else {
            throw new IllegalArgumentException("Nenhuma persona de teste definida com o nome: " + name);
        }

        return persona;
    }


    public void setStatus(String status) {
        System.out.println("SUPORTE: Alterando status da persona para " + status);
        this.status = status;
    }

    public void save() {
        // TODO: Aqui é onde você realmente salvaria a persona no TestDatabase.
        // Por exemplo:
        // TestDatabase.saveMember(this);
        System.out.println("SUPORTE: Salvando estado da persona (" + this.email + ", status=" + this.status + ") no BD de teste...");
    }


    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getStatus() {
        return status;
    }
}