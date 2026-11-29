; jpackage org.allbinary.logic.communication.log
; jclass PreLogUtil extends Object
Global PreLogUtil__sinit% = 0
Function PreLogUtil__clinit%()
    If (PreLogUtil__sinit <> 0) Then
        Return 0
    EndIf
    PreLogUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PreLogUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PreLogUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__initFields(this)
    Return 0
    Return 0
End Function
Function PreLogUtil__new_0%()
    Local this%
    PreLogUtil__clinit()
    this = jnew(jcid_PreLogUtil, jsize_PreLogUtil)
    PreLogUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreLogUtil__s_put_3__pSOS%(p_specialMessage%, p_anyType%, p_functionName%)
    Local l_specialMessage%, l_anyType%, l_functionName%
    PreLogUtil__clinit()
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    PreLogUtil__s_putOE_4__hSOSU(l_specialMessage, l_anyType, l_functionName, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreLogUtil__s_putOE_4__pSOSO%(p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%
    PreLogUtil__clinit()
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_exception = p_exception
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreLogUtil__s_putSE_4__pSSSO%(p_specialMessage%, p_className%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_className%, l_functionName%, l_exception%
    PreLogUtil__clinit()
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    l_exception = p_exception
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

