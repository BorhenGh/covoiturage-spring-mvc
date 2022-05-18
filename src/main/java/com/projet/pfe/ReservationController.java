package com.projet.pfe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.projet.pfe.DAO.IReservationDAO;
import com.projet.pfe.metier.IReservationmetier;

@Controller
public class ReservationController {
	@Autowired
	IReservationmetier remetier;

}
