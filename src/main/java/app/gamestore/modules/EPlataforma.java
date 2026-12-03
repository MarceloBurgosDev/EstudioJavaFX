package app.gamestore.modules;

public enum EPlataforma {
    PS5(1), SWITCH_2(2), SWITCH(3), PC(4), PS4(5), XBOX(6);

    private final int codigo;

    EPlataforma(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}
