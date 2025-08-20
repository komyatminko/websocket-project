package com.startinpoint.proj.websocket.server;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import com.startinpoint.proj.websocket.model.Employee;

import jakarta.websocket.server.ServerEndpoint;

@ServerEndpoint("/list")
public class EmployeeServer extends TextWebSocketHandler {
	
	private static Set<WebSocketSession> sessions = Collections.synchronizedSet(new LinkedHashSet<>());
	private Set<Employee> emps = Collections.synchronizedSet(new LinkedHashSet<>());
//	private Employee currentEmp = null;
	private String currentUsername = null;
	
	@Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        
        Employee emp = (Employee) session.getAttributes().get("employee");
        emps.add(emp);
        Optional<Employee> data  = emps.stream().findFirst();
        if(data.isPresent()) {
        		Employee firstUser = data.get();
        		currentUsername = firstUser.getName();
        		System.out.println("first user name : " + currentUsername);
        		if (sessions.size() > 1) {
        			session.sendMessage(new TextMessage(currentUsername + " is already accessing the list!"));
        		}
        }
		
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        // handle messages from client
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws IOException {
        sessions.remove(session);
        
		synchronized (emps) {
			emps.removeIf(emp -> emp.getName() == currentUsername);
			System.out.println("list size after remove " + emps.size());
			Optional<Employee> data  = emps.stream().findFirst();
	        if(data.isPresent()) {
	        		Employee firstUser = data.get();
	        		currentUsername = firstUser.getName();
	        		System.out.println("current usename after remove " + currentUsername);
	        }
			synchronized (sessions) {
				if (!sessions.isEmpty()) {
					WebSocketSession nextSession = sessions.iterator().next();
					nextSession.sendMessage(new TextMessage("You can access the list now!"));
					for(WebSocketSession s: sessions) {
						if(!s.equals(nextSession)) {
							s.sendMessage(new TextMessage(currentUsername + " is already accessing the list!"));
						}
					}
				}
			}
		}
    }
}
