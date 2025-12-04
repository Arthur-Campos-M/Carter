/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package telas;

/**
 *
 * @author Arthur
 */
public class dadosCartoesSalvos {
    private int id;
    private String numeroCartao;
    private String nomeCartao;
    private String validade;
    private String cvv;
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getNumeroCartao(){
        return numeroCartao;
    }
    
    public void setNumeroCartao(String numeroCartao){
        this.numeroCartao = numeroCartao;
    }
    
    public String getNomeCartao(){
        return nomeCartao;
    }
    
    public void setNomeCartao(String nomeCartao){
        this.nomeCartao = nomeCartao;
    }
    
    public String getValidade(){
        return validade;
    }
    
    public void setValidade(String validade){
        this.validade = validade;
    }
    
    public String getCvv(){
        return cvv;
    }
    
    public void setCvv(String cvv){
        this.cvv = cvv;
    }
    
    
    
}
