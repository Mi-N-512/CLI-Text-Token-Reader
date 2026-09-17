/*
 
DOES NOT WORK 


 */
package scannerspractice;
import javax.swing.*;
import java.util.*;
import java.io.*;
/**
 *
 * @author Contributor
 */
public class ScannersPractice {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        String filename = ("Rowers.txt");
        Scanner scFile = new Scanner (new File (filename));
        while (scFile.hasNext())
        {
            System.out.println(scFile.next());
        }
        
    }
    
}
