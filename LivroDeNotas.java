//ao criar classes crie altamente coesas
public class LivroDeNotas{
    //variavel de instancia (instância = objeto)
    private String disciplina;

    //isso é um construtor, nao existe método construtor
    //assionado quando usa new
    public LivroDeNotas(String disciplina){
        this.setDisciplina(disciplina);
    }


    public void setDisciplina(String disciplina){
        if(disciplina.length() >= 3){
            this.disciplina = disciplina; //
        }
    }

    public String getDisciplina(){
        return disciplina;
    }

    public void exibirMensagem(){
        System.out.println("Bem Vindo ao livro de " + disciplina);
    }
}