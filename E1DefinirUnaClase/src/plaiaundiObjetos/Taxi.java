package plaiaundiObjetos;

public class Taxi {
	private String Provincia;
	private String Matricula;
	private String Municipio;
	private String Motor;
	
	public Taxi() {
		Provincia = "Bizkaia";
		Matricula = "";
		Municipio = "";
		Motor = "";
		
	}
	
	public void setMatricula(String nuevaMatricula) {
			
		nuevaMatricula = Matricula;
		
	}
	public void setMunicipio(String nuevoMunicipio) {
		
		nuevoMunicipio = Municipio;
		
	}
	public void setTipoMotor(int tipoMotor) {
		
		if (tipoMotor == 0) {
			
			Motor = "desconocido";
			
		} else if (tipoMotor == 1) {
			
			Motor = "diesel";
			
		} else if (tipoMotor == 2) {
			
			Motor = "gasolina";
		}
	}
	
	public String getMatricula() {
		return Matricula;
	}
	
	public String getMunicipio() {
		return Municipio;
	}
	
	public String getTipoMotor() {
		return Motor;
	}
	
	
	
	

}
