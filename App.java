import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        ArrayList<ItemEmprestado> lista = new ArrayList<>();

        EquipamentoEmprestado equipamento1 =
                new EquipamentoEmprestado(1, "Notebook", "Emprestado", "Laboratório 1");

        EquipamentoEmprestado equipamento2 =
                new EquipamentoEmprestado(2, "Projetor", "Emprestado", "Laboratório 2");

        //CREATE -- CADASTRAR EQUIPAMENTOS
        lista.add(equipamento1);
        lista.add(equipamento2);

        //READ -- LISTAR EQUIPAMENTOS
        System.out.println("=== EQUIPAMENTOS CADASTRADOS ===");

        for (ItemEmprestado item : lista) {
            System.out.println(item);
        }

        //UPDATE -- ALTERAR STATUS
        equipamento1.setStatus("Devolvido");

        //RENOVAR UM EMPRESTIMO
        equipamento2.renovarEmprestimo();

        System.out.println("\n=== EQUIPAMENTOS ATUALIZADOS ===");

        for (ItemEmprestado item : lista) {
            System.out.println(item);
        }

        //DELETE -- REMOVER UM EQUIPAMENTO
        lista.remove(equipamento1);

        System.out.println("\n=== LISTA APOS REMOCAO ===");

        for(ItemEmprestado item : lista) {
            System.out.println(item);
        }
    }
}