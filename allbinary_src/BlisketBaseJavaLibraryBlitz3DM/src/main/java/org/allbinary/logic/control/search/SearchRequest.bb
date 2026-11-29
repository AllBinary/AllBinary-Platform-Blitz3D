; jpackage org.allbinary.logic.control.search
; jclass SearchRequest extends AbContext
; jfield SearchRequest xslFile pageName contentType searchParams storeFront
Global SearchRequest__sinit% = 0
Function SearchRequest__clinit%()
    If (SearchRequest__sinit <> 0) Then
        Return 0
    EndIf
    SearchRequest__sinit = 1
    AbContext__clinit()
    Return 0
    Return 0
End Function
Function SearchRequest__initFields%(this%)
    Return 0
    Return 0
End Function
Function SearchRequest__init_6%(this%, p_storeFront%, p_searchParams%, p_xslFile%, p_contentType%, p_propertiesHashMap%, p_pageContext%)
    Local l_storeFront%, l_searchParams%, l_xslFile%, l_contentType%, l_propertiesHashMap%, l_pageContext%
    l_storeFront = p_storeFront
    l_searchParams = p_searchParams
    l_xslFile = p_xslFile
    l_contentType = p_contentType
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    AbContext__init_2(this, l_propertiesHashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SearchRequest__initFields(this)
    SearchRequest__uset_storeFront(this, l_storeFront)
    SearchRequest__uset_searchParams(this, l_searchParams)
    SearchRequest__uset_xslFile(this, l_xslFile)
    SearchRequest__uset_pageName(this, SearchRequest__uget_pageName(this))
    SearchRequest__uset_contentType(this, l_contentType)
    Return 0
    Return 0
End Function
Function SearchRequest__new_6%(p_storeFront%, p_searchParams%, p_xslFile%, p_contentType%, p_propertiesHashMap%, p_pageContext%)
    Local this%
    SearchRequest__clinit()
    this = jnew(jcid_SearchRequest, jsize_SearchRequest)
    SearchRequest__init_6(this, p_storeFront, p_searchParams, p_xslFile, p_contentType, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SearchRequest__m_setStoreFront_1__pO%(this%, p_storeFront%)
    Local l_storeFront%
    l_storeFront = p_storeFront
    SearchRequest__uset_storeFront(this, l_storeFront)
    Return 0
    Return 0
End Function
Function SearchRequest__m_setParams_1__pO%(this%, p_searchParams%)
    Local l_searchParams%
    l_searchParams = p_searchParams
    SearchRequest__uset_searchParams(this, l_searchParams)
    Return 0
    Return 0
End Function
Function SearchRequest__m_setXslFile_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    SearchRequest__uset_xslFile(this, l_value)
    Return 0
    Return 0
End Function
Function SearchRequest__m_setFileBaseName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    SearchRequest__uset_pageName(this, l_value)
    Return 0
    Return 0
End Function
Function SearchRequest__m_setContentType_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    SearchRequest__uset_contentType(this, l_value)
    Return 0
    Return 0
End Function
Function SearchRequest__m_getStoreFront_0%(this%)
    Return SearchRequest__uget_storeFront(this)
    Return 0
    Return 0
End Function
Function SearchRequest__m_getParams_0%(this%)
    Return SearchRequest__uget_searchParams(this)
    Return 0
    Return 0
End Function
Function SearchRequest__m_getXslFile_0%(this%)
    Return SearchRequest__uget_xslFile(this)
    Return 0
    Return 0
End Function
Function SearchRequest__m_getFileBaseName_0%(this%)
    Return SearchRequest__uget_pageName(this)
    Return 0
    Return 0
End Function
Function SearchRequest__m_getContentType_0%(this%)
    Return SearchRequest__uget_contentType(this)
    Return 0
    Return 0
End Function
Function SearchRequest__m_getFileBaseNameNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, SearchData__sget_FILENAME(), jm_getFileBaseName_0(this))
    Return 0
    Return 0
End Function

