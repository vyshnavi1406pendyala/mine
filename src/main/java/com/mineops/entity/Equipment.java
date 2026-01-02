package com.mineops.entity;
import java.sql.Date;
import java.time.LocalDate;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name = "equipment")
public class Equipment {
	 @Id
	    private int equipmentId;
	    private int mineId;
	    private String name;
	    private String type;
	    private String status;
	    private LocalDate purchaseDate;

	    public int getEquipmentId() {
	        return equipmentId;
	    }

	    public void setEquipmentId(int equipmentId) {
	        this.equipmentId = equipmentId;
	    }

	    public int getMineId() {
	        return mineId;
	    }

	    public void setMineId(int mineId) {
	        this.mineId = mineId;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getType() {
	        return type;
	    }

	    public void setType(String type) {
	        this.type = type;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public LocalDate getPurchaseDate() {
	        return purchaseDate;
	    }

	    public void setPurchaseDate(LocalDate localDate) {
	        this.purchaseDate = localDate;
	    }
}
