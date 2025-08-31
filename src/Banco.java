import java.util.LinkedList;

public class Banco {
private LinkedList<usuario>usuarioV = new LinkedList<>();


    public void ADIONAR(usuario U){
   usuarioV.add(U);
    }



//buscar
    public usuario Buscar(int id) {
        for (usuario u : usuarioV) {
     if (u.getId() == id){
         return  u;
     }
        }
        return null;
    }
//listar

public void LISTARUSUARIO(){
        for (usuario u : usuarioV){
            System.out.println(u);
        }
}
//atualizar
public boolean ATUALIZAR(int novoID, String NovoEmail, String NovoNome){
usuario U = Buscar(novoID);

    if (U != null){
        U.setNome(NovoNome);
        U.setId(novoID);
        U.setEmail(NovoEmail);
    return true;
    }
    return false;
    }
//remover
public boolean REMOVER(int id){
          usuario U = Buscar(id);
if (U!= null){
    usuarioV.remove(U);
return true;
}
return false;
    }

}




