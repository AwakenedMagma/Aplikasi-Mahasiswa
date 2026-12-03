/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author verdians
 */
public class ModelHewan {
    private int id;
    private String nama;
    private String jenis;
    private String bunyi;
    
    // Constructor Berparameter
    public ModelHewan(String nama, String jenis, String bunyi) {
        this.nama = nama;
        this.jenis = jenis;
        this.bunyi = bunyi;
    }
    
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getNama(){
        return nama;
    }
    public void setNama(String nama){
        this.nama = nama;
    }
    public String getJenis(){
        return jenis;
    }
    public void setJenis(String jenis){
        this.jenis = jenis;
    }
    public String getBunyi(){
        return bunyi;
    }
    public void setBunyi(String bunyi){
        this.bunyi = bunyi;
    }
}
