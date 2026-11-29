; jpackage org.allbinary.logic.communication.log
; jclass PreLogUtil extends Object
; jabstract PreLogUtil getClassName_1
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
    Local l_specialMessage%, l_anyType%, l_functionName%, l_className%, l_message%
    PreLogUtil__clinit()
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_className = PreLogUtil__s_getClassName_1__hO(l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_className = 0) Then
        l_className = jgetf_EMPTY(CommonStrings__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_className = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_className), jgetf_FORWARD_SLASH(CommonSeps__s_getInstance_0())), jm_toString_1__hO(StringUtil__s_getInstance_0(), l_anyType)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_message = jm_getS_3__hSSS(LogFormatUtil__s_getInstance_0(), l_className, l_functionName, l_specialMessage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_debug_1__hS(jm_log_0(PlayN__s_getInstance_0()), jr_concat(PreLogUtil__sget_LOG_SUCCESS(), l_message))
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
    l_className = PreLogUtil__s_getClassName_1__hO(l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_className = 0) Then
        l_className = jgetf_EMPTY(CommonStrings__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_className = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_className), jgetf_FORWARD_SLASH(CommonSeps__s_getInstance_0())), jm_toString_1__hO(StringUtil__s_getInstance_0(), l_anyType)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_message = jm_get_4__hSSSO(LogFormatUtil__s_getInstance_0(), l_className, l_functionName, l_specialMessage, l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_error_2__hSO(jm_log_0(PlayN__s_getInstance_0()), jr_concat(PreLogUtil__sget_LOG_SUCCESS(), l_message), l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreLogUtil__s_putS_3__pSSS%(p_specialMessage%, p_className%, p_functionName%)
    Local l_specialMessage%, l_className%, l_functionName%, l_message%
    PreLogUtil__clinit()
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    l_message = jm_getS_3__hSSS(LogFormatUtil__s_getInstance_0(), l_className, l_functionName, l_specialMessage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_debug_1__hS(jm_log_0(PlayN__s_getInstance_0()), jr_concat(PreLogUtil__sget_LOG_SUCCESS(), l_message))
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
    l_message = jm_get_4__hSSSO(LogFormatUtil__s_getInstance_0(), l_className, l_functionName, l_specialMessage, l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_error_2__hSO(jm_log_0(PlayN__s_getInstance_0()), jr_concat(PreLogUtil__sget_LOG_SUCCESS(), l_message), l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_953f02d82372b911 "org.allbinary: "

