package com.projet.pfe.DAO;

import java.util.List;

import com.projet.pfe.entities.Message;

public interface IMessageDAO {
	public Message getMessageById(int idMessage);
	public void insertMessage(Message message);
	public void deleteMessage(int idMessage);
	public List<Message> envoyerMesssage(int idMessage);
	public List<Message> getAllMessage();

}
