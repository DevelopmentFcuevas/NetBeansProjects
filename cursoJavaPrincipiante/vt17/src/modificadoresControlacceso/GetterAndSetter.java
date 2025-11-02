package modificadoresControlacceso;

class GetterAndSetter{
    private String formato;
    
    public String getFormat(){
        return this.formato;
    }
    
    public void setFormat(String formato){
        if( (formato.equals("admin")) || (formato.equals("OutKast")) ){
            this.formato = formato;
        }
    }
    
    public static void main(String[] args) {
        GetterAndSetter logger = new GetterAndSetter();
        logger.setFormat("admin");
        System.out.println("formato: "+logger.getFormat());
    }
}