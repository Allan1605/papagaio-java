public class Papagaio {
    public static void main(String[] args) {
        
        if(args.length == 0){
            System.out.println("Você nao digitou nada");
            System.out.println("Criado por Allan Alves");
            System.exit(0);
        } else{
            String nome = args[0];
            System.out.println(nome);
            System.out.println("Criado por Allan Alves");
        }
    }
}