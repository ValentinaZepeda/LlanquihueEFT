package model;

public class Rut {
    private String valor;

    public Rut(String valor) throws RutInvalidoException {
        setValor(valor);
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) throws RutInvalidoException {
        if (valor == null || !valor.trim().matches("^[0-9]{7,8}-[0-9kK]$")) {
            throw new RutInvalidoException("Formato de RUT invalido: " + valor + " (use ej. 12345678-9)");
        }
        this.valor = valor.trim().toUpperCase();
    }

    @Override
    public String toString() {
        return valor;
    }
}