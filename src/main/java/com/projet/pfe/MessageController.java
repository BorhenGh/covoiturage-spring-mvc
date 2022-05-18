package com.projet.pfe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.projet.pfe.metier.IMessagemetier;

@Controller
public class MessageController {
	@Autowired
	public IMessagemetier mesmetier;

}
