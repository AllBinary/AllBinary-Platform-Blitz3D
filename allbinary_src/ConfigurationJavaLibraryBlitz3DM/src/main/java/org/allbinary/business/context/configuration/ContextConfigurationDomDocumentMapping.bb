; jpackage org.allbinary.business.context.configuration
; jclass ContextConfigurationDomDocumentMapping extends Object implements DomDocumentMappingInterface
; jfield ContextConfigurationDomDocumentMapping contextConfigurationInterface
Global ContextConfigurationDomDocumentMapping__sinit% = 0
Function ContextConfigurationDomDocumentMapping__clinit%()
    If (ContextConfigurationDomDocumentMapping__sinit <> 0) Then
        Return 0
    EndIf
    ContextConfigurationDomDocumentMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ContextConfigurationDomDocumentMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function ContextConfigurationDomDocumentMapping__init_1%(this%, p_contextConfigurationInterface%)
    Local l_contextConfigurationInterface%
    l_contextConfigurationInterface = p_contextConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfigurationDomDocumentMapping__initFields(this)
    ContextConfigurationDomDocumentMapping__uset_contextConfigurationInterface(this, l_contextConfigurationInterface)
    Return 0
    Return 0
End Function
Function ContextConfigurationDomDocumentMapping__new_1%(p_contextConfigurationInterface%)
    Local this%
    ContextConfigurationDomDocumentMapping__clinit()
    this = jnew(jcid_ContextConfigurationDomDocumentMapping, jsize_ContextConfigurationDomDocumentMapping)
    ContextConfigurationDomDocumentMapping__init_1(this, p_contextConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ContextConfigurationDomDocumentMapping__m_toXmlDoc_0%(this%)
    Local l_document%, l_node%
    l_document = DomDocumentHelper__s_create_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = jm_toXmlNode_1__hO(ContextConfigurationView__new_1(ContextConfigurationDomDocumentMapping__uget_contextConfigurationInterface(this)), l_document)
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
Function ContextConfigurationDomDocumentMapping__m_toDomDocumentString_0%(this%)
    Return XmlDocumentHelper__s_toString_1__hO(jm_toXmlDoc_0(this))
    Return 0
    Return 0
End Function

