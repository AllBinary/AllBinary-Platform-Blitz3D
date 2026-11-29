; jpackage org.allbinary.input.automation.configuration
; jclass InputAutomationConfigurationFactory extends Object
; jfield InputAutomationConfigurationFactory logUtil inputAutomationConfiguration
Global InputAutomationConfigurationFactory__sinit% = 0
Global InputAutomationConfigurationFactory__sv_instance% = 0
Function InputAutomationConfigurationFactory__sget_instance%()
    InputAutomationConfigurationFactory__clinit()
    Return InputAutomationConfigurationFactory__sv_instance
    Return 0
End Function
Function InputAutomationConfigurationFactory__sset_instance%(v%)
    InputAutomationConfigurationFactory__clinit()
    InputAutomationConfigurationFactory__sv_instance = v
    Return v
    Return 0
End Function
Function InputAutomationConfigurationFactory__clinit%()
    If (InputAutomationConfigurationFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationConfigurationFactory__sinit = 1
    Object__clinit()
    InputAutomationConfigurationFactory__sv_instance = InputAutomationConfigurationFactory__new_0()
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationFactory__initFields%(this%)
    InputAutomationConfigurationFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationConfigurationFactory__uset_inputAutomationConfiguration(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationFactory__s_getInstance_0%()
    InputAutomationConfigurationFactory__clinit()
    Return InputAutomationConfigurationFactory__sget_instance()
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationConfigurationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationConfigurationFactory__new_0%()
    Local this%
    InputAutomationConfigurationFactory__clinit()
    this = jnew(jcid_InputAutomationConfigurationFactory, jsize_InputAutomationConfigurationFactory)
    InputAutomationConfigurationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationConfigurationFactory__m_init_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, l_logUtil%, l_commonStrings%, l_INPUT_AUTOMATION_CONFIGURATION%
    Local l_file%, l_jaxbContext%, l_unmarshaller%, l_root%, l_inputAutomationModuleConfigurationList%
    Local l_size%, l_inputAutomationModuleConfiguration%, l_index%, jfirst_N78304%
    l_abeClientInformation = p_abeClientInformation
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_INPUT_AUTOMATION_CONFIGURATION = jr_str(jls_f17df9c01e369dea)
    l_file = InputAutomationConfiguration__s_getFile_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFile_0(l_file) <> 0) Then
        jm_putF_3__hSSS(l_logUtil, jr_str(jls_747e176761b18d41), l_INPUT_AUTOMATION_CONFIGURATION, jgetf_INIT(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_jaxbContext = JAXBContext__s_newInstance_1__hU(jr_str(jls_f17df9c01e369dea))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_unmarshaller = jm_createUnmarshaller_0(l_jaxbContext)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_root = jm_unmarshal_2__hOU(l_unmarshaller, StreamSource__new_1(FileInputStream__new_1(l_file)), jr_str(jls_f17df9c01e369dea))
        If (jexc <> 0) Then
            Return 0
        EndIf
        InputAutomationConfigurationFactory__uset_inputAutomationConfiguration(this, jm_getValue_0(l_root))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_inputAutomationModuleConfigurationList = jm_getInputAutomationModuleConfigurationList_0(InputAutomationConfigurationFactory__uget_inputAutomationConfiguration(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSSS(l_logUtil, jr_concat(jr_concat(jr_concat(jr_str(jls_27f06c82500c713b), jr_strOfBool(jm_isInstalled_0(InputAutomationConfigurationFactory__uget_inputAutomationConfiguration(this)))), jr_str(jls_d51d77a1a2214774)), jr_strOf(l_inputAutomationModuleConfigurationList)), l_INPUT_AUTOMATION_CONFIGURATION, jgetf_INIT(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_inputAutomationModuleConfigurationList <> 0) Then
            l_size = jm_size_0(l_inputAutomationModuleConfigurationList)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_inputAutomationModuleConfiguration = 0
            l_index = 0
            jfirst_N78304 = 1
            Repeat
                If (Not jfirst_N78304) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N78304 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_inputAutomationModuleConfiguration = jm_get_1__hI(l_inputAutomationModuleConfigurationList, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_init_1__hO(l_inputAutomationModuleConfiguration, l_abeClientInformation)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_putF_3__hSSS(l_logUtil, jr_str(jls_04190e5f64841b9e), l_INPUT_AUTOMATION_CONFIGURATION, jgetf_INIT(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSSS(l_logUtil, jr_str(jls_46d7f5e8da4dfdab), l_INPUT_AUTOMATION_CONFIGURATION, jgetf_INIT(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        InputAutomationConfigurationFactory__uset_inputAutomationConfiguration(this, InputAutomationConfiguration__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_04190e5f64841b9e "LoadedConfiguration"
; jstr jls_27f06c82500c713b "isInstalled: "
; jstr jls_46d7f5e8da4dfdab "New Configuration"
; jstr jls_747e176761b18d41 "LoadingConfiguration"
; jstr jls_d51d77a1a2214774 " inputAutomationModuleConfigurationList: "
; jstr jls_f17df9c01e369dea "InputAutomationConfiguration"

