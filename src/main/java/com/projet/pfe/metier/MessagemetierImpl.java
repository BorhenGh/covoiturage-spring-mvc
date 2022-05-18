package com.projet.pfe.metier;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.projet.pfe.DAO.IMessageDAO;
import com.projet.pfe.entities.Message;

@Transactional
public class MessagemetierImpl implements IMessagemetier {
  
	
	
	public  IMessageDAO mssDAO;
	


	
	public void setMssDAO(IMessageDAO mssDAO) {
		this.mssDAO = mssDAO;
	}

	

	@Override
	public Message getMessageById(int idMessage) {
		return mssDAO.getMessageById(idMessage);
	}

	@Override
	public void insertMessage(Message message) {
		mssDAO.insertMessage(message);
		
	}

	@Override
	public void deleteMessage(int idMessage) {
		mssDAO.deleteMessage(idMessage);
		
	}

	@Override
	public List<Message> envoyerMesssage(int idMessage) {
		// TODO Auto-generated method stub
		return mssDAO.envoyerMesssage(idMessage);
	}

	@Override
	public List<Message> getAllMessage() {
		
		return mssDAO.getAllMessage();
	}

}
