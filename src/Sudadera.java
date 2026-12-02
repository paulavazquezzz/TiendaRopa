
public class Sudadera extends Prenda {

	private String marca;
    private boolean tieneCapucha;
    //no pongo en la cabecera el throws Exception porque tenemos una RunTime
	public Sudadera(String modelo, String color, Talla talla, double precio, int stock, String marca, boolean tieneCapucha){
		super(modelo, color, talla, precio, stock);
		if (marca.equals("Nike") && tieneCapucha) {
            throw new IllegalArgumentException("La marca Nike no fabrica modelos con capucha en esta tienda.");
        }
		this.marca=marca;
		this.tieneCapucha=tieneCapucha;
	}
	public String getMarca() {
        return marca;
    }

    public void setMarca(String marca){
        this.marca=marca;
    }

    public boolean getTieneCapucha(){
        return tieneCapucha;
    }

    public void setTieneCapucha(boolean tieneCapucha){
        this.tieneCapucha=tieneCapucha;
    }
    
    
    
    
    
}
