/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algotask2;

/**
 *
 * @author Nouran
 */
public class Cell {
    int first;
    int second;
    
    public Cell(int f, int s){
        this.first = f;
        this.second = s;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cell)) return false;
        Cell other = (Cell) o;
        return first == other.first && second == other.second;
    }
    
    //automatically generated and won't be used :)
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 23 * hash + this.first;
        hash = 23 * hash + this.second;
        return hash;
    }
    
}
