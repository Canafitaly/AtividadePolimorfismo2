package models;

public class Boleto implements MetodoPagamento{
    private String codigodebarra,datavencimento;


    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Pagamento de "+valor+ " R$ deve se feito usando esse código: \n"+codigodebarra+"\n pague ate "+this.datavencimento);
        return true;
    }

    public String getCodigodebarra() {
        return codigodebarra;
    }

    public void setCodigodebarra(String codigodebarra) {
        this.codigodebarra = codigodebarra;
    }

    public String getDatavencimento() {
        return datavencimento;
    }

    public void setDatavencimento(String datavencimento) {
        this.datavencimento = datavencimento;
    }
}
