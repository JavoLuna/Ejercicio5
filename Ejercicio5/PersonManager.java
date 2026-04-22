import java.io.RandomAccessFile;
import java.util.Vector;

public class PersonManager {
    
    private static final int tamNom=15;
    private static final int tamDni=4;
    private static final int tamAlt=4;
    private static final int tamReg=tamNom+tamDni+tamAlt;
    private Vector<Person> personas = null;
    private RandomAccessFile archivo;

    public PersonManager() throws Exception{
        personas=new Vector();
        archivo=new RandomAccessFile("personas.dat","rw");
    }

    public void addPerson(Person p){
        personas.add(p);
    }
    
    public void removePerson(String nombre){
        personas.remove(nombre);
    }

    public Person searchPerson (String nombre){
        for(Person p : personas){
            if (p.getNombre().equals(nombre)) {
                return p;
            }
        }
        return null;
    }

    public void savePersons() throws Exception{
        archivo.seek(archivo.length());
        for(Person p:personas){
            archivo.writeUTF(agregarNombre(p.getNombre()));
            archivo.writeInt(p.getDni());
            archivo.writeInt(p.getAltura());
        }
    }

    public String agregarNombre(String nombre){
        if (nombre.length()>=15){
            return nombre.substring(0, 15);
        }else{
            return String.format("%-15s",nombre);
        }
    }
    
    public Vector<Person> retrievePersons() throws Exception{
        String nombre;
        int dni;
        int alt;
        archivo.seek(0);
        while (archivo.getFilePointer()<archivo.length()){
            nombre=archivo.readUTF();
            dni=archivo.readInt();
            alt=archivo.readInt();
            //AGREGAR
        }
    }
}
