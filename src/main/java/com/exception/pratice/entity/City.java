package com.exception.pratice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "city")
public class City {


        @Id
        private Integer id;

        private String name;

        @ManyToOne
        @JoinColumn(name = "state_id")
        private State state;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }
    }
