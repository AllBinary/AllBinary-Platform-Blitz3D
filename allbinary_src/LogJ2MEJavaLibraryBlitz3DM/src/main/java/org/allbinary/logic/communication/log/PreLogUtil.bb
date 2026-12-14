; jpackage org.allbinary.logic.communication.log
; jclass PreLogUtil extends Object
Global PreLogUtil__sinit% = 0
Global PreLogUtil__sv_LOG_SUCCESS% = 0
Function PreLogUtil__sget_LOG_SUCCESS%()
    PreLogUtil__clinit()
    Return PreLogUtil__sv_LOG_SUCCESS
    Return 0
End Function
Function PreLogUtil__sset_LOG_SUCCESS%(v%)
    PreLogUtil__clinit()
    PreLogUtil__sv_LOG_SUCCESS = v
    Return v
    Return 0
End Function
Function PreLogUtil__clinit%()
    If (PreLogUtil__sinit <> 0) Then
        Return 0
    EndIf
    PreLogUtil__sinit = 1
    Object__clinit()
    PreLogUtil__sv_LOG_SUCCESS = jr_str(jls_953f02d82372b911)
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
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%, l_className%, l_message%
    PreLogUtil__clinit()
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_exception = p_exception
    l_className = jgetf_EMPTY(CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_classNameOf(l_anyType) <> 0) Then
        l_className = jr_newString1(jr_classNameOf(l_anyType))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_message = jm_get_4__hSSSO__xString_String_String_Any(LogFormatUtil__s_getInstance_0(), l_className, l_functionName, l_specialMessage, l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_print(PreLogUtil__sget_LOG_SUCCESS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(l_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreLogUtil__s_putS_3__pSSS%(p_specialMessage%, p_className%, p_functionName%)
    Local l_specialMessage%, l_className%, l_functionName%
    PreLogUtil__clinit()
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    PreLogUtil__s_putSE_4__hSSSU(l_specialMessage, l_className, l_functionName, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreLogUtil__s_putSE_4__pSSSO%(p_specialMessage%, p_className%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_className%, l_functionName%, l_exception%, l_message%
    PreLogUtil__clinit()
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    l_exception = p_exception
    l_message = jm_get_4__hSSSO__xString_String_String_Any(LogFormatUtil__s_getInstance_0(), l_className, l_functionName, l_specialMessage, l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_print(PreLogUtil__sget_LOG_SUCCESS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(l_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreLogUtil__s_getClassName_1__pO%(p_anyType%)
    Local l_anyType%
    PreLogUtil__clinit()
    l_anyType = p_anyType
    Return jr_classNameOf(l_anyType)
    Return 0
    Return 0
End Function
; jstr jls_953f02d82372b911 "org.allbinary: "

