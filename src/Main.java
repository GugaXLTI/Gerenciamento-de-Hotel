import java.util.Scanner;
import java.util.Locale;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Main {
	
	static int op;
	static int op_relatorios;
	static int id_proximo_cliente = 1;
	static int id_proximo_funcionario = 1;
	static int id_proximo_quarto = 1;
	static int id_proxima_reserva = 1;
	
	static String usuario = "";
	static String senha = "";
	static String conta_usuario = "";
	static String conta_senha = "";
	static boolean conta_criada = false;
	static boolean login = false;
	
	static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	static ArrayList<Cliente> clientes = new ArrayList<>();
	static ArrayList<Funcionario> funcionarios = new ArrayList<>();
	static ArrayList<Quarto> quartos = new ArrayList<>();
	static ArrayList<Reserva> reservas = new ArrayList<>();
	
	//-------------------------------------------------------
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Escolha uma das opções abaixo: ");
		System.out.println("");
		
		do {
			
		
		
		exibir_menu();
		op = sc.nextInt();
		sc.nextLine();
		
		switch(op) {
		
		case 1: criar_conta(sc); break;
		case 2: login(sc); break;
		case 3: if(verificacao()) cadastrar_cliente(sc); break; 
		case 4: if(verificacao()) listar_clientes(); break;
		case 5: if(verificacao()) cadastrar_funcionario(sc); break;
		case 6: if(verificacao()) listar_funcionarios(); break;
		case 7: if(verificacao()) cadastrar_quarto(sc); break;
		case 8: if(verificacao()) listar_quartos(); break;
		case 9: if(verificacao()) editar_quarto(sc); break;
		case 10: if(verificacao()) criar_reserva(sc); break;
		case 11: if(verificacao()) listar_reservas_cliente(sc); break;
		case 12: if(verificacao()) finalizar_reserva(sc); break;
		case 13: if(verificacao()) cancelar_reserva(sc); break;
		case 14: if(verificacao()) relatorios(sc); break;
		case 15: if(verificacao()) logout(); break;
		case 16:
			System.out.println("");
			System.out.println("Programa encerrado.");
			System.out.println("");
			break;
			
		default: 
			System.out.println("");
			System.out.println("Opção inválida.");
			System.out.println("");
			break;
		}
		}while(op != 16);
		
		sc.close();
	}
	
	// Métodos do projeto
	
	
	// Método exibir_menu;
	static void exibir_menu() {
		System.out.println("[1] - CRIAR CONTA");
		System.out.println("[2] - LOGIN");
		System.out.println("[3] - CADASTRAR CLIENTE");
		System.out.println("[4] - LISTAR CLIENTES");
		System.out.println("[5] - CADASTRAR FUNCIONÁRIO");
		System.out.println("[6] - LISTAR FUNCIONÁRIOS");
		System.out.println("[7] - CADASTRAR QUARTO");
		System.out.println("[8] - LISTAR QUARTOS");
		System.out.println("[9] - EDITAR QUARTO");
		System.out.println("[10] - CRIAR RESERVA");
		System.out.println("[11] - LISTAR RESERVAS DE UM CLIENTE");
		System.out.println("[12] - FINALIZAR RESERVA");
		System.out.println("[13] - CANCELAR RESERVA");
		System.out.println("[14] - RELATÓRIOS");
		System.out.println("[15] - LOGOUT");
		System.out.println("[16] - SAIR");
	}
	
	static void criar_conta(Scanner sc) {
		System.out.println("### CRIAR CONTA ###");
		System.out.println("");
		
		if(conta_criada) {
			System.out.println("Conta já existente.");
			return;
		}
		else {
			System.out.println("Crie seu usuário: ");
			usuario = sc.nextLine();
			System.out.println("Crie sua senha: ");
			senha = sc.nextLine();
			System.out.println("");
			conta_criada = true;
		}
	}
	
	// Método login;
	static void login(Scanner sc) {
		System.out.println("### LOGIN ###");
		System.out.println("");
		
		if(!conta_criada) {
			System.out.println("Crie uma conta.");
			return;
		}
		else if(login) {
			System.out.println("Conta já logada.");
			return;
		}
		else {
			while(!login) {
				System.out.println("Digite seu usuário: ");
				conta_usuario = sc.nextLine();
				System.out.println("Digite sua senha: ");
				conta_senha = sc.nextLine();
				
				if(conta_usuario.equals(usuario) && conta_senha.equals(senha)) {
					login = true;
					System.out.println("");
					System.out.println("Login realizado com sucesso!");
					System.out.println("");
				}
				else {
					System.out.println("Usuário ou senha incorretos.");
				}
				
			}
		}
	}
	
	//método verificação de conta;
	
	static boolean verificacao() {
		if(!conta_criada || !login) {
			System.out.println("Conta e login necessários.");
			return false;
		}
		return true;
	}
	
	static void cadastrar_cliente(Scanner sc) {
		System.out.println("### CADASTRAR CLIENTE ###");
		System.out.println("");
		
		Cliente clt = new Cliente();
		clt.id = id_proximo_cliente;
		id_proximo_cliente++;
		
		System.out.println("Nome do cliente: ");
		clt.nome = sc.nextLine();
		System.out.println("CPF: ");
		clt.cpf = sc.nextLine();
		System.out.println("Telefone: ");
		clt.telefone = sc.nextLine();
		System.out.println("E-mail: ");
		clt.email = sc.nextLine();
		System.out.println("");
		
		clientes.add(clt);
		System.out.println("");
		System.out.println("Cliente cadastrado com sucesso!");
		System.out.println("ID cliente: " + clt.id);
		System.out.println("");
	}
	
	// Método Listar clientes;
	
	static void listar_clientes() {
		System.out.println("### LISTAR CLIENTES ###");
		System.out.println("");
		
		for(Cliente c : clientes) {
			System.out.println("ID cliente: " + c.id);
			System.out.println("Nome: " + c.nome);
			System.out.println("CPF: " + c.cpf);
			System.out.println("Endereço: " + c.endereco);
			System.out.println("");
		}
	}
	
	// Método Cadastrar funcionário;
	
	static void cadastrar_funcionario(Scanner sc) {
		System.out.println("### CADASTRAR FUNCIONÁRIO ###");
		System.out.println("");
		
		Funcionario f = new Funcionario();
		f.id = id_proximo_funcionario;
		id_proximo_funcionario++;
		
		System.out.println("Nome do Funcionário: ");
		f.nome = sc.nextLine();
		System.out.println("Telefone: ");
		f.telefone = sc.nextLine();
		System.out.println("Cargo: ");
		f.cargo = sc.nextLine();
		System.out.println("Salário: ");
		f.salario = sc.nextDouble();
		System.out.println("");
		
		funcionarios.add(f);
		System.out.println("");
		System.out.println("Funcionário cadastrado com sucesso!");
		System.out.println("ID funcionário: " + f.id);
		System.out.println("");
	}
	
	// Método LISTAR FUNCIONÁRIOS;
	
	static void listar_funcionarios() {
		System.out.println("### LISTAR FUNCIONÁRIOS ###");
		System.out.println("");
		
		for(Funcionario f : funcionarios) {
			System.out.println("ID funcionário: " + f.id);
			System.out.println("Nome: " + f.nome);
			System.out.println("Telefone: " + f.telefone);
			System.out.println("Cargo: " + f.cargo);
			System.out.println("Salário: " + f.salario);
			System.out.println("");
		}
	}
	
	// Método CADASTRAR QUARTO;
	
	static void cadastrar_quarto(Scanner sc) {
		System.out.println("### CADASTRAR QUARTO");
		System.out.println("");
		
		Quarto qrt = new Quarto();
		qrt.id = id_proximo_quarto;
		id_proximo_quarto++;
		
		System.out.println("Número: ");
		qrt.numero = sc.nextInt();
		sc.nextLine();
		System.out.println("Tipo de quarto: (Solteiro, casal, Suite...)");
		qrt.tipo = sc.nextLine();
		System.out.println("Preço diária: ");
		qrt.preco_diaria = sc.nextDouble();
		sc.nextLine();
		
		quartos.add(qrt);
		System.out.println("");
		System.out.println("Quarto cadastrado com sucesso!");
		System.out.println("ID quarto: " + qrt.id);
		System.out.println("");
		
	} 
	
	// Método - Listar quartos;

	static void listar_quartos() {
		System.out.println("### LISTAR QUARTOS ###");
		System.out.println("");
		
		for(Quarto q : quartos) {
			System.out.println("ID quarto: " + q.id);
			System.out.println("Número do quarto: " + q.numero);
			System.out.println("Tipo de quarto: " + q.tipo);
			System.out.printf("Preço diária: R$ %.2f%n", q.preco_diaria);
			String status = q.disponivel ? "Disponível" : "Ocupado";
			System.out.println("Status: " + status);
			System.out.println("");
		}
	}
	
	// Método - EDITAR QUARTO
	
	static void editar_quarto(Scanner sc) {
		
		System.out.println("### EDITAR QUARTO ###");
		System.out.println("");
		
		System.out.println("Digite o ID do quarto: ");
		int id_quarto = sc.nextInt();
		sc.nextLine();
		
		boolean encontrado = false;
		for(Quarto q: quartos) {
			if(q.id == id_quarto) {
				encontrado = true;
				System.out.println("-----------------------");
				System.out.println("### QUARTO ENCONTRADO ###");
				System.out.println("-----------------------");
				
				System.out.println("");
				System.out.println("=== ATENÇÃO ===");
				System.out.println("");
				
				System.out.println("Presione 'ENTER' caso não queira fazer nenhuma alteração.");
				System.out.println("");
				
				System.out.println("Número do quarto - Atual: " + q.numero);
				System.out.println("Novo número do quarto: ");
				int novo_numero = sc.nextInt();
				sc.nextLine();
				if(novo_numero > 0) {
					q.numero = novo_numero;
				}
				
				System.out.println("Tipo de quarto - Atual: ");
				System.out.println("Novo quarto: " + q.tipo);
				String novo_quarto = sc.nextLine();
				if(!novo_quarto.isEmpty()) {
					q.tipo = novo_quarto;
				}
				
				System.out.printf("Valor da diária - Atual: R$ %.2f%n ", q.preco_diaria);
				System.out.println("Novo valor: ");
				double novo_preco = sc.nextDouble();
				sc.nextLine();
				if(novo_preco > 0) {
					q.preco_diaria = novo_preco;
				}
			}
		}
		if(!encontrado) {
			System.out.println("ID quarto: " + id_quarto + " não encontrado.");
		}	
	}
	
	// Método - CRIAR RESERVA
	
	static void criar_reserva(Scanner sc) {
		System.out.println("### CRIAR RESERVA ###");
		System.out.println("");
		
		System.out.println("Digite o ID do cliente: ");
		int id_cliente = sc.nextInt();
		sc.nextLine();
		
		Cliente cliente_encontrado = null;
		for(Cliente c : clientes) {
			if	(c.id == id_cliente) {
				cliente_encontrado = c;
				break;
			}
		}
		if(cliente_encontrado == null) {
			System.out.println("ID cliente: " + id_cliente + " não encontrado.");
			return;
		}
		
		System.out.println("Digite o ID do quarto: ");
		int id_quarto = sc.nextInt();
		sc.nextLine();
		
		Quarto quarto_encontrado = null;
		for(Quarto q : quartos) {
			if(id_quarto == q.id) {
				quarto_encontrado = q;
				break;
			}
		}
		if(quarto_encontrado == null) {
			System.out.println("ID quarto: " + id_quarto + " não encontrado.");
			return;
		}
		
		if(quarto_encontrado.disponivel == false) {
			System.out.println("Quarto não está disponível.");
			return;
		}
		
		System.out.println("Datas do Check-in: (dd/MM/YYYY)");
		String dataIn = sc.nextLine();
		LocalDate checkin = LocalDate.parse(dataIn, formato);
		
		System.out.print("Data check-out (dd/MM/yyyy): ");
		String dataOut = sc.nextLine();
		LocalDate checkout = LocalDate.parse(dataOut, formato);
		
		if(checkout.isBefore(checkin) || checkout.isEqual(checkin)) {
			System.out.println("Data de checkout deve ser posterior ao check-in.");
		    return;
		}
		
		long diarias = ChronoUnit.DAYS.between(checkin, checkout);
		double total = diarias * quarto_encontrado.preco_diaria;
		
		Reserva r = new Reserva();
		r.id = id_proxima_reserva;
		id_proxima_reserva++;
		
		r.cliente = cliente_encontrado;
		r.quarto = quarto_encontrado;
		r.data_chekin = checkin;
		r.data_checkout = checkout;
		r.valor_total = total;
		r.status = "Confirmada";
		
		quarto_encontrado.disponivel = false;
		
		reservas.add(r);
		System.out.println("Reserva criada com sucesso!");
		System.out.println("ID reserva: " + r.id);
		System.out.printf("Total = R$ %.2f%n", total);
		System.out.println("");
	}
	
	// Método listar reservas de um cliente;
	
	static void listar_reservas_cliente(Scanner sc) {
		System.out.println("### LISTAR RESERVAS DE UM CLIENTE");
		System.out.println("");
		
		System.out.println("Digite o ID do cliente: ");
		int id_cliente = sc.nextInt();
		sc.nextLine();
		
		Cliente cliente_encontrado = null;
		for(Cliente c : clientes) {
			if(id_cliente == c.id) {
				cliente_encontrado = c;
				break;
			}
		}
		if(cliente_encontrado == null) {
			System.out.println("ID cliente: " + id_cliente + " não encontrado.");
			return;
		}
		
		boolean encontrado = false;
		for(Reserva r : reservas) {
			if(r.cliente.id == cliente_encontrado.id) {
				encontrado = true;
				System.out.println("");
				System.out.println("### RESERVAS CLIENTE - " + cliente_encontrado.nome);
				System.out.println("");
				
				System.out.println("ID reserva: " + r.id);
				System.out.println("ID Quarto: " + r.quarto.id);
				System.out.println("Número do quarto: " + r.quarto.numero);
				System.out.println("Tipo de quarto: " + r.quarto.tipo);
				System.out.println("Data Checkin: " + r.data_chekin.format(formato));
				System.out.println("Data Checkout: " + r.data_checkout.format(formato));
				System.out.printf("Total = R$ %.2f%n", r.valor_total);
				System.out.println("Status: " + r.status);
				System.out.println("");
			}
		}
		
		if(!encontrado) {
			System.out.println("Esse cliente não possui nenhuma reserva.");
		}	
	}
	
	// Método - Finalizar a reserva;
	
	static void finalizar_reserva(Scanner sc) {
		System.out.println("### FINALIZAR RESERVA ###");
		System.out.println("");
		
		System.out.println("Digite o ID da reserva: ");
		int id_reserva = sc.nextInt();
		sc.nextLine();
		
		Reserva reserva_encontrada = null;
		for(Reserva r : reservas) {
			if(id_reserva == r.id) {
				reserva_encontrada = r;
				break;
			}
		}
		if(reserva_encontrada == null) {
			System.out.println("ID reserva: " + id_reserva + " não encontrada.");
			return;
		}
		
		if(!reserva_encontrada.status.equalsIgnoreCase("Confirmada")) {
			System.out.println("Essa reserva não pode ser finalizada. Status atual: " + reserva_encontrada.status);
			return;
		}
		
		reserva_encontrada.quarto.disponivel = true;
		
		reserva_encontrada.status = "Finalizada";
		
		System.out.println("Reserva finalizada com sucesso!");
		System.out.println("Quarto liberado!");
		System.out.println("");
	}
	
	// Método - Cancelar Reserva;
	
	static void cancelar_reserva(Scanner sc) {
		System.out.println("### CANCELAR RESERVA ###");
		System.out.println("");
		
		System.out.println("Digite o ID da reserva: ");
		int id_reserva = sc.nextInt();
		sc.nextLine();
		
		Reserva reserva_encontrada = null;
		for(Reserva r : reservas) {
			if(id_reserva == r.id) {
				reserva_encontrada = r;
				break;
			}
		}
		if(reserva_encontrada == null) {
			System.out.println("ID reserva: " + id_reserva + " não encontrado.");
			return;
		}
		
		if(reserva_encontrada.status.equalsIgnoreCase("Confirmada")) {
			reserva_encontrada.quarto.disponivel = true;
			reserva_encontrada.status = "Cancelada";
			reserva_encontrada.valor_total = 0;
			System.out.println("");
			System.out.println("Reserva Cancelada com sucess!");
			System.out.println("");
		}
		else {
			System.out.println("Essa reserva não pode ser cancelada.");
			
		}
	}
	
	// Método - Relátorios;
	
	static void relatorios(Scanner sc) {
		System.out.println("### RELATÓRIOS ###");
		System.out.println("");
		
		do {
			
			
		System.out.println("[1] - OCUPAÇÃO DO HOTEL");
		System.out.println("[2] - FATURAMENTO TOTAL");
		System.out.println("[3] - CLIENTE COM MAIS RESERVAS");
		System.out.println("[4] - SAIR");
		
		int op_relatorios = sc.nextInt();
		sc.nextLine();
		
		switch(op_relatorios) {
		
		case 1: ocupacao_total(); break;
		case 2: faturamento_total(); break;
		case 3: cliente_com_mais_reservas(); break;
		case 4:
			System.out.println("");
			System.out.println("Saindo...");
			System.out.println("");
			break;
		default:
			System.out.println("");
			System.out.println("opção inválida.");
			System.out.println("");
			break;
		
		} // chave switch;
		}while(op_relatorios != 4);
	}// chave método;
	
	// case 1 - Método ocupação total;
	
	static void ocupacao_total() {
		
		if(quartos.isEmpty()) {
			System.out.println("Lista de quartos vazia.");
			return;
		}
		
		int ocupados = 0;
		
		for(Quarto q : quartos) {
			if(q.disponivel == false) {
				ocupados++;
			}
		}
		System.out.println("*** RESULTADOS ***");
		System.out.println("==============================");
		
		double ocupacao = (double) ocupados / quartos.size() * 100;
		
		System.out.printf("Ocupação: %.2f%%%n", ocupacao);
		System.out.println("");
	}
	
	// case 2 - Faturamento total;
	
	static void faturamento_total() {
		double total = 0;
		for(Reserva r : reservas) {
			
			
			if(r.status.equalsIgnoreCase("Finalizada")) {
				total += r.valor_total;
			}
		}
		
		System.out.println("*** RESULTADOS ***");
		System.out.println("");
		
		System.out.printf("Faturamento total = R$ %.2f%n", total);
		System.out.println("");
	}
	
	// case 3 - cliente_com_mais_reservas;
	
	static void cliente_com_mais_reservas() {
	    Cliente clienteTop = null;
	    int maxReservas = 0;

	    for (Cliente c : clientes) {
	        int count = 0;
	        for (Reserva r : reservas) {
	            if (r.cliente.id == c.id && 
	                (r.status.equalsIgnoreCase("CONFIRMADA") || r.status.equalsIgnoreCase("FINALIZADA"))) {
	                count++;
	            }
	        }
	        if (count > maxReservas) {
	            maxReservas = count;
	            clienteTop = c;
	        }
	    }

	    if (clienteTop != null) {
	        System.out.println("Cliente com mais reservas: " + clienteTop.nome + " (" + maxReservas + " reservas)");
	    } else {
	        System.out.println("Nenhum cliente com reservas.");
	    }
	}
	
	static void logout() {
		System.out.println("### LOGOUT ###");
		System.out.println("");
		
		login = false;
		System.out.println("");
		System.out.println("Logout realizado com sucesso!");
		System.out.println("");
	}
}