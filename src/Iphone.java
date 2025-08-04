import interfaces.Navegador;
import interfaces.ReprodutorMusical;
import interfaces.Telefone;

public class Iphone implements ReprodutorMusical, Telefone, Navegador{
    public void tocar() {
        System.out.println("Reproduzir música");
    }

    public void pausar() {
        System.out.println("Música pausada");
    }

    public void selecionarMúsica() {
        System.out.println("Selecionar música");
    }

    public void atender() {
        System.out.println("Atender chamada");
    }
    public void ligar() {
        System.out.println("Efetuar chamada");
    }
    public void recusar() {
        System.out.println("Recusar chamada");
    }
    public void atualizarPagina() {
        System.out.println("Atualizar página");
    }
    @Override
    public void abrirPagina(String url) {
        System.out.println("Abrir página " + url);        
    }
    @Override
    public void novaAba() {
        System.out.println("Abrir nova aba");        
    }

}
