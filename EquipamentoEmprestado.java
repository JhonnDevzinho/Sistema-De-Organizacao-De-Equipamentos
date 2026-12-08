public class EquipamentoEmprestado extends ItemEmprestado implements Renovavel{

    private String local;
    private boolean renovado;

    public EquipamentoEmprestado(int codigo, String nome, String status, String local) {
        super(codigo, nome, status);
        this.local = local;
        this.renovado = false;
    }

    public String getLocal() {return local;}
    public boolean isRenovado() {return renovado;}

@Override 
public void renovarEmprestimo() {
    renovado = true;
    }

@Override 
public String getTipo() {return "Equipamento";}

@Override 
public String toString() {
    return "Código:" + getCodigo()
            + "| Nome:" + getNome()
            + "| Tipo:" + getTipo()
            + "| Status:" + getStatus()
            + "| Local:" + local
            + "| Renovado:" + (renovado? "Sim" : "Não");
    }
}