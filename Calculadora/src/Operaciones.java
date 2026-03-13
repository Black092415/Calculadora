public class Operaciones {



        public int num1;
        public int num2;

        public void sumar(int num1, int num2){
            int resultado = num1 + num2;
            System.out.println( " la suma es: " + resultado );
        }





    public static void main(String[] args){
            Operaciones calc = new Operaciones();
            calc.sumar(5,7);
        }

}
