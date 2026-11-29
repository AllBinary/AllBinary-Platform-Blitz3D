; jpackage org.allbinary.input.automation.configuration
; jclass InputAutomationConfiguration extends Object
; jfield InputAutomationConfiguration logUtil installed inputAutomationModuleConfigurationList
Global InputAutomationConfiguration__sinit% = 0
Global InputAutomationConfiguration__sv_FILENAME% = 0
Function InputAutomationConfiguration__sget_FILENAME%()
    InputAutomationConfiguration__clinit()
    Return InputAutomationConfiguration__sv_FILENAME
    Return 0
End Function
Function InputAutomationConfiguration__sset_FILENAME%(v%)
    InputAutomationConfiguration__clinit()
    InputAutomationConfiguration__sv_FILENAME = v
    Return v
    Return 0
End Function
Function InputAutomationConfiguration__clinit%()
    If (InputAutomationConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationConfiguration__sinit = 1
    Object__clinit()
    InputAutomationConfiguration__sv_FILENAME = jr_str(jls_b5ad4f96fdf898ba)
    Return 0
    Return 0
End Function
Function InputAutomationConfiguration__initFields%(this%)
    InputAutomationConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationConfiguration__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationConfiguration__new_0%()
    Local this%
    InputAutomationConfiguration__clinit()
    this = jnew(jcid_InputAutomationConfiguration, jsize_InputAutomationConfiguration)
    InputAutomationConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationConfiguration__s_getFile_0%()
    InputAutomationConfiguration__clinit()
    Return File__new_1(InputAutomationConfiguration__uget_FILENAME(0))
    Return 0
    Return 0
End Function
Function InputAutomationConfiguration__m_isInstalled_0%(this%)
    Return InputAutomationConfiguration__uget_installed(this)
    Return 0
    Return 0
End Function
Function InputAutomationConfiguration__m_setInstalled_1__pZ%(this%, p_installed%)
    Local l_installed%
    l_installed = p_installed
    InputAutomationConfiguration__uset_installed(this, l_installed)
    jm_putF_3__hSOS(InputAutomationConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_99c9f5552d1c0fe2), jr_strOfBool(l_installed)), this, jr_str(jls_db42d93ab5aae88f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationConfiguration__m_getInputAutomationModuleConfigurationList_0%(this%)
    Return InputAutomationConfiguration__uget_inputAutomationModuleConfigurationList(this)
    Return 0
    Return 0
End Function
Function InputAutomationConfiguration__m_save_0%(this%)
    Local l_document%, l_file%, l_jaxbContext%, l_marshaller%
    l_document = DomDocumentHelper__s_create_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = File__new_1(InputAutomationConfiguration__uget_FILENAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_copy_2__hOO(FileUtil__s_getInstance_0(), AbPath__new_2(jm_getAbsolutePath_0(l_file), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())), AbPath__new_2(jr_concat(jm_getAbsolutePath_0(l_file), jr_str(jls_c3804d445b0220de)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jaxbContext = JAXBContext__s_newInstance_1__hU(jr_str(jls_f17df9c01e369dea))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_marshaller = jm_createMarshaller_0(l_jaxbContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProperty_2__hUZ(l_marshaller, Marshaller__sget_JAXB_FORMATTED_OUTPUT(), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_marshal_2__hOO(l_marshaller, this, l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DomDocumentFileHelper__s_save_2__hUO(FileWrapperUtil__s_wrapFile_1__hO(l_file), l_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_99c9f5552d1c0fe2 "Installed: "
; jstr jls_b5ad4f96fdf898ba "InputAutomationConfig.xml"
; jstr jls_c3804d445b0220de ".bak.xml"
; jstr jls_db42d93ab5aae88f "setIntalled"
; jstr jls_f17df9c01e369dea "InputAutomationConfiguration"

