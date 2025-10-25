package main.java;

import java.lang.reflect.Method;
import java.util.Scanner;

public class ContaTerminal {

	private static final String VALUE_OF = "valueOf";
	private static final int MAX_TRIES = 3;

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.printf("Realizaremos seu cadastro no banco.\n"
				+ "Serão solicitados seu nome, número da conta, agência e saldo.\n"
				+ "Você terá até 3 chances para digitar cada uma das informações antes de o processo parar.\n\n");
		Integer contaNumero = readInput(Integer.class, "numero da conta", scanner);
		String agenciaNumero = readInput(String.class, "agencia", scanner);
		String nome = readInput(String.class, "nome do cliente", scanner);
		Double saldo = readInput(Double.class, "saldo", scanner);
		scanner.close();
		System.out.printf(
				"Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %s e seu saldo R$%.2f já está disponível para saque.",
				nome, agenciaNumero, contaNumero, saldo);
	}

	public static <T> T readInput(Class<T> type, String inputName, Scanner scanner) {
		Method method;
		try {
			if (type.getSimpleName().equals("String")) {
				method = type.getMethod(VALUE_OF, Object.class);
			} else {
				method = type.getMethod(VALUE_OF, String.class);
			}
		} catch (NoSuchMethodException | SecurityException e) {
			throw new RuntimeException("Cannot cast to " + type.getName());
		}

		int count = 0;
		T value = null;
		while (count < MAX_TRIES) {
			System.out.printf("Digite um valor para %s: ", inputName);
			String inputValue = scanner.next();
			try {
				Object object = method.invoke(null, inputValue);
				value = type.cast(object);
				break;
			} catch (Exception e) {
				System.out.println("Valor invalido. Tente novamente!");
			}
			count++;
		}
		return value;
	}
}