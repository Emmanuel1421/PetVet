import java.util.Scanner;
public class Main
{   private final static Scanner scn = new Scanner(System.in);
	
	private final static PetMachine petMachine = new PetMachine();
	
	public static void main(String[] args) {
		
		var opc = -1;
		
		do{
		    System.out.println("=== Escolha uma das opções ===");
		    System.out.println("1 - Dar banho no pet");
		    System.out.println("2 - Abastecer a máquina com água");
	        System.out.println("3 - Abastecer a máquina com shampoo");
	        System.out.println("4 - Verificar água da máquina");
	        System.out.println("5 - Verificar shampoo da máquina");
	        System.out.println("6 - Verificar se tem pet no banho");
	        System.out.println("7 - Colocar pet na máquina");
            System.out.println("8 - Retirar pet da máquina");
            System.out.println("9 - Limpar a máquina");
            System.out.println("0 - Sair");
            
            opc = scn.nextInt();
            
            switch(opc) {
                case 5:
                    var amount = petMachine.getShampoo();
                    System.out.println("A máquina está no momento com "+ getShampoo + litros de shampoo)
                case 6:
                    petMachine.checkIfHasPet();
                case 7: 
                    setPetInPetMachine();
                case 8:
                    petMachine.removePet();
                case 9:
                    petMachine.washedMachine();
            }
		}while (opc != 0);
	        
		}
		public static void checkIfHasPet(){
		    var hasPet = petMachine.hasPet();
		    System.out.println(hasPet ? " Tem pet na máquina" : "Não tem pet na máquina");
		}
    
}
		public static void setPetInPetMachine(){
		    var name = "";
		    while (name == null || name.isEmpty()){
		         System.out.println("Informe o nome do pet");
		         name = scn.next();
		    }
		   
		    var pet = new Pet(name);
		    petMachine.setPet(pet);
		    System.out.println("O pet "+ pet.getName()+ "foi colocado na máquina");
		}
		public void getPetFromMachine(){
		    petMachine.removePet();
		}
	}
}