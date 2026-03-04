package com.example.demo.base.common.dto

import java.io.Serializable


class CacheDto: Serializable {
    var key: String = ""
    var value: String = ""
    var createdOn: String = ""

    override fun toString(): String {
        return "CacheDto(" +
                "key='$key', " +
                "value='$value', " +
                "createdOn='$createdOn'" +
                ")"
    }
}