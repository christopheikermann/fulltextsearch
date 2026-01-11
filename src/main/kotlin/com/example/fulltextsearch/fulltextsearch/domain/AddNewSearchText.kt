package com.example.fulltextsearch.fulltextsearch.domain

import com.example.fulltextsearch.fulltextsearch.model.SearchPiece
import com.example.fulltextsearch.fulltextsearch.model.TextStorage

class AddNewSearchText {
    fun generateSearchPieces(searchLength: Int, searchtext: String): List<String> {
        val combinations = mutableListOf<String>()

        if (searchtext.length < searchLength) {
            return emptyList()
        }

        for (i in 0..searchtext.length - searchLength) {
            combinations.add(searchtext.substring(i, i + searchLength))
        }

        return combinations
    }

    fun saveText(searchText: String): TextStorage {
        val textStorage = TextStorage()
        textStorage.text = searchText

        return textStorage
    }

    fun savePiece(combinations: List<String>, textStorage: TextStorage?): List<SearchPiece> {
        val searchPieces = mutableListOf<SearchPiece>()
        combinations.forEach {
            val searchPiece = SearchPiece()
            searchPiece.textId = textStorage?.id
            searchPiece.piece = it
            searchPieces.add(searchPiece)
        }

        return searchPieces
    }
}