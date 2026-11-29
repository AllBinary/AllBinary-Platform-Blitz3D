; jpackage org.allbinary.logic.communication.log
; jclass LogFactory extends Object
Global LogFactory__sinit% = 0
Function LogFactory__clinit%()
    If (LogFactory__sinit <> 0) Then
        Return 0
    EndIf
    LogFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LogFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LogFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LogFactory__initFields(this)
    Return 0
End Function
Function LogFactory__new_0%()
    Local this%
    LogFactory__clinit()
    this = jnew(jcid_LogFactory, jsize_LogFactory)
    LogFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogFactory__s_getInstanceNoF_3__pSOO%(p_specialMessage%, p_anyType%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_exception%
    LogFactory__clinit()
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_exception = p_exception
    Return Log__new_4(l_specialMessage, l_anyType, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), l_exception)
    Return 0
    Return 0
End Function
Function LogFactory__s_getInstance_4__pSOSO%(p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%
    LogFactory__clinit()
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_exception = p_exception
    Return Log__new_4(l_specialMessage, l_anyType, l_functionName, l_exception)
    Return 0
    Return 0
End Function
Function LogFactory__s_getInstanceF_3__pSOS%(p_specialMessage%, p_anyType%, p_functionName%)
    Local l_specialMessage%, l_anyType%, l_functionName%
    LogFactory__clinit()
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    Return Log__new_4(l_specialMessage, l_anyType, l_functionName, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function

