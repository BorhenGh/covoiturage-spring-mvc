package com.projet.pfe.DAO;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import java.util.List;

import com.projet.pfe.entities.Message;

public class MessageDAOImpl implements IMessageDAO {

	@PersistenceContext
	private EntityManager em;
	
	
	@Override
	public Message getMessageById(int idMessage) {
	Message m = em.find(Message.class, idMessage);
		return m;
	}

	@Override
	public void insertMessage(Message message) {
	em.persist(message);
		
	}

	@Override
	public void deleteMessage(int idMessage) {
	em.remove(em.find(Message.class, idMessage));
		
	}

	@Override
	public List<Message> envoyerMesssage(int idMessage) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Message> getAllMessage() {
		String sql =" Select m From Message m ";
		

		Query req = em.createQuery(sql);
      return  req.getResultList();
	
	}

}
