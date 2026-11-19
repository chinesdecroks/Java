package Pilha;

import Excecao.PilhaVaziaException;
import java.util.ArrayList;

public class Pilha
{
    private ArrayList<Object> stack;


    //CONSTRUTOR
    public Pilha()
    {
        this.stack = new ArrayList<Object>();
    }

    //MÉTODOS
    public void push(Object e)
    {
        this.stack.add(0, e);
    }

    public void pop() throws PilhaVaziaException
    {
        if (this.empty())
            throw new PilhaVaziaException("Pilha Vazia");

        this.stack.remove(this.top());
    }

    public Object top()
    {
        return this.stack.get(0);
    }

    public boolean empty()
    {
        if (this.stack.isEmpty())
            return true;

        return false;
    }

    public void showStack()
    {
        for (Object o : this.stack)
        {
            if (this.empty())
                System.out.println("VAZIA");
            else
                System.out.println(o);
        }
    }

    public static void main(String[] args)
    {

    }
}
