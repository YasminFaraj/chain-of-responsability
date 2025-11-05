public class Main {
    public static void main(String[] args) {

        Consumidor c1 = new Consumidor("Yasmin", 30000);
        Consumidor c2 = new Consumidor("Laura", 150000);
        Consumidor c3 = new Consumidor("João", 600000);

        Handler gerente = new GerenteHandler();
        Handler diretor = new DiretorHandler();
        Handler presidente = new PresidenteHandler();

        gerente.setProximo(diretor);
        diretor.setProximo(presidente);

        System.out.println("\n--- Avaliação de Empréstimos ---\n");
        gerente.aprovarEmprestimo(c1);
        System.out.println();
        gerente.aprovarEmprestimo(c2);
        System.out.println();
        gerente.aprovarEmprestimo(c3);
    }
}
