; jpackage org.allbinary.logic.visual.transform.data
; jclass TransformHttpRequestDocumentFactory extends Object
Global TransformHttpRequestDocumentFactory__sinit% = 0
Function TransformHttpRequestDocumentFactory__clinit%()
    If (TransformHttpRequestDocumentFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformHttpRequestDocumentFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformHttpRequestDocumentFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformHttpRequestDocumentFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformHttpRequestDocumentFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformHttpRequestDocumentFactory__new_0%()
    Local this%
    TransformHttpRequestDocumentFactory__clinit()
    this = jnew(jcid_TransformHttpRequestDocumentFactory, jsize_TransformHttpRequestDocumentFactory)
    TransformHttpRequestDocumentFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformHttpRequestDocumentFactory__s_getInstance_2__pOO%(p_pageContext%, p_weblisketSession%)
    Local l_pageContext%, l_weblisketSession%
    TransformHttpRequestDocumentFactory__clinit()
    l_pageContext = p_pageContext
    l_weblisketSession = p_weblisketSession
    Return TransformHttpRequestDocument__new_2(l_pageContext, l_weblisketSession)
    Return 0
    Return 0
End Function

