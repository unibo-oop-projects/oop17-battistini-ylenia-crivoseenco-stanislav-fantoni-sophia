/**
 * 
 */
package bzzbomber.model;


import java.io.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;


/**
 * @author Sophia Fantoni
 *
 */
public class SaveOnFileImpl implements SaveOnFile{

	private File file;
	
	private void writeToFile(){
        try ( BufferedWriter w = new BufferedWriter(new FileWriter(this.file))){
    /*        for (int i: this.commands){
                w.write(String.valueOf(i)); 
                w.newLine();
            }*/
        } catch (IOException e){} 
    }
	
}
