/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stronginstitutions;

/**
 *
 * @author Menomi
 */
public class PublicEntity implements reportable{
    protected String entityName;
    protected String entityType;
    protected String region;
    protected double transparencyRating;
    protected double resourceEfficiency;
    protected String auditCompliance;
    protected String summary;
  
    //constructor
    public PublicEntity(String entityName, String entityType, String region, double transparencyRating, double resourceEfficiency, String auditCompliance, String summary){
        this.entityName = entityName;
        this.entityType = entityType;
        this.region = region;
        this.transparencyRating = transparencyRating;
        this.resourceEfficiency = resourceEfficiency;
        this.auditCompliance = auditCompliance;
        this.summary = summary;
        
    
    }
    
    //get methods
    public String getEntityName(){return entityName;}
    public String getEntityType(){return entityType;}
    public String getRegion(){return region;}
    public double getTransparencyRating(){return transparencyRating;}
    public double getResourceEfficiency(){return resourceEfficiency;}
    public String getAuditCompliance(){return auditCompliance;}
    public String getSummary() {return summary;}
    
    //No set methods because the user is not allowed to edit any information
    @Override
    public String getReport(){
    
        return "Entity: " + entityName + "[" + entityType + "]" + "\n" + "Region: "  + region + "\nTransparency: " + transparencyRating + " | Compliance: " + auditCompliance + "\n" + "Summary: " + summary;
    
    }


}