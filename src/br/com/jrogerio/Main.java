package br.com.jrogerio;

public class Main {

    public static void main(String[] args) {

        Moto moto1 = new Moto();
        moto1.setMarca("Kawasaki");
        moto1.setModelo("Z-1000");
        moto1.setCor("Verde");
        moto1.setCilindradas(1000);
        moto1.setAnoDeFabricacao(2026);
        moto1.exibirInformacoes();

        System.out.println("------------------------");

        Moto moto2 = new Moto();
        moto2.setMarca("Honda");
        moto2.setModelo("CBR 650R");
        moto2.setCor("Vermelha");
        moto2.setCilindradas(650);
        moto2.setAnoDeFabricacao(2024);
        moto2.exibirInformacoes();
    }
}

