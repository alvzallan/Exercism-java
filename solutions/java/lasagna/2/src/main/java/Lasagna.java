public class Lasagna {

public int expectedMinutesInOven() {
        int x =40;
    return x;  // tiempo fijo en minutos
    }

    // Método que calcula el tiempo restante en el horno
    public int remainingMinutesInOven(int minutesInOven) {
       
        return expectedMinutesInOven() - minutesInOven;
    }

    // Método que calcula el tiempo de preparación según las capas
    public int preparationTimeInMinutes(int layers) {
        return layers * 2; // 2 minutos por capa
    }

    // Método que calcula el tiempo total (preparación + horneado)
    public int totalTimeInMinutes(int layers, int minutesInOven) {
        return preparationTimeInMinutes(layers) + minutesInOven;
    }
}
