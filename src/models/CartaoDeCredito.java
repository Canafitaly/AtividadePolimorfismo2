package models;

public class CartaoDeCredito implements MetodoPagamento {

    private String numeroCartao, nomeTitular, validade;

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public String getValidade() {
        return validade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }

    @Override
    public boolean processarPagamento(double valor) {
        if(valor>0){
            System.out.println("pagamento realizado com sucesso");
            return true;
        }
        return false;
    }
}
