package authentication;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;

public class LogoutComposer extends SelectorComposer<Component>{
	
//	@Override
//	public void doAfterCompose(Component comp) throws Exception {
//		super.doAfterCompose(comp);
//		String sess = (String)Executions.getCurrent().getSession().getAttribute("USER");
//		if(sess == null || sess.equals("")) {
//			Executions.sendRedirect("home.zul");
//		}
//	}
	
	@Listen("onClick=#logoutBtn")
	public void logoutUser() {
		Executions.getCurrent().getSession().removeAttribute("USER");
		Executions.getCurrent().getSession().invalidate();
		Executions.sendRedirect("home.zul");
	}
}
