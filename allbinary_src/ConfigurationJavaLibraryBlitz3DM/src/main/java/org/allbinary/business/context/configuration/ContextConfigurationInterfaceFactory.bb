; jpackage org.allbinary.business.context.configuration
; jclass ContextConfigurationInterfaceFactory extends Object
Global ContextConfigurationInterfaceFactory__sinit% = 0
Global ContextConfigurationInterfaceFactory__sv_instance% = 0
Function ContextConfigurationInterfaceFactory__sget_instance%()
    ContextConfigurationInterfaceFactory__clinit()
    Return ContextConfigurationInterfaceFactory__sv_instance
    Return 0
End Function
Function ContextConfigurationInterfaceFactory__sset_instance%(v%)
    ContextConfigurationInterfaceFactory__clinit()
    ContextConfigurationInterfaceFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ContextConfigurationInterfaceFactory__clinit%()
    If (ContextConfigurationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    ContextConfigurationInterfaceFactory__sinit = 1
    Object__clinit()
    ContextConfigurationInterfaceFactory__sv_instance = ContextConfigurationInterfaceFactory__new_0()
    Return 0
    Return 0
End Function
Function ContextConfigurationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ContextConfigurationInterfaceFactory__s_getInstance_0%()
    ContextConfigurationInterfaceFactory__clinit()
    Return ContextConfigurationInterfaceFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ContextConfigurationInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ContextConfigurationInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ContextConfigurationInterfaceFactory__new_0%()
    Local this%
    ContextConfigurationInterfaceFactory__clinit()
    this = jnew(jcid_ContextConfigurationInterfaceFactory, jsize_ContextConfigurationInterfaceFactory)
    ContextConfigurationInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ContextConfigurationInterfaceFactory__m_getInstance_1__pO%(this%, p_document%)
    Local l_document%, l_contextConfigurationData%, l_contextConfigurationNode%
    l_document = p_document
    l_contextConfigurationData = ContextConfigurationData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_contextConfigurationNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(l_contextConfigurationData), jm_getChildNodes_0(l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getContextConfigurationInterface_0(ContextConfigurationView__new_1(l_contextConfigurationNode))
    Return 0
    Return 0
End Function
Function ContextConfigurationInterfaceFactory__m_getInstance_1__pS%(this%, p_contextName%)
    Local l_contextName%, l_abPath%, l_contextConfigurationData%, l_documentString%, l_document%
    l_contextName = p_contextName
    l_abPath = ContextConfigurationPathUtil__s_getAbPath_1__hS(l_contextName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_contextConfigurationData = ContextConfigurationData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_documentString = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(l_contextConfigurationData), jgetf_ENCRYPTED_EXTENSION(l_contextConfigurationData)), l_abPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = DomDocumentHelper__s_create_1__hS(l_documentString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getInstance_1__hO(this, l_document)
    Return 0
    Return 0
End Function

