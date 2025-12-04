package dev.paglione.desafio.controle.injecao;

import dev.paglione.desafio.controle.injecao.entities.Order;
import dev.paglione.desafio.controle.injecao.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Scanner;

@SpringBootApplication
@ComponentScan({"dev.paglione.desafio.controle.injecao"})
public class Application implements CommandLineRunner {
	Scanner sc = new Scanner(System.in);
	OrderService orderService;

	public Application(OrderService orderService) {
		this.orderService = orderService;
	}

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.print("Código: ");
		Integer code = sc.nextInt();
		System.out.print("Valor básico: ");
		Double basic = sc.nextDouble();
		System.out.print("Porcentagem de desconto: ");
		Double discount = sc.nextDouble();

		Order order = new Order(code, basic, discount);
		System.out.println("Pedido código " + code);
		System.out.printf("Valor total: R$ %.2f", orderService.total(order));
	}
}
