package authentication;

import java.util.Map;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Page;
import org.zkoss.zk.ui.util.Initiator;

public class UserAuthentication implements Initiator{

	@Override
	public void doInit(Page arg0, Map<String, Object> arg1) throws Exception {
		String sess = (String)Executions.getCurrent().getSession().getAttribute("USER");
		if(sess == null || sess.equals("")) {
			Executions.sendRedirect("home.zul");
		}
	}
}
