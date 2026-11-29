; jpackage org.allbinary.business.user.modules.configuration
; jclass UserConfigurationInterfaceFactory extends Object
Global UserConfigurationInterfaceFactory__sinit% = 0
Global UserConfigurationInterfaceFactory__sv_configurationName% = 0
Function UserConfigurationInterfaceFactory__sget_configurationName%()
    UserConfigurationInterfaceFactory__clinit()
    Return UserConfigurationInterfaceFactory__sv_configurationName
    Return 0
End Function
Function UserConfigurationInterfaceFactory__sset_configurationName%(v%)
    UserConfigurationInterfaceFactory__clinit()
    UserConfigurationInterfaceFactory__sv_configurationName = v
    Return v
    Return 0
End Function
Function UserConfigurationInterfaceFactory__clinit%()
    If (UserConfigurationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    UserConfigurationInterfaceFactory__sinit = 1
    Object__clinit()
    UserConfigurationInterfaceFactory__sv_configurationName = jr_str(jls_49036af8f50a9e4c)
    Return 0
    Return 0
End Function
Function UserConfigurationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserConfigurationInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfigurationInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function UserConfigurationInterfaceFactory__new_0%()
    Local this%
    UserConfigurationInterfaceFactory__clinit()
    this = jnew(jcid_UserConfigurationInterfaceFactory, jsize_UserConfigurationInterfaceFactory)
    UserConfigurationInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserConfigurationInterfaceFactory__s_getInstance_1__pO%(p_document%)
    Local l_document%, l_configurationNode%
    UserConfigurationInterfaceFactory__clinit()
    l_document = p_document
    l_configurationNode = DomSearchHelper__s_getNode_2__hSU(UserConfigurationData__sget_NAME(), jm_getChildNodes_0(l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getUserConfigurationInterface_0(UserConfigurationView__new_1(l_configurationNode))
    Return 0
    Return 0
End Function
Function UserConfigurationInterfaceFactory__s_getInstance_1__pO%(p_userRole%)
    Local l_userRole%, l_abPath%, l_documentString%, l_document%
    UserConfigurationInterfaceFactory__clinit()
    l_userRole = p_userRole
    l_abPath = AbPath__new_2(jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_USERCONFIGURATIONPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())), jr_concat(jr_concat(jr_concat(UserConfigurationInterfaceFactory__sget_configurationName(), jm_toString_0(l_userRole)), jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0())), UserConfigurationData__sget_UNCRYPTED_EXTENSION()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_documentString = jm_get_1__hO(CryptFileReader__new_2(UserConfigurationData__sget_UNCRYPTED_EXTENSION(), UserConfigurationData__sget_ENCRYPTED_EXTENSION()), l_abPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = DomDocumentHelper__s_create_1__hS(l_documentString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return UserConfigurationInterfaceFactory__s_getInstance_1__hO(l_document)
    Return 0
    Return 0
End Function
Function UserConfigurationInterfaceFactory__s_getInstance_0%()
    UserConfigurationInterfaceFactory__clinit()
    Return UserConfiguration__new_0()
    Return 0
    Return 0
End Function
; jstr jls_49036af8f50a9e4c "DefaultUserConfiguration"

