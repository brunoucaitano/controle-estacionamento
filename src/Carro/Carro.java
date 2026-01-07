package Carro;

public class Carro implements ICarro {

    private String placa;
    private int horarioChegada;
    private int horarioSaida;

    public Carro(String placa, int horarioChegada, int horarioSaida) {
        this.placa = placa;
        this.horarioChegada = horarioChegada;
        this.horarioSaida = horarioSaida;
    }

    @Override
    public String getPlaca() {
        return placa;
    }

    @Override
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    @Override
    public int getHorarioChegada() {
        return horarioChegada;
    }

    @Override
    public void setHorarioChegada(int horarioChegada) {
        if (horarioChegada < 0) { 
            throw new IllegalArgumentException("O horário de chegada não pode ser negativo.");
        }
        this.horarioChegada = horarioChegada;
    }

    @Override
    public int getHorarioSaida() {
        return horarioSaida;
    }

    @Override
    public void setHorarioSaida(int horarioSaida) {
        if (horarioSaida < 0) { 
            throw new IllegalArgumentException("O horário de saída não pode ser negativo.");
        }
        this.horarioSaida = horarioSaida;
    }

    @Override
    public int compareTo(ICarro outroCarro) {
        return Integer.compare(this.horarioChegada, outroCarro.getHorarioChegada());
    }
    
    @Override
    public String toString() {
        return "Placa: " + placa + " | Chegada: " + horarioChegada + " | Saída: " + horarioSaida;
    }
}
