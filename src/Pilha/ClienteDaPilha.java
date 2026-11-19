package Pilha;

import Excecao.PilhaVaziaException;
import java.util.Scanner;

public class ClienteDaPilha
{
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);

        Pilha stack = new Pilha();
        int n = s.nextInt();
        s.nextLine();

        for (int i = 0; i < n; i++)
        {
            String m = s.nextLine();
            stack.push(m);
        }

        int r = s.nextInt();

        for (int i = 0; i < r; i++)
        {
            try
            {
                stack.pop();
                System.out.println("Remoção feita com sucesso");
            } catch (PilhaVaziaException e)
            {
                System.out.println("\n**Remoção Impossível**\n" + e.getMessage());
            }
        }
    }


}
