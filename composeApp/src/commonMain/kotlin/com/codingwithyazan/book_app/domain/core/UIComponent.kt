package com.codingwithyazan.book_app.domain.core

import com.codingwithyazan.book_app.domain.model.Alert


sealed class UIComponent {

    data class Toast(
        val alert: Alert
    ): UIComponent()

    data class Dialog(
        val alert:Alert
    ): UIComponent()


    data class ToastSimple(
        val title:String,
    ): UIComponent()

    data class DialogSimple(
        val title:String,
        val description:String
    ): UIComponent()


    data class None(
        val message:String,
    ): UIComponent()



}