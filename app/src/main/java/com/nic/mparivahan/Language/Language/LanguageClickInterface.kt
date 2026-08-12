package com.nic.mparivahan.Language

interface LanguageClickInterface {
    fun onSelectLanguage(langId : String?, position: Int)
    fun onChooseLanguage(langId : String?, position: Int,language:String,choose:String)

}