public class usuario {
    private String nome;
    private int id;
    private String email;

    public usuario(String nome, int id, String email) {
        this.nome = nome;
        this.id = id;
        this.email = email;
    }


    public int getId() {return id;}

    public String getNome() {return nome;}

    public String getEmail() {return email;}

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "usuario{" +
                "nome='" + nome + '\'' +
                ", id=" + id +
                ", email='" + email + '\'' +
                '}';
    }
}
