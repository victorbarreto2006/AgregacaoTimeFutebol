public class time {
    private String nome;
    private String Estadio;
    private String SocioTorcedor;


    public time(String nome, String estadio, String socioTorcedor) {
        this.setNome(nome);
        this.setEstadio(estadio);
        this.setSocioTorcedor(socioTorcedor);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEstadio() {
        return Estadio;
    }

    public void setEstadio(String estadio) {
        Estadio = estadio;
    }

    public String getSocioTorcedor() {
        return SocioTorcedor;
    }

    public void setSocioTorcedor(String socioTorcedor) {
        SocioTorcedor = socioTorcedor;
    }


    @Override
    public String toString() {
        return "time{" +
                "nome='" + nome + '\'' +
                ", Estadio='" + Estadio + '\'' +
                ", SocioTorcedor='" + SocioTorcedor + '\'' +
                '}';
    }
}
