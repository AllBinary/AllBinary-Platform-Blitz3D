; jpackage org.allbinary.business.user.modules.configuration
; jclass UserConfigurationDomDocumentMapping extends Object implements DomDocumentMappingInterface
; jfield UserConfigurationDomDocumentMapping userConfigurationInterface
Global UserConfigurationDomDocumentMapping__sinit% = 0
Function UserConfigurationDomDocumentMapping__clinit%()
    If (UserConfigurationDomDocumentMapping__sinit <> 0) Then
        Return 0
    EndIf
    UserConfigurationDomDocumentMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserConfigurationDomDocumentMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserConfigurationDomDocumentMapping__init_1%(this%, p_userConfigurationInterface%)
    Local l_userConfigurationInterface%
    l_userConfigurationInterface = p_userConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfigurationDomDocumentMapping__initFields(this)
    UserConfigurationDomDocumentMapping__uset_userConfigurationInterface(this, l_userConfigurationInterface)
    Return 0
    Return 0
End Function
Function UserConfigurationDomDocumentMapping__new_1%(p_userConfigurationInterface%)
    Local this%
    UserConfigurationDomDocumentMapping__clinit()
    this = jnew(jcid_UserConfigurationDomDocumentMapping, jsize_UserConfigurationDomDocumentMapping)
    UserConfigurationDomDocumentMapping__init_1(this, p_userConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserConfigurationDomDocumentMapping__m_toXmlDoc_0%(this%)
    Local l_document%, l_node%
    l_document = DomDocumentHelper__s_create_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = jm_toXmlNode_1__hO(UserConfigurationView__new_1(UserConfigurationDomDocumentMapping__uget_userConfigurationInterface(this)), l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_document, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_document
    Return 0
    Return 0
End Function
Function UserConfigurationDomDocumentMapping__m_toDomDocumentString_0%(this%)
    Return XmlDocumentHelper__s_toString_1__hO(jm_toXmlDoc_0(this))
    Return 0
    Return 0
End Function

