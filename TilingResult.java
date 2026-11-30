/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algotask2;
import java.util.List;
/**
 *
 * @author Nouran
 */
public class TilingResult {
    boolean possible;
    List<Cell> dominoes;
 
    public TilingResult(boolean possible, List<Cell> dominoes) {
        this.possible = possible;
        this.dominoes = dominoes;
    }
}
