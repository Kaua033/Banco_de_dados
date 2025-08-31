public class main {
    public static void main(String[] args) {
Banco BD = new  Banco();
        //ADICIONAR
        BD.ADIONAR(new usuario("kaua",1,"kaua12@gmail.com"));
    //LISTAR
    BD.LISTARUSUARIO();

    //BUSCAR
        BD.Buscar(2);
    //REMOVER
        BD.REMOVER(1);

        //ATUALIZAR
        BD.ATUALIZAR(2,"roberto13@gmail.com", "roberto");

    }

}
