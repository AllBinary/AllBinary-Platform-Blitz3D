; jpackage org.allbinary.business.user
; jclass UserDomNode extends Object implements DomNodeInterface
; jfield UserDomNode dataMappingInterface
Global UserDomNode__sinit% = 0
Function UserDomNode__clinit%()
    If (UserDomNode__sinit <> 0) Then
        Return 0
    EndIf
    UserDomNode__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserDomNode__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserDomNode__init_1%(this%, p_dataMappingInterface%)
    Local l_dataMappingInterface%
    l_dataMappingInterface = p_dataMappingInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserDomNode__initFields(this)
    UserDomNode__uset_dataMappingInterface(this, l_dataMappingInterface)
    Return 0
    Return 0
End Function
Function UserDomNode__new_1%(p_dataMappingInterface%)
    Local this%
    UserDomNode__clinit()
    this = jnew(jcid_UserDomNode, jsize_UserDomNode)
    UserDomNode__init_1(this, p_dataMappingInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserDomNode__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_EMPTY_STRING%, l_hashMap%
    l_document = p_document
    l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_toHashMap_0(UserDomNode__uget_dataMappingInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()), l_EMPTY_STRING)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_ENCRYPTION(EntryData__s_getInstance_0()), l_EMPTY_STRING)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, UserData__sget_PASSWORD(), l_EMPTY_STRING)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, UserData__sget_NAME(), l_hashMap)
    Return 0
    Return 0
End Function
Function UserDomNode__m_toXmlDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function UserDomNode__m_view_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

