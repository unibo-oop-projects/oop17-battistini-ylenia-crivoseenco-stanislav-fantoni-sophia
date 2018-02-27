package bzzbomber.model;


/**
 * INUTILE!!!!!!!!!! (?)
 */
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public class ReadFromFileImpl implements ReadFromFile {

	//private final String filename;
    
    public ReadFromFileImpl(String nameFile) {
    	List<Integer> list = new ArrayList<>();
    	    	try(BufferedReader file = new BufferedReader(new FileReader(nameFile))){
    		String s;
    		 while((s=file.readLine()) != null) {
                 list.add(Integer.parseInt(s));
                 System.out.println(Integer.getInteger(file.readLine()));
             }
    	}catch (Exception e) {
            e.printStackTrace();
        }
    }
    
   
    
    
 
 
}
