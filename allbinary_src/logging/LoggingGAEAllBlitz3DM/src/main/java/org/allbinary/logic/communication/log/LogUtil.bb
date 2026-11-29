; jpackage org.allbinary.logic.communication.log
; jclass LogUtil extends Object
; jfield LogUtil logger logFormatUtil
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
    LogUtil__uset_logger(this, Logger__s_getLogger_1__hS(jm_getName_0(jr_str(jls_72d3450867063bcb))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUtil__uset_logFormatUtil(this, LogFormatUtil__s_getInstance_0())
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
    Local l_specialMessage%, l_anyType%, l_functionName%
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    jm_put_4__hSOSU(this, l_specialMessage, l_anyType, l_functionName, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__m_putFS_3__pSSS%(this%, p_specialMessage%, p_className%, p_functionName%)
    Local l_specialMessage%, l_className%, l_functionName%
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    jm_putS_4__hSSSU(this, l_specialMessage, l_className, l_functionName, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__m_put_4__pSOSO%(this%, p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%, l_className%, l_clazz%
    Local l_message%, jt_0%, l_e%
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_exception = p_exception
    Repeat
        l_className = jgetf_EMPTY(CommonStrings__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_clazz = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getName_0(l_clazz) <> 0) Then
            l_className = jm_getName_0(l_clazz)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_message = jm_getS_3__hSSS(LogUtil__uget_logFormatUtil(this), l_className, l_functionName, l_specialMessage)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_exception <> 0) Then
            jm_log_3__hUSO(LogUtil__uget_logger(this), Level__sget_SEVERE(), l_message, l_exception)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_log_2__hUS(LogUtil__uget_logger(this), Level__sget_INFO(), l_message)
            If (jexc <> 0) Then
                Exit
            EndIf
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
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__m_putS_4__pSSSO%(this%, p_specialMessage%, p_className%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_className%, l_functionName%, l_exception%, l_message%, jt_0%
    Local l_e%
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    l_exception = p_exception
    Repeat
        l_message = jm_getS_3__hSSS(LogUtil__uget_logFormatUtil(this), l_className, l_functionName, l_specialMessage)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_exception <> 0) Then
            jm_log_3__hUSO(LogUtil__uget_logger(this), Level__sget_SEVERE(), l_message, l_exception)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_log_2__hUS(LogUtil__uget_logger(this), Level__sget_INFO(), l_message)
            If (jexc <> 0) Then
                Exit
            EndIf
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
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_72d3450867063bcb "LogUtil"

