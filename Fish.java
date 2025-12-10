public class Fish{
	
  private String type;
  
  public Fish(){
	this.type="salmon";
  }
  
  public void setType (String species){
	this.type =species;
  }
  
  public String getType(){
	return this.type;
  }
  
  public void fly(){
	System.out.print("splash splash splash");
  }

}
