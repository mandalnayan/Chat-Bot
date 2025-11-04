package com.iispl.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import org.zkoss.util.media.Media;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.event.UploadEvent;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zk.ui.util.Clients;
import org.zkoss.zul.Button;
import org.zkoss.zul.Fileupload;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Window;

public class ControllerComposer extends SelectorComposer<Window> {

	@Wire
	Button b1;

	@Wire
	Fileupload fimage;

	@Override
	public void doAfterCompose(Window comp) throws Exception {
		super.doAfterCompose(comp);

		b1.setLabel("newB1");

		Button b2 = (Button) b1.getFellow("b2");
		b2.setLabel("newB2");

		Button b3 = (Button) b1.getFellow("b3");
		b3.setLabel("newB3");

		// Fetching Fellow window
		Window w2 = (Window) b1.getFellow("W2");
		w2.setWidth("400px");
		Button b4 = (Button) w2.getFellow("b1");

		w2.setStyle("background-color: pink;");
		b4.setLabel("newButtonB4");
		Button b5 = (Button) w2.getFellow("b2");
		b5.setLabel("newButtonB5");
		Button b6 = (Button) w2.getFellow("b3");
		b6.setLabel("newButtonB6");
	}

	// ⚙️ Listen for the upload event
	@Listen("onUpload = #fimage")
	public void uploadImage(UploadEvent event) {
		Media media = event.getMedia();

		if (media != null && media.isBinary()) {
			String saveDir = "/home/iispl/eclipse-workspace/Tranning/zk-idspace/src/main/webapp/image/";

//		Fetching the file path
//			String dir = Executions.getCurrent().getDesktop().getWebApp().getRealPath("/image/");
		
			String name = media.getName();

			File file = new File(saveDir, name);
;
			try (InputStream input = media.getStreamData();) {
				
				FileOutputStream out = new FileOutputStream(file);
				
				input.transferTo(out);
				
				alert("Image uploaded " + file.exists());
				
			} catch (IOException e) {
				Clients.showNotification(e.getMessage());
				e.printStackTrace();
			}
		}
	}

}
