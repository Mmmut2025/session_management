package authentication;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;

public class LoginComposer extends SelectorComposer<Component>{
	@Wire private Textbox tUserName,tPassword;
	
	@Listen("onClick=#formSubmit")
	public void loginUser() {
		if(tUserName.getValue().equals("Harish") && tPassword.getValue().equals("1234")) {
			Executions.getCurrent().getSession().setAttribute("USER", tUserName.getValue());
			Executions.sendRedirect("main.zul");
		}
		else {
			Messagebox.show("invalid details");
		}
	}
}
