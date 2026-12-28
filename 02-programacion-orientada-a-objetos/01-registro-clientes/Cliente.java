public class Cliente {

  private String identificacion;
  private String nombre;
  private String correo;
  private String telefono;

  public Cliente(String identificacion, String nombre, String correo, String telefono){
    setIdentificacion(identificacion);
    setNombre(nombre);
    setCorreo(correo);
    setTelefono(telefono);  
  }

  public String getIdentificacion(){
    return identificacion;
  }

  public String getNombre(){
    return nombre;
  }

  public String getCorreo(){
    return correo;
  }

  public String getTelefono(){
    return telefono;
  }

  public void setIdentificacion(String identificacion){
    if(identificacion !=null && !identificacion.trim().isEmpty()){
      this.identificacion = identificacion.trim();
    }
  }

  public void setNombre( String nombre){
    if(nombre !=null && !nombre.trim().isEmpty()){
      this.nombre = nombre.trim();
    }
    
  }

  public void setCorreo( String correo){
    if(correo !=null && !correo.trim().isEmpty()){
      int posicionArroba = correo.indexOf("@");
      int posicionPunto = correo.indexOf(".",posicionArroba);

      if(posicionArroba != -1 && posicionPunto > posicionArroba){

        String dominio = correo.substring(posicionArroba +1, posicionPunto);
        String extension = correo.substring(posicionPunto + 1);

        if(!dominio.isEmpty() && !correo.substring(0, posicionArroba).isEmpty() && !extension.isEmpty()){
            this.correo = correo.trim();
          
        }
        
      }
      
    }
    
  }

  public void setTelefono( String telefono){
    if(telefono !=null && !telefono.trim().isEmpty()){
    this.telefono = telefono.trim();
    }
  }
  
}

