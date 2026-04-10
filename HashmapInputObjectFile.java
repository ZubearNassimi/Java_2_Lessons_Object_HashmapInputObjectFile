/**
 * @author Zubear Nassimi
 */
package ReadingFromTextFiles.Object;

import java.io.*;
import java.util.*;

public class HashmapInputObjectFile 
{
    public static void main(String[] args) throws IOException, ClassNotFoundException
    {
        File               md     = new File ("cities.bin");
        FileInputStream    stream = new FileInputStream (md);
        ObjectInputStream  input  = new ObjectInputStream (stream);
        
        HashMap cities;
        cities = (HashMap)(input.readObject()); //HashMap <Object, Object>
        
        for(Object object: cities.keySet())
        {
            String cityName = (String)object;
            int population = (Integer)cities.get(cityName);
            
            System.out.println(cityName + ": " + population);
        }
    }
}