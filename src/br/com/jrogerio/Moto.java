package br.com.jrogerio;

/**
 * Classe que representa uma moto
 * @author Josué Rogério
 * @version 1.0
 */

public class Moto {

    private String marca;
    private String modelo;
    private String cor;
    private int cilindradas;
    private int anoDeFabricacao;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAnoDeFabricacao() {
        return anoDeFabricacao;
    }

    public void setAnoDeFabricacao(int anoDeFabricacao) {
        this.anoDeFabricacao = anoDeFabricacao;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /**
     * Exibe no console todas as informações da moto
     */
    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Cor: " + cor);
        System.out.println("Cilindradas: " + cilindradas);
        System.out.println("Ano de Fabricação: " + anoDeFabricacao);
    }
}
