package com.example.fulltextsearch.fulltextsearch.repository


import com.example.fulltextsearch.fulltextsearch.model.TextStorage
import org.springframework.data.repository.CrudRepository



interface TextStorageRepository : CrudRepository<TextStorage, Int>