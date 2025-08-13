package exceptions;

public class ParametrosInvalidosException extends Exception{
	
	private static final long serialVersionUID = 1L;

	public void ParametrosInvalidosException() {
		System.out.println("O segundo parâmetro deve ser maior que o primeiro");
	}

}
