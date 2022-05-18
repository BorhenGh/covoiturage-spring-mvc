package com.projet.pfe.metier;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.projet.pfe.DAO.IAvisDAO;
import com.projet.pfe.entities.Avis;
@Transactional
public class AvismetierImpl implements IAvismetier {
	IAvisDAO avisdao;
	
	
	
	
	
	public void setAvisdao(IAvisDAO avisdao) {
		this.avisdao = avisdao;
	}

	@Override
	public Avis getAvisById(int idAvis) {
		avisdao.getAvisById(idAvis);
		return null;
	}

	@Override
	public void insertAvis(Avis a) {
		avisdao.insertAvis(a);
		
	}

	@Override
	public void updateAvis(Avis a) {
		avisdao.updateAvis(a);
		
	}

	@Override
	public void deleteAvis(int idAvis) {
		avisdao.deleteAvis(idAvis);
		
	}

	@Override
	public List<Avis> getAllAvis() {
		return avisdao.getAllAvis();
		
	}

}
