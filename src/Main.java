//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Rettangolo rettangolo = new Rettangolo();
        Triangolo triangolo = new Triangolo();

        int risultatoTri = triangolo.calcoloArea(10,3);
        int risultatoRet = rettangolo.calcoloArea(10,3);
        System.out.println(risultatoTri);
        System.out.println(risultatoRet);

    }
}