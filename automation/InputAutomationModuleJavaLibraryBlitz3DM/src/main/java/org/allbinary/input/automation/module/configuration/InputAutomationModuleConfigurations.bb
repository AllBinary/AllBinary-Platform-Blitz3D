; jpackage org.allbinary.input.automation.module.configuration
; jclass InputAutomationModuleConfigurations extends Object
; jfield InputAutomationModuleConfigurations logUtil hashMap
Global InputAutomationModuleConfigurations__sinit% = 0
Function InputAutomationModuleConfigurations__clinit%()
    If (InputAutomationModuleConfigurations__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfigurations__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfigurations__initFields%(this%)
    InputAutomationModuleConfigurations__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfigurations__init_2%(this%, p_abeClientInformation%, p_file%)
    Local l_abeClientInformation%, l_file%, l_bytes%, l_idFile%, l_length%, l_data%, l_endIndex%
    Local l_document%, l_nodeList%, l_nameNodeList%, l_index%, jfirst_N78286%, l_node%
    l_abeClientInformation = p_abeClientInformation
    l_file = p_file
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfigurations__initFields(this)
    jm_setHashMap_1__hO(this, HashMap__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bytes = jr_newArray(100000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_idFile = FileInputStream__new_1(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_length = jm_read_1__hA(l_idFile, l_bytes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_data = jr_newString1(l_bytes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_endIndex = String__m_lastIndexOfChar_1(l_data, 62)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = DomDocumentHelper__s_create_1__hS(jm_substring_2__hII(l_data, 0, (l_endIndex + 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nodeList = jm_getElementsByTagName_1__hS(l_document, NewInputAutomationModulesData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getLength_0(l_nodeList) > 0) Then
        l_nameNodeList = jm_getElementsByTagName_1__hS(l_document, InputAutomationModuleData__sget_NAME())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(InputAutomationModuleConfigurations__uget_logUtil(this), jr_concat(jr_str(jls_c841703f0a64680c), jr_strOf(jm_getLength_0(l_nameNodeList))), this, jr_str(jls_7ce8f415cbdbd467))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N78286 = 1
        Repeat
            If (Not jfirst_N78286) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N78286 = 0
            If (Not (l_index < jm_getLength_0(l_nameNodeList))) Then
                Exit
            EndIf
            l_node = jm_item_1__hI(l_nameNodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(this, InputAutomationModuleConfiguration__new_2(l_abeClientInformation, l_node))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfigurations__new_2%(p_abeClientInformation%, p_file%)
    Local this%
    InputAutomationModuleConfigurations__clinit()
    this = jnew(jcid_InputAutomationModuleConfigurations, jsize_InputAutomationModuleConfigurations)
    InputAutomationModuleConfigurations__init_2(this, p_abeClientInformation, p_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleConfigurations__init_b_2%(this%, p_abeClientInformation%, p_document%)
    Local l_abeClientInformation%, l_document%, l_nameNodeList%, l_index%, jfirst_N78722%, l_node%
    l_abeClientInformation = p_abeClientInformation
    l_document = p_document
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfigurations__initFields(this)
    jm_setHashMap_1__hO(this, HashMap__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameNodeList = jm_getElementsByTagName_1__hS(l_document, InputAutomationModuleData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputAutomationModuleConfigurations__uget_logUtil(this), jr_concat(jr_str(jls_c841703f0a64680c), jr_strOf(jm_getLength_0(l_nameNodeList))), this, jr_str(jls_7ce8f415cbdbd467))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N78722 = 1
    Repeat
        If (Not jfirst_N78722) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78722 = 0
        If (Not (l_index < jm_getLength_0(l_nameNodeList))) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nameNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(this, InputAutomationModuleConfiguration__new_2(l_abeClientInformation, l_node))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfigurations__new_b_2%(p_abeClientInformation%, p_document%)
    Local this%
    InputAutomationModuleConfigurations__clinit()
    this = jnew(jcid_InputAutomationModuleConfigurations, jsize_InputAutomationModuleConfigurations)
    InputAutomationModuleConfigurations__init_b_2(this, p_abeClientInformation, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleConfigurations__init_1%(this%, p_inputAutomationModuleConfigurationList%)
    Local l_inputAutomationModuleConfigurationList%, l_size%, l_inputAutomationModuleConfiguration%
    Local l_index%, jfirst_N79094%
    l_inputAutomationModuleConfigurationList = p_inputAutomationModuleConfigurationList
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfigurations__initFields(this)
    jm_setHashMap_1__hO(this, HashMap__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_inputAutomationModuleConfigurationList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputAutomationModuleConfiguration = 0
    l_index = 0
    jfirst_N79094 = 1
    Repeat
        If (Not jfirst_N79094) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N79094 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_inputAutomationModuleConfiguration = jm_get_1__hI(l_inputAutomationModuleConfigurationList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(this, l_inputAutomationModuleConfiguration)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfigurations__new_1%(p_inputAutomationModuleConfigurationList%)
    Local this%
    InputAutomationModuleConfigurations__clinit()
    this = jnew(jcid_InputAutomationModuleConfigurations, jsize_InputAutomationModuleConfigurations)
    InputAutomationModuleConfigurations__init_1(this, p_inputAutomationModuleConfigurationList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleConfigurations__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfigurations__initFields(this)
    jm_setHashMap_1__hO(this, HashMap__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfigurations__new_0%()
    Local this%
    InputAutomationModuleConfigurations__clinit()
    this = jnew(jcid_InputAutomationModuleConfigurations, jsize_InputAutomationModuleConfigurations)
    InputAutomationModuleConfigurations__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleConfigurations__m_add_1__pO%(this%, p_inputAutomationModuleConfiguration%)
    Local l_inputAutomationModuleConfiguration%
    l_inputAutomationModuleConfiguration = p_inputAutomationModuleConfiguration
    jm_put_2__hSO(jm_getHashMap_0(this), jm_getClassName_0(l_inputAutomationModuleConfiguration), l_inputAutomationModuleConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfigurations__m_remove_1__pO%(this%, p_inputAutomationModuleConfiguration%)
    Local l_inputAutomationModuleConfiguration%
    l_inputAutomationModuleConfiguration = p_inputAutomationModuleConfiguration
    jm_remove_1__hS(jm_getHashMap_0(this), jm_getClassName_0(l_inputAutomationModuleConfiguration))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfigurations__m_getHashMap_0%(this%)
    Return InputAutomationModuleConfigurations__uget_hashMap(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfigurations__m_setHashMap_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    InputAutomationModuleConfigurations__uset_hashMap(this, l_hashMap)
    Return 0
    Return 0
End Function
; jstr jls_7ce8f415cbdbd467 "Contructor"
; jstr jls_c841703f0a64680c "Number Of Module(s) Specified: "

