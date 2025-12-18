package com.example.thread.Connections.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.example.thread.User.model.User;

@Entity
@Table(name = "connections")
public class Connections {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "connection_to")
    private User connection;

    @ManyToOne
    @JoinColumn(name = "connector")
    private User connector;

    public Connections() {
        super();
    }

    public Connections(User connector, User connection) {
        super();
        this.connector = connector;
        this.connection = connection;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getConnector() {
        return connector;
    }

    public void setConnector(User connector) {
        this.connector = connector;
    }

    public User getConnection() {
        return connection;
    }

    public void setConnection(User connection) {
        this.connection = connection;
    }

}
