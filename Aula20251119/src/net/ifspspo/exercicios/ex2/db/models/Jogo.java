package net.ifspspo.exercicios.ex2.db.models;

public class Jogo {
    private static final String TABLE_NAME = "jogos";
    private static final String NOME_FIELD_NAME = "nome";
    private static final String DESENVOLVEDOR_FIELD_NAME = "desenvolvedor";
    private static final String PLATAFORMA_FIELD_NAME = "plataforma";
    private static final String COPIAS_VENDIDAS_FIELD_NAME = "copias_vendidas";

    private int id;
    private String nome;
    private String desenvolvedor;
    private String plataforma;
    private int copiasVendidas;
    
    public Jogo(String nome, String desenvolvedor, String plataforma, int copiasVendidas) {
        this.nome = nome;
        this.desenvolvedor = desenvolvedor;
        this.plataforma = plataforma;
        this.copiasVendidas = copiasVendidas;
    }

    public static String getTableName() {
        return TABLE_NAME;
    }
    public static String getNomeFieldName() {
        return NOME_FIELD_NAME;
    }
    public static String getDesenvolvedorFieldName() {
        return DESENVOLVEDOR_FIELD_NAME;
    }
    public static String getPlataformaFieldName() {
        return PLATAFORMA_FIELD_NAME;
    }
    public static String getCopiasVendidasFieldName() {
        return COPIAS_VENDIDAS_FIELD_NAME;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getDesenvolvedor() {
        return desenvolvedor;
    }
    public void setDesenvolvedor(String desenvolvedor) {
        this.desenvolvedor = desenvolvedor;
    }
    public String getplataforma() {
        return plataforma;
    }
    public void setplataforma(String plataforma) {
        this.plataforma = plataforma;
    }
    public int getCopiasVendidas() {
        return copiasVendidas;
    }
    public void setCopiasVendidas(int copiasVendidas) {
        this.copiasVendidas = copiasVendidas;
    }
}
