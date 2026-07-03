package exmodulo26;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class JornadaTrabalho {

    private LocalDate data;
    private LocalTime entrada;
    private LocalTime saida;
    private Duration horasTrabalhada;

    public JornadaTrabalho(LocalDate data, LocalTime entrada, LocalTime saida) {
        this.data = data;
        this.entrada = entrada;
        this.saida = saida;

        validarRegistroPonto(entrada, saida);
        this.horasTrabalhada = calcularHoraTrabalhada();
    }

    public Duration calcularHoraTrabalhada() {
        Duration tempo = Duration.between(entrada, saida).minusHours(1);

        if (tempo.isNegative()) {
            throw new IllegalArgumentException("Tempo trabalhado inválido");
        }
        return tempo;
    }

    private void validarRegistroPonto(LocalTime entrada, LocalTime saida) {
        if (entrada.isBefore(LocalTime.of(6, 0)) || entrada.isAfter(LocalTime.of(22, 0))) {
            throw new IllegalArgumentException("Horário invalido, a entrada e saida precisa ser entre 6:00 e 22:00");
        }
        if (saida.isAfter(LocalTime.of(22, 0))) {
            throw new IllegalArgumentException("Horário inválido, a saida precisa será até as 22:00");
        }
        if (!saida.isAfter(entrada)) {
            throw new IllegalArgumentException("Horário inválido, a saida precisa ser maior que a entrada");
        }
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getEntrada() {
        return entrada;
    }

    public LocalTime getSaida() {
        return saida;
    }

    public Duration getHorasTrabalhada() {
        return horasTrabalhada;
    }
}

