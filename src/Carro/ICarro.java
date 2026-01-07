package Carro;

public interface ICarro extends Comparable<ICarro> {

    String getPlaca();
    void setPlaca(String placa);

    int getHorarioChegada();
    void setHorarioChegada(int horarioChegada);

    int getHorarioSaida();
    void setHorarioSaida(int horarioSaida);

    @Override
    default int compareTo(ICarro outroCarro) {
        return Integer.compare(this.getHorarioChegada(), outroCarro.getHorarioChegada());
    }
}
