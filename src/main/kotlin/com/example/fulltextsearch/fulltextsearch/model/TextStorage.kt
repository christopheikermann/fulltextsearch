package com.example.fulltextsearch.fulltextsearch.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity // This tells Hibernate to make a table out of this class
class TextStorage {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: Int? = null

    var text: String? = null
}