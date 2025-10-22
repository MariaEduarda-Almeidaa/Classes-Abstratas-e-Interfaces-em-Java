package src.Exercicio_4;

import java.util.ArrayList;
import java.util.List;

public class AutomacaoResidencial {
    private List<SmartTV> dispositivos;

    public AutomacaoResidencial() {
        this.dispositivos = new ArrayList<>();
    }

    public void adicionarDispositivo(SmartTV dispositivo) {
        dispositivos.add(dispositivo);
    }

    public void conectarTodos() {
        for (SmartTV dispositivo : dispositivos) {
            dispositivo.conectar();
        }
    }

    public void ligarTodos() {
        for (SmartTV dispositivo : dispositivos) {
            dispositivo.ligar();
        }
    }

    public void desligarTodos() {
        for (SmartTV dispositivo : dispositivos) {
            dispositivo.desligar();
        }
    }
}