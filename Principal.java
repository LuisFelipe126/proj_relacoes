package relacao;

public class Principal {
 public static void main(String[] args) {
     Departamento dep = new Departamento("RH");
     Empresa emp = new Empresa("HyperX", dep);

     System.out.println("Empresa: " + emp.getNome());
     System.out.println("Departamento: " + emp.getDepartamento().getNome());
 }
}
