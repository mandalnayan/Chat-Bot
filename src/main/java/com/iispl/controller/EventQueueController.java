package com.iispl.controller;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventListener;
import org.zkoss.zk.ui.event.EventQueue;
import org.zkoss.zk.ui.event.EventQueues;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zkmax.ui.select.annotation.Subscribe;
import org.zkoss.zul.Label;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Vbox;
import org.zkoss.zul.Window;

public class EventQueueController extends SelectorComposer<Window> {

	@Wire Vbox chatBox;
	
	@Wire Textbox userName, chatInput;
	
	private static String hostName;
	
	@Subscribe(value = "chat", scope = EventQueues.APPLICATION)
	public void receive(Event e) {	
		String data[] = e.getData().toString().split("@");
		String message = data[0] + " : " + data[1];
		
		Label l = new Label(message);
		l.setParent(chatBox);
	}
	
	
	@Listen ("onClick = #sendBtn")
	public void  post() {
		String chat = chatInput.getValue();
		
		
		EventQueue<Event> EQ = EventQueues.lookup("chat", EventQueues.APPLICATION, true);
		String payload = Sessions.getCurrent().getAttribute("userName").toString() + "@" + chat;
		Event e = new Event("chat", null, payload);
		EQ.publish(e);
		chatInput.setValue("");
	}
	
	@Listen("onClick = #submit") 
	public void submit() {
		//String name = userName.getValue();
		Sessions.getCurrent().setAttribute("userName", userName.getValue());
		
		Executions.sendRedirect("chatBot.zul");
	}
}
