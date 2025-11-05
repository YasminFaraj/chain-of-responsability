public class GerenteHandler extends Handler {
    private static final double LIMITE_APROVACAO = 50000.0;

    @Override
    public void aprovarEmprestimo(Consumidor consumidor) {
        if (consumidor.getValorSolicitado() <= LIMITE_APROVACAO) {
            System.out.println("Gerente aprovou o empréstimo de R$ " 
                + consumidor.getValorSolicitado() + " para " + consumidor.getNome() + ".");
        } else {
            System.out.println("Gerente: valor acima do limite, encaminhando para o Diretor...");
            if (proximo != null) {
                proximo.aprovarEmprestimo(consumidor);
            }
        }
    }
}
