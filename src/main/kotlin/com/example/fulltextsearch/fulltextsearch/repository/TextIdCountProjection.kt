package com.example.fulltextsearch.fulltextsearch.repository

interface TextIdCountProjection {
    fun getTextId(): Int
    fun getCount(): Int
}