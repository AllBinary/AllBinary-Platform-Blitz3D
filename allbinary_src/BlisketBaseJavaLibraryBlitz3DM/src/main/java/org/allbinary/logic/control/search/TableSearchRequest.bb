; jpackage org.allbinary.logic.control.search
; jclass TableSearchRequest extends Object
; jfield TableSearchRequest xslFile pageName contentType keywords searchParams
Global TableSearchRequest__sinit% = 0
Function TableSearchRequest__clinit%()
    If (TableSearchRequest__sinit <> 0) Then
        Return 0
    EndIf
    TableSearchRequest__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TableSearchRequest__initFields%(this%)
    Return 0
    Return 0
End Function
Function TableSearchRequest__init_4%(this%, p_keywords%, p_searchParams%, p_xslFile%, p_contentType%)
    Local l_keywords%, l_searchParams%, l_xslFile%, l_contentType%
    l_keywords = p_keywords
    l_searchParams = p_searchParams
    l_xslFile = p_xslFile
    l_contentType = p_contentType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TableSearchRequest__initFields(this)
    TableSearchRequest__uset_keywords(this, l_keywords)
    TableSearchRequest__uset_searchParams(this, l_searchParams)
    TableSearchRequest__uset_xslFile(this, l_xslFile)
    TableSearchRequest__uset_pageName(this, TableSearchRequest__uget_pageName(this))
    TableSearchRequest__uset_contentType(this, l_contentType)
    Return 0
    Return 0
End Function
Function TableSearchRequest__new_4%(p_keywords%, p_searchParams%, p_xslFile%, p_contentType%)
    Local this%
    TableSearchRequest__clinit()
    this = jnew(jcid_TableSearchRequest, jsize_TableSearchRequest)
    TableSearchRequest__init_4(this, p_keywords, p_searchParams, p_xslFile, p_contentType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TableSearchRequest__m_setKeywords_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TableSearchRequest__uset_keywords(this, l_value)
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_setParams_1__pO%(this%, p_searchParams%)
    Local l_searchParams%
    l_searchParams = p_searchParams
    TableSearchRequest__uset_searchParams(this, l_searchParams)
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_setXslFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TableSearchRequest__uset_xslFile(this, l_value)
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_setFileBaseName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TableSearchRequest__uset_pageName(this, l_value)
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_setContentType_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    TableSearchRequest__uset_contentType(this, l_value)
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_getKeywords_0%(this%)
    Return TableSearchRequest__uget_keywords(this)
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_getParams_0%(this%)
    Return TableSearchRequest__uget_searchParams(this)
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_getXslFile_0%(this%)
    Local l_path%
    l_path = jr_concat(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), TableSearchRequest__uget_xslFile(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_path
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_getFileBaseName_0%(this%)
    Return TableSearchRequest__uget_pageName(this)
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_getContentType_0%(this%)
    Return TableSearchRequest__uget_contentType(this)
    Return 0
    Return 0
End Function
Function TableSearchRequest__m_getFileBaseNameNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, SearchData__sget_FILENAME(), jm_getFileBaseName_0(this))
    Return 0
    Return 0
End Function

