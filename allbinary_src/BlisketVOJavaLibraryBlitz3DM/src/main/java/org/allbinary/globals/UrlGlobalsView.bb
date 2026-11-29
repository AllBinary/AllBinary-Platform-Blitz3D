; jpackage org.allbinary.globals
; jclass UrlGlobalsView extends Object implements DomNodeInterface
Global UrlGlobalsView__sinit% = 0
Function UrlGlobalsView__clinit%()
    If (UrlGlobalsView__sinit <> 0) Then
        Return 0
    EndIf
    UrlGlobalsView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UrlGlobalsView__initFields%(this%)
    Return 0
    Return 0
End Function
Function UrlGlobalsView__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UrlGlobalsView__initFields(this)
    Return 0
    Return 0
End Function
Function UrlGlobalsView__new_0%()
    Local this%
    UrlGlobalsView__clinit()
    this = jnew(jcid_UrlGlobalsView, jsize_UrlGlobalsView)
    UrlGlobalsView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UrlGlobalsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_node%
    l_document = p_document
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, UrlGlobalsData__sget_WEBAPPPATH(), jm_getWebappPath_0(UrlGlobalsView__uget_URLGLOBALS(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, UrlGlobalsData__sget_NAME(), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

