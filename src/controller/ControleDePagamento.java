package controller;

import models.Boleto;
import models.CartaoDeCredito;
import models.Pix;

public class ControleDePagamento {

    CartaoDeCredito cartao ;
    Pix pix;
    Boleto boleto;

    public ControleDePagamento(){
        this.cartao=new CartaoDeCredito();
        this.boleto= new Boleto();
        this.pix=new Pix();
        pix.setChavepix("padaria_seu_marcos");
        boleto.setCodigodebarra("f349jr38tu5983jt98");
        boleto.setDatavencimento("23/5/2026");
        cartao.setNumeroCartao("3231390438-9449");
        cartao.setValidade("04/29");
        cartao.setNomeTitular("Tilapia");
    }

    public void pagamentos(double pagamento){
        System.out.println("meios de pagamento");
        System.out.println("Pix: ");
        if(this.pix.processarPagamento(pagamento)){
            System.out.println();
        }
        System.out.println("Cartão: ");
        if(this.cartao.processarPagamento(pagamento)){
            System.out.println();
        }
        System.out.println("Boleto: ");
        if(this.boleto.processarPagamento(pagamento)){
            System.out.println();
        }

        System.out.println("Essas foram as forma de pagamento");
    }


}
