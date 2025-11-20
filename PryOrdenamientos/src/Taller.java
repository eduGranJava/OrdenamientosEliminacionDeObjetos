import java.util.ArrayList;
import java.util.List;

public class Taller {
    private List<Motocicleta> taller;

    public Taller() {
        taller = new ArrayList<Motocicleta>();
        predefinir();
    }

    public void predefinir(){
        taller.add(new Motocicleta(1, "bmw", 200, 2000, 1500f));
        taller.add(new Motocicleta(20, "suzuki", 500, 2025, 1800f));
        taller.add(new Motocicleta(15, "mercedes", 100, 2026, 2500f));
        taller.add(new Motocicleta(11, "yamaha", 300, 1999, 9800f));
        taller.add(new Motocicleta(17, "honda", 200, 2021, 1300f));
    }

    public void agregar(Motocicleta moto){
        taller.add(moto);
    }

    public void ordenarPorId(){ // Ordenamiento por burbuja
        Motocicleta aux;
        for(int i=0; i<taller.size()-1; i++){
            for(int j=i+1; j<taller.size(); j++){
                if(taller.get(i).getCodigo()>taller.get(j).getCodigo()){
                    aux = taller.get(i);
                    taller.set(i, taller.get(j));
                    taller.set(j, aux);
                }
            }
        }
    }

    public void ordenarPorPrecio(){ // Ordenamiento por incersión (baraja)
        Motocicleta aux;
        int j;
        for(int i=1; i<taller.size(); i++){
            aux = taller.get(i);
            j = i-1;
            while(j>=0 && aux.getPrecio()<taller.get(j).getPrecio()){
                taller.set(j+1, taller.get(j));
                j--;
            }
            taller.set(j+1, aux);
        }
    }

    public void ordenarPorCilindraje(){ // De mayor a menor por metodo de baraja
        Motocicleta aux;
        int j;
        for(int i=1; i<taller.size(); i++){
            aux = taller.get(i);
            j = i-1;
            while(j>=0 && aux.getCilindraje()>taller.get(j).getCilindraje()){
                taller.set(j+1, taller.get(j));
                j--;
            }
            taller.set(j+1, aux);
        }
    }

    public List<Motocicleta> getTaller() {
        return taller;
    }
}
