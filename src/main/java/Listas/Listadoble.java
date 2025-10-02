package Listas;

public class Listadoble {
    
    Nodo primero;
    Nodo ultimo;
    
    public Listadoble(){
        primero = null;
        ultimo = null;
    }
    
    public void ingresarnodo (int dato){
        Nodo nuevo = new Nodo();
        nuevo.dato = dato;
        
        if(primero == null){
            primero = nuevo;
            primero.siguiente = null;
            primero.anterior = null;
            ultimo = primero;
        }else{
            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            nuevo.siguiente = null;
            ultimo = nuevo;
        }
        
    }
    
    public void Desplegarlista(){
        Nodo actual = new Nodo();
        actual = ultimo;
        while(actual != null){
            System.out.println(actual.dato);
            actual = actual.anterior;
        }
    }
}
