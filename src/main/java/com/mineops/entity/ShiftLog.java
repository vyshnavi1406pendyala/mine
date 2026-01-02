package com.mineops.entity;
import java.sql.Date;
import java.time.LocalDate;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "shift_log")
public class ShiftLog {
	 @Id
	    private int shiftId;
	    private int mineId;
	    private  shiftLocalDate;
	    private String shiftType;
	    private int supervisorId;
		private LocalDate shiftDate;

	    public int getShiftId() {
	        return shiftId;
	    }

	    public void setShiftId(int shiftId) {
	        this.shiftId = shiftId;
	    }

	    public int getMineId() {
	        return mineId;
	    }

	    public void setMineId(int mineId) {
	        this.mineId = mineId;
	    }

	    public LocalDate getShiftDate() {
	        return shiftDate;
	    }

	    public void setShiftDate(LocalDate localDate) {
	        this.shiftDate = localDate;
	    }

	    public String getShiftType() {
	        return shiftType;
	    }

	    public void setShiftType(String shiftType) {
	        this.shiftType = shiftType;
	    }

	    public int getSupervisorId() {
	        return supervisorId;
	    }

	    public void setSupervisorId(int supervisorId) {
	        this.supervisorId = supervisorId;
	    }

}
