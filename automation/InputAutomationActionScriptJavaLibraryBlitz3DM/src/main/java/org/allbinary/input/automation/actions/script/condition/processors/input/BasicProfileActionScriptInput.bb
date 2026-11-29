; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass BasicProfileActionScriptInput extends BasicProfileActionScriptProcessor implements ProfileActionScriptInputInterface
; jfield BasicProfileActionScriptInput logUtil inputRobotInterface time
Global BasicProfileActionScriptInput__sinit% = 0
Function BasicProfileActionScriptInput__clinit%()
    If (BasicProfileActionScriptInput__sinit <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptInput__sinit = 1
    BasicProfileActionScriptProcessor__clinit()
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__initFields%(this%)
    BasicProfileActionScriptInput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__init_2%(this%, p_label%, p_node%)
    Local l_label%, l_node%, l_actionNode%, l_inputTypeString%, l_timeNode%, l_delayString%
    l_label = p_label
    l_node = p_node
    BasicProfileActionScriptProcessor__init_2(this, l_label, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptInput__initFields(this)
    jm_putF_3__hSOS(BasicProfileActionScriptInput__uget_logUtil(this), jr_concat(jgetf_START(BasicProfileActionScriptInput__uget_commonStrings(this)), l_label), this, jgetf_CONSTRUCTOR(BasicProfileActionScriptInput__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_actionNode = DomSearchHelper__s_getNode_2__hSU(GenericProfileActionScriptInputData__sget_TYPE(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputTypeString = DomNodeHelper__s_getTextNodeValue_1__hO(l_actionNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeNode = DomSearchHelper__s_getNodeNoThrow_2__hSU(GenericProfileActionScriptInputData__sget_DELAY(), jm_getChildNodes_0(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_timeNode <> 0) Then
        l_delayString = DomNodeHelper__s_getTextNodeValue_1__hO(l_timeNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setTime_1__hI(this, jm_intValue_0(Integer__s_valueOfString_1(l_delayString)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setTime_1__hI(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setInputRobotInterface_1__hU(this, jm_get_1__hS(InputRobotFactory__s_getInstance_0(), l_inputTypeString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__new_2%(p_label%, p_node%)
    Local this%
    BasicProfileActionScriptInput__clinit()
    this = jnew(jcid_BasicProfileActionScriptInput, jsize_BasicProfileActionScriptInput)
    BasicProfileActionScriptInput__init_2(this, p_label, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptInput__init_1%(this%, p_label%)
    Local l_label%, l_inputRobotFactory%, l_hashtable%, l_set%, l_iterator%
    l_label = p_label
    BasicProfileActionScriptProcessor__init_1(this, l_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProfileActionScriptInput__initFields(this)
    jm_putF_3__hSOS(BasicProfileActionScriptInput__uget_logUtil(this), jr_concat(jgetf_START(BasicProfileActionScriptInput__uget_commonStrings(this)), l_label), this, jgetf_CONSTRUCTOR(BasicProfileActionScriptInput__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputRobotFactory = InputRobotFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_get_0(l_inputRobotFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_iterator = jm_iterator_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInputRobotInterface_1__hU(this, jm_get_1__hO(l_inputRobotFactory, jm_next_0(l_iterator)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTime_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__new_1%(p_label%)
    Local this%
    BasicProfileActionScriptInput__clinit()
    this = jnew(jcid_BasicProfileActionScriptInput, jsize_BasicProfileActionScriptInput)
    BasicProfileActionScriptInput__init_1(this, p_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProfileActionScriptInput__m_getTime_0%(this%)
    Return BasicProfileActionScriptInput__uget_time(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__m_setTime_1__pI%(this%, p_time%)
    Local l_time%
    l_time = p_time
    BasicProfileActionScriptInput__uset_time(this, l_time)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__m_BasicProfileActionScriptInput_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, GenericProfileActionScriptInputData__sget_TYPE(), jm_getName_0(jm_getInputRobotInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, GenericProfileActionScriptInputData__sget_DELAY(), jr_strOfLong(jm_getTime_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BasicProfileActionScriptInput__uget_logUtil(this), jr_concat(jr_str(jls_7c65aed59cbd4d22), jm_toString_0(l_hashMap)), this, jr_str(jls_dbbcf098f17cc70c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, GenericProfileActionScriptInputData__sget_NAME(), jm_BasicProfileActionScriptInput_toHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__m_setInputRobotInterface_1__pO%(this%, p_inputRobotInterface%)
    Local l_inputRobotInterface%
    l_inputRobotInterface = p_inputRobotInterface
    BasicProfileActionScriptInput__uset_inputRobotInterface(this, l_inputRobotInterface)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__m_getInputRobotInterface_0%(this%)
    Return BasicProfileActionScriptInput__uget_inputRobotInterface(this)
    Return 0
    Return 0
End Function
Function BasicProfileActionScriptInput__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BasicProfileActionScriptProcessor__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ee9593c31237c9ea))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getInputRobotInterface_0(this) <> 0) Then
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jm_getInputRobotInterface_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_append_1__hS(l_stringBuffer, jgetf_NULL_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_01c5c445f5911faf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hI(l_stringBuffer, jm_getTime_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_01c5c445f5911faf " Time: "
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_ee9593c31237c9ea " Input Type: "

