; jpackage org.allbinary.logic.communication.log
; jclass LogFormatUtil extends Object
; jfield LogFormatUtil timeStampUtil commonSeps NONE LOG_ERROR EMPTY STACK_TRACE TIME CLASS_NAME FUNCTION_CALL SPECIAL_MESSAGE stringUtil exceptionUtil nullUtil
Global LogFormatUtil__sinit% = 0
Global LogFormatUtil__sv_instance% = 0
Function LogFormatUtil__sget_instance%()
    LogFormatUtil__clinit()
    Return LogFormatUtil__sv_instance
    Return 0
End Function
Function LogFormatUtil__sset_instance%(v%)
    LogFormatUtil__clinit()
    LogFormatUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LogFormatUtil__clinit%()
    If (LogFormatUtil__sinit <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__sinit = 1
    Object__clinit()
    LogFormatUtil__sv_instance = LogFormatUtil__new_0()
    Return 0
    Return 0
End Function
Function LogFormatUtil__initFields%(this%)
    LogFormatUtil__uset_timeStampUtil(this, TimeStampUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_NONE(this, jr_str(jls_6adf97f83acf6453))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_LOG_ERROR(this, jr_str(jls_92cab7710ded9bb4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_EMPTY(this, jr_str(jls_ce2c8aed9c2fa0cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_STACK_TRACE(this, jr_str(jls_c1a54c1cc1d08325))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_TIME(this, jr_str(jls_5dd6a22054969a2e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_CLASS_NAME(this, jgetf_SPACE(LogFormatUtil__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_FUNCTION_CALL(this, jgetf_COLON_SEP(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_SPECIAL_MESSAGE(this, jr_str(jls_1c1f0a417d5e9434))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_exceptionUtil(this, ExceptionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__uset_nullUtil(this, NullUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogFormatUtil__s_getInstance_0%()
    LogFormatUtil__clinit()
    Return LogFormatUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LogFormatUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogFormatUtil__initFields(this)
    Return 0
    Return 0
End Function
Function LogFormatUtil__new_0%()
    Local this%
    LogFormatUtil__clinit()
    this = jnew(jcid_LogFormatUtil, jsize_LogFormatUtil)
    LogFormatUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogFormatUtil__m_get_4__pSSSO%(this%, p_className%, p_functionName%, p_specialMessage%, p_exception%)
    Local l_className%, l_functionName%, l_specialMessage%, l_exception%, l_stringBuffer%
    l_className = p_className
    l_functionName = p_functionName
    l_specialMessage = p_specialMessage
    l_exception = p_exception
    l_stringBuffer = jm_getF_2__hSS(this, l_className, l_functionName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getO_1__hO(this, l_exception)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, LogFormatUtil__uget_SPECIAL_MESSAGE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_specialMessage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(LogFormatUtil__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function LogFormatUtil__m_getS_3__pSSS%(this%, p_className%, p_functionName%, p_specialMessage%)
    Local l_className%, l_functionName%, l_specialMessage%, l_stringBuffer%
    l_className = p_className
    l_functionName = p_functionName
    l_specialMessage = p_specialMessage
    l_stringBuffer = jm_getF_2__hSS(this, l_className, l_functionName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, LogFormatUtil__uget_SPECIAL_MESSAGE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_specialMessage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(LogFormatUtil__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function LogFormatUtil__m_getF_2__pSS%(this%, p_className%, p_functionName%)
    Local l_className%, l_functionName%, l_stringBuffer%
    l_className = p_className
    l_functionName = p_functionName
    If (l_functionName = 0) Then
        l_functionName = LogFormatUtil__uget_NONE(this)
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, LogFormatUtil__uget_TIME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getAsString_0(LogFormatUtil__uget_timeStampUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, LogFormatUtil__uget_CLASS_NAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_className)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, LogFormatUtil__uget_FUNCTION_CALL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_functionName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_stringBuffer
    Return 0
    Return 0
End Function
Function LogFormatUtil__m_getO_1__pO%(this%, p_exception%)
    Local l_exception%, l_stringBuffer%, l_exceptionAsString%
    l_exception = p_exception
    If (l_exception <> jgetf_NULL_OBJECT(LogFormatUtil__uget_nullUtil(this))) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, LogFormatUtil__uget_LOG_ERROR(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_exceptionAsString = jm_toString_0(l_exception)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_exceptionAsString <> 0) Then
            jm_append_1__hS(l_stringBuffer, l_exceptionAsString)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, LogFormatUtil__uget_EMPTY(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_append_1__hS(l_stringBuffer, LogFormatUtil__uget_STACK_TRACE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_exception <> jgetf_NULL_OBJECT(LogFormatUtil__uget_nullUtil(this))) Then
            jm_append_1__hS(l_stringBuffer, jm_getStackTrace_1__hO(LogFormatUtil__uget_exceptionUtil(this), l_exception))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jgetf_NULL_STRING(LogFormatUtil__uget_stringUtil(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
    Else
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1c1f0a417d5e9434 "> "
; jstr jls_5dd6a22054969a2e "Time: "
; jstr jls_6adf97f83acf6453 "None"
; jstr jls_92cab7710ded9bb4 "~000ALog-Error: "
; jstr jls_c1a54c1cc1d08325 "~000AStack Trace: "
; jstr jls_ce2c8aed9c2fa0cf "Empty"

