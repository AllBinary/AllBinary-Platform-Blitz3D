; jpackage org.allbinary.logic.communication.log
; jclass LogFactory extends Object
Global LogFactory__sinit% = 0
Global LogFactory__sv_LOG% = 0
Function LogFactory__sget_LOG%()
    LogFactory__clinit()
    Return LogFactory__sv_LOG
    Return 0
End Function
Function LogFactory__sset_LOG%(v%)
    LogFactory__clinit()
    LogFactory__sv_LOG = v
    Return v
    Return 0
End Function
Function LogFactory__clinit%()
    If (LogFactory__sinit <> 0) Then
        Return 0
    EndIf
    LogFactory__sinit = 1
    Object__clinit()
    LogFactory__sv_LOG = Log__new_4(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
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
Function LogFactory__s_getInstanceD_0%()
    Local l_stringUtil%, l_nullUtil%
    LogFactory__clinit()
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nullUtil = NullUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Log__new_4(jgetf_EMPTY_STRING(l_stringUtil), jgetf_NULL_OBJECT(l_nullUtil), jgetf_EMPTY_STRING(l_stringUtil), jgetf_NULL_OBJECT(l_nullUtil))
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
    Return LogFactory__sget_LOG()
    Return 0
    Return 0
End Function

