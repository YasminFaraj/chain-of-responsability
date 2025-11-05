public class PresidenteHandler extends Handler {
    @Override
    public void aprovarEmprestimo(Consumidor consumidor) {
        System.out.println("Presidente analisou o pedido.");
        if (consumidor.getValorSolicitado() <= 500000) {
            System.out.println("Presidente aprovou o empréstimo de R$ " 
                + consumidor.getValorSolicitado() + " para " + consumidor.getNome() + ".");
        } else {
            System.out.println("Presidente negou o empréstimo de R$ " 
                + consumidor.getValorSolicitado() + " para " + consumidor.getNome() 
                + " (valor muito alto).");
        }
    }
}
