// Heitor Afonso Vieira de Almeida
// 1261947346

public class Filme {
    public String titulo;
    public String diretor;
    public int anoLancamento;
    public int duracao;
    public double nota;

    public void exibirDetalhes(){
        System.out.println("Titulo: "+titulo);
        System.out.println("Diretor: "+diretor);
        System.out.println("Duração: "+duracaoFormatada());
        System.out.println("Nota: "+nota);
        if (recomendado()) {
            System.out.println("Recomendado: SIM");
        } else {
            System.out.println("Recomendado: NÃO");
        }
    }

    public String duracaoFormatada(){
        int horas = duracao/60;
        int minutos = duracao%60;
        return horas+"h "+minutos+"m";         
    }

    public boolean recomendado(){
    if (nota>=7) {
        return true;
    } else {
        return false;
    }
    }
}