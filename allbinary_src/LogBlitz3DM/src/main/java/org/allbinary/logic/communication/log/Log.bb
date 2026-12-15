; jpackage org.allbinary.logic.communication.log
; jclass Log extends Object
; jfield Log logFormatUtil specialMessage anyType functionName exception
Global Log__sinit% = 0
Function Log__clinit%()
    If (Log__sinit <> 0) Then
        Return 0
    EndIf
    Log__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Log__initFields%(this%)
    Log__uset_logFormatUtil(this, LogFormatUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Log__init_4%(this%, p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_exception = p_exception
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Log__initFields(this)
    Log__uset_specialMessage(this, l_specialMessage)
    Log__uset_anyType(this, l_anyType)
    Log__uset_functionName(this, l_functionName)
    Log__uset_exception(this, l_exception)
    Return 0
    Return 0
End Function
Function Log__new_4%(p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local this%
    Log__clinit()
    this = jnew(jcid_Log, jsize_Log)
    Log__init_4(this, p_specialMessage, p_anyType, p_functionName, p_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Log__m_getSpecialMessage_0%(this%)
    Return Log__uget_specialMessage(this)
    Return 0
    Return 0
End Function
Function Log__m_getObject_0%(this%)
    Return Log__uget_anyType(this)
    Return 0
    Return 0
End Function
Function Log__m_getFunctionName_0%(this%)
    Return Log__uget_functionName(this)
    Return 0
    Return 0
End Function
Function Log__m_getThrowable_0%(this%)
    Return Log__uget_exception(this)
    Return 0
    Return 0
End Function
Function Log__m_toString_0%(this%)
    Local l_className%, l_clazz%
    l_className = jgetf_EMPTY(CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_clazz = jr_classOfObject(Log__uget_anyType(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getName_0(l_clazz) <> 0) Then
        l_className = jm_getName_0(l_clazz)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_get_4__hSSSO(Log__uget_logFormatUtil(this), l_className, Log__uget_functionName(this), Log__uget_specialMessage(this), Log__uget_exception(this))
    Return 0
    Return 0
End Function

