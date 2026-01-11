package com.example.fulltextsearch.fulltextsearch.controller

import com.example.fulltextsearch.fulltextsearch.domain.AddNewSearchText
import com.example.fulltextsearch.fulltextsearch.model.TextStorage
import com.example.fulltextsearch.fulltextsearch.repository.SearchPieceRepository
import com.example.fulltextsearch.fulltextsearch.repository.TextStorageRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("fulltext")
class FullTextRestController {
    @Autowired
    private val textStorageRepository: TextStorageRepository? = null

    @Autowired
    private val searchPieceRepository: SearchPieceRepository? = null

    @PostMapping("/add")
    fun addText(@RequestBody request: SearchRequest): String? {
        val addNewSearchText = AddNewSearchText()
        var textStorage: TextStorage = addNewSearchText.saveText(request.searchText)
        textStorage = textStorageRepository?.save(textStorage)!!

        val combinations = addNewSearchText.generateSearchPieces(request.searchLength.toInt(), request.searchText)
        val searchPieces = addNewSearchText.savePiece(combinations, textStorage)
        searchPieceRepository?.saveAll(searchPieces)

        return "${request.searchText} wurde ${combinations.size } Kombinationen mit der Länge ${request.searchLength} hinzugefügt"
    }

    @GetMapping("/search/{searchText}", produces = ["application/json"])
    fun searchText(@PathVariable searchText: String): List<TextStorage> {

        val searchPieceLength = 5

        val searchPieces = searchText.chunked(searchPieceLength)

        var filteredSearchPieces = mutableListOf<String>()
        filteredSearchPieces = searchPieces.filter { it.length == searchPieceLength } as MutableList<String>
        filteredSearchPieces.add(searchText.substring(searchText.length-searchPieceLength))

        val textIdCountProjections = searchPieceRepository?.findTextIdPerPieces(
                filteredSearchPieces,
        filteredSearchPieces.size
        )


        val textStorages = mutableListOf<TextStorage>()

        textIdCountProjections?.forEach {
            val textStorage = textStorageRepository!!.findById(it.getTextId())
            if (textStorage.isPresent) {
                textStorages.add(textStorage.get())
            }
        }

        return textStorages
    }
}

data class SearchRequest(
    val searchLength: String,
    val searchText: String
)