package Estacionamento;

import Carro.ICarro;

public interface IEstacionamento {

    void estacionarCarro(ICarro carro);
    void relatorioDiario();
	void removerCarro(String placa);

}
