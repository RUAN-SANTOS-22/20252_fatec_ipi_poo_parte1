//ao criar classes crie altamente coesas
public class LivroDeNotas{
    //variavel de instancia (instância = objeto)
    private String disciplina;

    public void setDisciplina(String d){
        disciplina = d;
    }

    public void exibirMensagem(){
        System.out.println("Bem Vindo ao livro de " + disciplina);
    }

}