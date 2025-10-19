import java.util.Iterator;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

public class DataSelect {
	JdbcTemplate jt;

	public void setJt(JdbcTemplate jt) {
		this.jt = jt;
	}

	public void LoadAll() {
		List l = jt.queryForList("select * from countries");
		Iterator itr = l.iterator();
		while (itr.hasNext()) {
			Object object = itr.next();
			System.out.println(object.toString());

		}

	}

}
