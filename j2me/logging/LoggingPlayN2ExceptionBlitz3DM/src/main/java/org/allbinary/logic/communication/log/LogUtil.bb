; jpackage org.allbinary.logic.communication.log
; jclass LogUtil extends Object
; jfield LogUtil logFormatUtil LOG_SUCCESS
Global LogUtil__sinit% = 0
Global LogUtil__sv_instance% = 0
Function LogUtil__sget_instance%()
    LogUtil__clinit()
    Return LogUtil__sv_instance
    Return 0
End Function
Function LogUtil__sset_instance%(v%)
    LogUtil__clinit()
    LogUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LogUtil__clinit%()
    If (LogUtil__sinit <> 0) Then
        Return 0
    EndIf
    LogUtil__sinit = 1
    Object__clinit()
    LogUtil__sv_instance = LogUtil__new_0()
    Return 0
    Return 0
End Function
Function LogUtil__initFields%(this%)
    LogUtil__uset_logFormatUtil(this, LogFormatUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUtil__uset_LOG_SUCCESS(this, jr_str(jls_953f02d82372b911))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__s_getInstance_0%()
    LogUtil__clinit()
    Return LogUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LogUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUtil__initFields(this)
    Return 0
    Return 0
End Function
Function LogUtil__new_0%()
    Local this%
    LogUtil__clinit()
    this = jnew(jcid_LogUtil, jsize_LogUtil)
    LogUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogUtil__m_putL_1__pO%(this%, p_log%)
    Local l_log%, l_specialMessage%, l_anyType%, l_functionName%, l_exception%
    l_log = p_log
    If (l_log = 0) Then
        Return 0
    EndIf
    l_specialMessage = jm_getSpecialMessage_0(l_log)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_anyType = jm_getObject_0(l_log)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_functionName = jm_getFunctionName_0(l_log)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_exception = jm_getThrowable_0(l_log)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_4__hSOSO(this, l_specialMessage, l_anyType, l_functionName, l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__m_putF_3__pSOS%(this%, p_specialMessage%, p_anyType%, p_functionName%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_className%, l_message%, l_playN%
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
    l_message = jm_getS_3__hSSS(LogUtil__uget_logFormatUtil(this), l_className, l_functionName, l_specialMessage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_playN = PlayN__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_debug_1__hS(jm_log_0(l_playN), jr_concat(LogUtil__uget_LOG_SUCCESS(this), l_message))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__m_putFS_3__pSSS%(this%, p_specialMessage%, p_className%, p_functionName%)
    Local l_specialMessage%, l_className%, l_functionName%, l_message%, l_playN%
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    l_message = jm_getS_3__hSSS(LogUtil__uget_logFormatUtil(this), l_className, l_functionName, l_specialMessage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_playN = PlayN__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_debug_1__hS(jm_log_0(l_playN), jr_concat(LogUtil__uget_LOG_SUCCESS(this), l_message))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__m_put_4__pSOSO%(this%, p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%, l_className%, l_message%
    Local l_playN%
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
    l_message = jm_get_4__hSSSO(LogUtil__uget_logFormatUtil(this), l_className, l_functionName, l_specialMessage, l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_playN = PlayN__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_exception <> 0) Then
        jm_error_2__hSO(jm_log_0(l_playN), jr_concat(LogUtil__uget_LOG_SUCCESS(this), l_message), l_exception)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_debug_1__hS(jm_log_0(l_playN), jr_concat(LogUtil__uget_LOG_SUCCESS(this), l_message))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_953f02d82372b911 "org.allbinary: "

