public class DiretorHandler extends Handler {
    private static final double LIMITE_APROVACAO = 200000.0;

    @Override
    public void aprovarEmprestimo(Consumidor consumidor) {
        if (consumidor.getValorSolicitado() <= LIMITE_APROVACAO) {
            System.out.println("Diretor aprovou o empréstimo de R$ " 
                + consumidor.getValorSolicitado() + " para " + consumidor.getNome() + ".");
        } else {
            System.out.println("Diretor: valor acima do limite, encaminhando para o Presidente...");
            if (proximo != null) {
                proximo.aprovarEmprestimo(consumidor);
            }
        }
    }
}
