package model;



public class SmartphoneModel {
	private String modelCode;
	private int modelQuantity;
	private String modelName;
	private float modelPrice;
	private String modelCompany;
	private String modelReleaseDate;
	private String modelVersion;


	// Constructor
	public SmartphoneModel(String modelCode, String modelName, String modelCompany, String modelReleaseDate, String modelVersion, int modelQuantity, float modelPrice) {
		this.modelCode = modelCode;
		this.modelName = modelName;
		this.modelCompany = modelCompany;
		this.modelReleaseDate = modelReleaseDate;
		this.modelVersion = modelVersion;
		this.modelQuantity = modelQuantity;
		this.modelPrice = modelPrice;
	}
	
	
	// Getter and Setter
	public String getModelCode() {
		return modelCode;
	}
	
	public void setModelCode(String modelCode) {
		this.modelCode = modelCode;
	}
	
	public String getModelName() {
		return modelName;
	}
	
	public void setModelName(String modelName) {
		this.modelName = modelName;
	}
	
	public String getModelCompany() {
		return modelCompany;
	}
	
	public void setModelCompany(String modelCompany) {
		this.modelCompany = modelCompany;
	}
	
	
	
	public String getModelReleaseDate() {
		return modelReleaseDate;
	}
	
	public void setModelReleaseDate(String modelReleaseDate) {
		this.modelReleaseDate = modelReleaseDate;
	}
	
	public String getModelVersion() {
		return modelVersion;
	}
	
	
	public void setModelVersion(String modelVersion) {
		this.modelVersion = modelVersion;
	}
	
	
	public int getModelQuantity() {
		return modelQuantity;
	}
	
	public void setModelQuantity(int modelQuantity) {
		this.modelQuantity = modelQuantity;
	}
	
	public float getModelPrice() {
		return modelPrice;
	}
	
	public void setModelPrice(float modelPrice) {
		this.modelPrice = modelPrice;
	}
}