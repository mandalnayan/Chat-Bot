package com.iispl.controller;

import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventListener;
import org.zkoss.zk.ui.event.EventQueue;
import org.zkoss.zk.ui.event.EventQueues;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Window;

public class EventQueueOnBtn extends SelectorComposer<Window> implements EventListener{

//	Subscribing..
	@Wire Button click;
	
	private boolean flag = true;
	
	@Override
	public void doAfterCompose(Window comp) throws Exception {
		super.doAfterCompose(comp);
		
		EventQueue<Event> EQ = EventQueues.lookup("btn", EventQueues.APPLICATION, true);
		EQ.subscribe(this);
	}
	
	@Override
	public void onEvent(Event e) {
		String btnId = (String) e.getData();
		if(click.getId().equals(btnId)) {
		click.setLabel(flag ? "X" : "O");
		flag = !flag;
		}
	}
	
	@Listen("onClick = #click")
	public void publish(Event e) {
		Button ClickedBtn = (Button) e.getTarget();
		EventQueue<Event> EQ = EventQueues.lookup("btn", EventQueues.APPLICATION, true);
		
		Event newEvent = new Event("btnEvent", null, ClickedBtn.getId());
		
		EQ.publish(newEvent);
	}
	
	
	
}
