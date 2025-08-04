package nceh.ops;

public class Order {
	private int ordId;
	private String OrdDate;
	private int ordOty;
	private int prdId;

	public Order(int ordId, String ordDate, int ordOty, int prdId) {
		super();
		this.ordId = ordId;
		OrdDate = ordDate;
		this.ordOty = ordOty;
		this.prdId = prdId;
	}

	@Override
	public String toString() {
		return "Order [ordId=" + ordId + ", OrdDate=" + OrdDate + ", ordOty=" + ordOty + ", prdId=" + prdId + "]";
	}

	public int getOrdId() {
		return ordId;
	}

	public void setOrdId(int ordId) {
		this.ordId = ordId;
	}

	public String getOrdDate() {
		return OrdDate;
	}

	public void setOrdDate(String ordDate) {
		OrdDate = ordDate;
	}

	public int getOrdOty() {
		return ordOty;
	}

	public void setOrdOty(int ordOty) {
		this.ordOty = ordOty;
	}

	public int getPrdId() {
		return prdId;
	}

	public void setPrdId(int prdId) {
		this.prdId = prdId;
	}



}
