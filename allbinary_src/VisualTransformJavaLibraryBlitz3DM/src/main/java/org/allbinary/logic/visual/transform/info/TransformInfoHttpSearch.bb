; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoHttpSearch extends TransformInfoHttp
Global TransformInfoHttpSearch__sinit% = 0
Function TransformInfoHttpSearch__clinit%()
    If (TransformInfoHttpSearch__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpSearch__sinit = 1
    TransformInfoHttp__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoHttpSearch__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoHttpSearch__init_1%(this%, p_searchRequest%)
    Local l_searchRequest%, l_dataFileName%
    l_searchRequest = p_searchRequest
    TransformInfoHttp__init_2(this, jm_getPropertiesHashMap_0(l_searchRequest), jm_getPageContext_0(l_searchRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoHttpSearch__initFields(this)
    If (jm_getName_0(jm_getStoreFront_0(l_searchRequest)) <> 0) Then
        jm_setStoreName_1__hS(this, jm_getName_0(jm_getStoreFront_0(l_searchRequest)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setStoreName_1__hS(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_dataFileName = jm_getXslFile_0(l_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTemplateFile_1__hS(this, l_dataFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoHttpSearch__new_1%(p_searchRequest%)
    Local this%
    TransformInfoHttpSearch__clinit()
    this = jnew(jcid_TransformInfoHttpSearch, jsize_TransformInfoHttpSearch)
    TransformInfoHttpSearch__init_1(this, p_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoHttpSearch__m_getPath_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getMainPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getStoreName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function TransformInfoHttpSearch__m_getTemplateFilePath_0%(this%)
    Return AbPath__new_2(jm_getPath_0(this), jm_getTemplateFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttpSearch__m_getObjectConfigFilePath_0%(this%)
    Return AbPath__new_2(jm_getPath_0(this), jm_getObjectConfigFile_0(this))
    Return 0
    Return 0
End Function
Function TransformInfoHttpSearch__m_getDataFilePath_0%(this%)
    Return AbPath__new_2(jm_getPath_0(this), jm_getDataFile_0(this))
    Return 0
    Return 0
End Function

