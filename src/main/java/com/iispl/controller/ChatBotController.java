package com.iispl.controller;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Label;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Vbox;
import org.zkoss.zul.Window;


public class ChatBotController extends SelectorComposer<Window>{

	@Wire Vbox chatBox;
	
	@Wire Textbox chatInput;
	
	private static String hostName = "";
	@Override
	public void doAfterCompose(Window comp) throws Exception {
		// TODO Auto-generated method stub
		super.doAfterCompose(comp);
	}
	
	@Listen ("onClick = #sendBtn")
	public void  sendMessage(){

	//	String hostname = InetAddress.getLocalHost().getHostName();
		
//		String chat = chatInput.getValue();
//		String userName = (String) Sessions.getCurrent().getAttribute("userName");
//		String message = userName + " : " + chat;
//		Label label = new Label(message);
//		
//	//chatBox.appendChild(label);
//	label.setParent(chatBox);
	}
	
}
