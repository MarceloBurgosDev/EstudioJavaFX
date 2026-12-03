package app.gamestore.modules;

public enum EGenero {
    PLATAFORMA_2D(1), PLATAFORMA_3D(2), FPS(3), RPG(4), JRPG(5);

    private final int codigo;

    EGenero(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}
