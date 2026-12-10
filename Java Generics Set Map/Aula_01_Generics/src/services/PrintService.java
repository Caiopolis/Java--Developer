package services;

import java.util.ArrayList;
import java.util.List;

public class PrintService<T> { //Declaramos a classe como Genérica para ela aceitar qualquer tipo de dado em sua instancia.

	private List<T> list = new ArrayList<>(); //Tipo da lista também pode ser de qualquer tipo genérico, desde que seja igual o tipo da classe.

	public void addValue(T value) {
		list.add(value);
	}

	public T first() {
		if (list.isEmpty()) {
			throw new IllegalStateException("List is empty");
		}
		return list.get(0);
	}

	public void print() {
		System.out.print("[");
		if (!list.isEmpty()) {
			System.out.print(list.get(0));
		}
		for (int i = 1; i < list.size(); i++) {
			System.out.print(", " + list.get(i));
		}
		System.out.println("]");
	}
}