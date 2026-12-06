package BookMyShow.Models;

import BookMyShow.Constants.SeatStatus;
import BookMyShow.Constants.SeatType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Seat extends BaseModel{
    @Column(name = "seat_row")
    private int row;
    @Column(name = "seat_col")
    private int col;
    private String seatNo;
    private SeatType seatType;
    private SeatStatus seatStatus;

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

    public SeatStatus getSeatStatus() {
        return seatStatus;
    }

    public void setSeatStatus(SeatStatus seatStatus) {
        this.seatStatus = seatStatus;
    }
}
