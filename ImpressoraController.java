package controller;

import controller.Fila;

public class ImpressoraController {
    public void insereDocumento(Fila<String> f, String documento) {
        f.insert(documento);
    }

    public void imprime(Fila<String> f) throws Exception {
        if (f.isEmpty()) throw new Exception("Nenhum documento na fila");
        while (!f.isEmpty()) {
            String doc = f.remove();
            String[] partes = doc.split(";");
            System.out.println("[#PC: " + partes[0] + " – Arquivo: " + partes[1] + "]");
            long tempo = (long) ((Math.random() * 1000) + 1000);
            Thread.sleep(tempo);
        }
    }
}
