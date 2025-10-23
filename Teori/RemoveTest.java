/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Teori;

import java.util.ArrayList;

/**
 *
 * @author INDYRA
 */
public class RemoveTest {
    
    public static void main(String[] args) {
    ArrayList<String> arr = new ArrayList<String>();
        arr.add("Andrew");
        arr.add("Bob");
        arr.add("Cella");
        arr.add("Denlie");
        arr.add(null);
        arr.add("Emely");
        System.out.println(arr);
        
        arr.remove("Denlie");
        System.out.println(arr);
   
        arr.remove(3);
        System.out.println(arr);
    }
}