; jpackage org.allbinary.input.automation.module.configuration
; jclass InputAutomationModuleConfiguration extends Object
; jfield InputAutomationModuleConfiguration logUtil commonStrings className name inputAutomationModuleInterface
Global InputAutomationModuleConfiguration__sinit% = 0
Function InputAutomationModuleConfiguration__clinit%()
    If (InputAutomationModuleConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__initFields%(this%)
    InputAutomationModuleConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfiguration__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfiguration__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__new_0%()
    Local this%
    InputAutomationModuleConfiguration__clinit()
    this = jnew(jcid_InputAutomationModuleConfiguration, jsize_InputAutomationModuleConfiguration)
    InputAutomationModuleConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleConfiguration__init_2%(this%, p_abeClientInformation%, p_node%)
    Local l_abeClientInformation%, l_node%
    l_abeClientInformation = p_abeClientInformation
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfiguration__initFields(this)
    jm_init_2__hOO(this, l_abeClientInformation, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__new_2%(p_abeClientInformation%, p_node%)
    Local this%
    InputAutomationModuleConfiguration__clinit()
    this = jnew(jcid_InputAutomationModuleConfiguration, jsize_InputAutomationModuleConfiguration)
    InputAutomationModuleConfiguration__init_2(this, p_abeClientInformation, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleConfiguration__init_3%(this%, p_abeClientInformation%, p_name%, p_className%)
    Local l_abeClientInformation%, l_name%, l_className%
    l_abeClientInformation = p_abeClientInformation
    l_name = p_name
    l_className = p_className
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfiguration__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setClassName_1__hS(this, l_className)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hO(this, l_abeClientInformation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__new_3%(p_abeClientInformation%, p_name%, p_className%)
    Local this%
    InputAutomationModuleConfiguration__clinit()
    this = jnew(jcid_InputAutomationModuleConfiguration, jsize_InputAutomationModuleConfiguration)
    InputAutomationModuleConfiguration__init_3(this, p_abeClientInformation, p_name, p_className)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleConfiguration__init_1%(this%, p_inputAutomationModuleInterface%)
    Local l_inputAutomationModuleInterface%
    l_inputAutomationModuleInterface = p_inputAutomationModuleInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfiguration__initFields(this)
    jm_setInputAutomationModuleInterface_1__hO(this, l_inputAutomationModuleInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setClassName_1__hS(this, jr_classNameOf(InputAutomationModuleConfiguration__uget_inputAutomationModuleInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__new_1%(p_inputAutomationModuleInterface%)
    Local this%
    InputAutomationModuleConfiguration__clinit()
    this = jnew(jcid_InputAutomationModuleConfiguration, jsize_InputAutomationModuleConfiguration)
    InputAutomationModuleConfiguration__init_1(this, p_inputAutomationModuleInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleConfiguration__m_init_2__pOO%(this%, p_abeClientInformation%, p_node%)
    Local l_abeClientInformation%, l_node%, l_nodeList%, l_classNameNode%
    l_abeClientInformation = p_abeClientInformation
    l_node = p_node
    l_nodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_nodeList <> 0) Then
        l_classNameNode = DomSearchHelper__s_getNode_2__hSO(DynamicObjectData__sget_NAME(), l_nodeList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_classNameNode <> 0) Then
            jm_setClassName_1__hS(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_classNameNode))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_init_1__hO(this, l_abeClientInformation)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_putF_3__hSOS(InputAutomationModuleConfiguration__uget_logUtil(this), jr_str(jls_b0db24fbc33425b2), this, jgetf_INIT(InputAutomationModuleConfiguration__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jm_putF_3__hSOS(InputAutomationModuleConfiguration__uget_logUtil(this), jr_concat(InputAutomationData__sget_NAME(), jr_str(jls_51fea7024ba383c1)), this, jr_str(jls_7ce8f415cbdbd467))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__m_init_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, jt_0%, l_e%
    l_abeClientInformation = p_abeClientInformation
    Repeat
        jm_putF_3__hSOS(InputAutomationModuleConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_ade219425cdcce27), InputAutomationModuleConfiguration__u_getName_0(this)), this, jgetf_INIT(InputAutomationModuleConfiguration__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(InputAutomationModuleConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_49d78a24ca03ebe2), InputAutomationModuleConfiguration__uget_className(this)), this, jgetf_INIT(InputAutomationModuleConfiguration__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setInputAutomationModuleInterface_1__hO(this, jm_getInstance_2__hOO(jm_getInstance_0(AbeFactory__s_getInstance_0()), l_abeClientInformation, InputAutomationModuleConfiguration__u_getClassName_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InputAutomationModuleConfiguration__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationModuleConfiguration__uget_commonStrings(this)), this, jgetf_INIT(InputAutomationModuleConfiguration__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(RuntimeException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__m_toDomNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_classNameNode%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, InputAutomationModuleData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_classNameNode = ModDomHelper__s_createTextNode_3__hOSO(l_document, DynamicObjectData__sget_NAME(), jm_getClassName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_classNameNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__m_getName_0%(this%)
    Return InputAutomationModuleConfiguration__uget_name(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jm_putF_3__hSOS(InputAutomationModuleConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_ade219425cdcce27), l_name), this, jr_str(jls_de5d7a1c8b618fec))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfiguration__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__m_getClassName_0%(this%)
    Return InputAutomationModuleConfiguration__uget_className(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__m_setClassName_1__pS%(this%, p_className%)
    Local l_className%
    l_className = p_className
    jm_putF_3__hSOS(InputAutomationModuleConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_dcbc6eebc43dc0cb), l_className), this, jr_str(jls_56caabc2db7ec6d2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfiguration__uset_className(this, l_className)
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__m_getInputAutomationModuleInterface_0%(this%)
    Return InputAutomationModuleConfiguration__uget_inputAutomationModuleInterface(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleConfiguration__m_setInputAutomationModuleInterface_1__pO%(this%, p_inputAutomationModuleInterface%)
    Local l_inputAutomationModuleInterface%
    l_inputAutomationModuleInterface = p_inputAutomationModuleInterface
    jm_putF_3__hSOS(InputAutomationModuleConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_93c4c8f90e84bc95), jr_strOf(l_inputAutomationModuleInterface)), this, jr_str(jls_4a8212f1862350f7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleConfiguration__uset_inputAutomationModuleInterface(this, l_inputAutomationModuleInterface)
    jm_setName_1__hS(this, jm_getName_0(InputAutomationModuleConfiguration__uget_inputAutomationModuleInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_49d78a24ca03ebe2 "ClassName: "
; jstr jls_4a8212f1862350f7 "setInputAutomationModuleInterface"
; jstr jls_51fea7024ba383c1 " Node Has No Children"
; jstr jls_56caabc2db7ec6d2 "setClassName"
; jstr jls_7ce8f415cbdbd467 "Contructor"
; jstr jls_93c4c8f90e84bc95 "InputAutomationModuleFactoryInterface : "
; jstr jls_ade219425cdcce27 "Name: "
; jstr jls_b0db24fbc33425b2 "Class Node Null"
; jstr jls_dcbc6eebc43dc0cb "ClassName : "
; jstr jls_de5d7a1c8b618fec "setName"

