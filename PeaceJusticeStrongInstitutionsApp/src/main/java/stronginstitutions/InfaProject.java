/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stronginstitutions;

/**
 *
 * @author Menomi
 */
public class InfaProject {
    //defining variables
    private String title;
    private String status;
    private String location;
    private String description;
    private String type;
    private String sector;
    private double budget;
    
    //constructor
    public InfaProject(String title, String status, String location, String description, String type, String sector, double budget){
        this.title = title;
        this.status = status;
        this.location = location ;
        this.description = description;
        this.type = type;
        this.sector = sector;
        this.budget = budget;
    }
    
    //get methods
    public String getTitle(){
        return title;
    }
    
    public String getStatus(){
        return status;
    }
    public String getLocation(){
        return location;
    }
    public String getDescription(){
        return description;
    }
    public String getType(){
        return type;
    }
    public String getSector(){
        return sector;
    }
    public double getBudget(){
        return budget;
    }
    
    //set methods (because users are allowed to adit or add a project)
    public void setTitle(String title) {
        this.title = title;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setSector(String sector) {
        this.sector = sector;
    }
    public void setBudget(double budget) {
        this.budget = budget;
    }
    
    @Override
    public String toString() {
        return title + " (" + status + ")";
    }
    
    
    
    
}
