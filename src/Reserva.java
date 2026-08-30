import java.time.LocalDate;

public class Reserva {
	
	int id;
	Cliente cliente;
	Quarto quarto;
	LocalDate data_chekin;
	LocalDate data_checkout;
	double valor_total;
	String status = "Confirmada"; // Vamos inicar como "Confirmada"
	

}
