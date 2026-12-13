public class Tarefas {
    private String nome;
    private String descricao;
    private int importancia;
    private String duracao;
    private String prazo;


    public Tarefas() {
    }

    public Tarefas(String nome, String descricao, int importancia, String horaEstimada, String prazo) {
        this.nome = nome;
        this.descricao = descricao;
        this.importancia = importancia;
        this.duracao = horaEstimada;
        this.prazo = prazo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getImportancia() {
        return importancia;
    }

    public void setImportancia(int importancia) {
        this.importancia = importancia;
    }

    public String getHoraEstimada() {
        return duracao;
    }

    public void setHoraEstimada(String horaEstimada) {
        this.duracao = horaEstimada;
    }

    public String getPrazo() {
        return prazo;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }

    public String classificaTarefa(){
        if (importancia > 5 && importancia < 0){
            return "Formato incorreto, digite de 1 a 5";
        } else if (importancia > 3) {
            return "Alta";
        }else if (importancia == 3){
            return "Média";
        }
        else return "Baixa";
    }
    @Override
    public String toString() {
       return  "Nome: "+nome+"\n" +
                "Descricão: "+descricao+"\n" +
                "Importancia: "+classificaTarefa()+"\n" +
                "Duração: "+ duracao +"\n" +
                "Prazo: "+prazo;
    }

    public String criarDescricaoParaIa(){
        return "Nome: "+nome+"\n" +
                "Descricão: "+descricao+"\n" +
                "Importancia: "+importancia+"\n" +
                "Duração: "+ duracao +"\n" +
                "Prazo: "+prazo;
    }

    }

