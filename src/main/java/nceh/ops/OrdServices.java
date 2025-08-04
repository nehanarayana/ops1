package nceh.ops;

import java.sql.SQLException;

public interface OrdServices {
	void ordadd() throws ClassNotFoundException, SQLException;
	Order ordsearch(int ordId);
	
	void display();
void deleteord(int ordId);
}
