import controller.ControleDePagamento;

void main() {
    ControleDePagamento controleDePagamento=new ControleDePagamento();

    System.out.println("Realizando um pagamento de 120 reias");
    controleDePagamento.pagamentos(120d);

}
