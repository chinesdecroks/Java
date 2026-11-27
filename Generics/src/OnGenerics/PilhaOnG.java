package OnGenerics;

import java.util.ArrayList;

public class PilhaOnG<T>
{
    private ArrayList<T> pilha;

    public PilhaOnG() 
    {
        this.pilha = new ArrayList<T>();
    }

    public void push(T obj)
    {
        this.pilha.add(obj, 0);
    }

    public T top()
    {
        if (this.pilha.isEmpty())
            return null;

        return this.pilha.get(0);
    }

    public boolean isEmpty()
    {
        return this.pilha.isEmpty();
    }

    public boolean pop()
    {
        if (this.pilha.isEmpty())
            return false;

        this.pilha.remove(0);
        return true;
    }
}

