; jpackage org.allbinary.logic.visual.transform.data
; jclass TransformStoreDocumentFactory extends Object
Global TransformStoreDocumentFactory__sinit% = 0
Function TransformStoreDocumentFactory__clinit%()
    If (TransformStoreDocumentFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformStoreDocumentFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformStoreDocumentFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformStoreDocumentFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformStoreDocumentFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformStoreDocumentFactory__new_0%()
    Local this%
    TransformStoreDocumentFactory__clinit()
    this = jnew(jcid_TransformStoreDocumentFactory, jsize_TransformStoreDocumentFactory)
    TransformStoreDocumentFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformStoreDocumentFactory__s_getInstance_2__pOO%(p_pageContext%, p_weblisketSession%)
    Local l_pageContext%, l_weblisketSession%
    TransformStoreDocumentFactory__clinit()
    l_pageContext = p_pageContext
    l_weblisketSession = p_weblisketSession
    Return TransformStoreDocument__new_2(l_pageContext, l_weblisketSession)
    Return 0
    Return 0
End Function
Function TransformStoreDocumentFactory__s_getInstance_1__pO%(p_searchRequest%)
    Local l_searchRequest%
    TransformStoreDocumentFactory__clinit()
    l_searchRequest = p_searchRequest
    Return TransformStoreDocument__new_1(l_searchRequest)
    Return 0
    Return 0
End Function

