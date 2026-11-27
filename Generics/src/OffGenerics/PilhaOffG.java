package NoGenerics;

public class PilhaOffG  
{
    List pilha = new ArrayList();

    //CONSTRUTOR
    public PilhaOffG() 
    {
        this.pilha = new ArrayList();
    }

    //METODOS

    public void push(Object obj)
    {
        pilha.add(obj, 0);
    }

    public Object top()
    {
        if (this.isEmpty())
            return null;
        
        return this.pilha.get(0);
    }

    public boolean isEmpty()
    {
        return pilha.isEmpty();
    }

    public boolean pop()
    {
        if (this.isEmpty())
            return false;

        pilha.remove(0);
        return true;
    }
    
}