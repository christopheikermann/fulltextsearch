package com.example.fulltextsearch.fulltextsearch.repository


import com.example.fulltextsearch.fulltextsearch.model.SearchPiece
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository


interface SearchPieceRepository : CrudRepository<SearchPiece, Int> {
    fun findByPiece(piece: String?): MutableList<SearchPiece?>?

    @Query(
        """
        SELECT s.textId AS textId, COUNT(s) AS count
        FROM SearchPiece s
        WHERE s.piece IN :pieces
        GROUP BY s.textId
        HAVING COUNT(s) >= :minCount
        """
    )
    fun findTextIdPerPieces(
        pieces: List<String>,
        minCount: Int = 1
    ): List<TextIdCountProjection>
}