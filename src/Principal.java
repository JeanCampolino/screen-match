import br.com.alura.screenmatch.modelos.Filme;

public class Principal {
    public static void main(String[] args) {

        Filme meuFilme = new Filme();
        meuFilme.setNome("Starship Troopers");
        meuFilme.setDuracaoEmMinutos(185);
        meuFilme.setAnoDeLancamento(1996);

        meuFilme.exibeFichaTecnica();
        meuFilme.avalia(9.9);
        meuFilme.avalia(8);
        meuFilme.avalia(7.5);
        meuFilme.avalia(10);
        System.out.println("Totdal de avaliações: " + meuFilme.getTotalDeAvaliacoes());
        System.out.println(meuFilme.pegaMedia());
        //meuFilme.somaDasAvaliacoes= 10;
        //meuFilme.totalDeAvaliacoes= 2;
        //System.out.println(meuFilme.pegaMedia());

    }
}
