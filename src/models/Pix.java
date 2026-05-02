package models;

public class Pix implements MetodoPagamento {
    private String chavepix;
    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Pagamento com pix realizado para a chave \""+chavepix+"\" de "+valor);
        return true;
    }

    public String getChavepix() {
        return chavepix;
    }

    public void setChavepix(String chavepix) {
        this.chavepix = chavepix;
    }
}
