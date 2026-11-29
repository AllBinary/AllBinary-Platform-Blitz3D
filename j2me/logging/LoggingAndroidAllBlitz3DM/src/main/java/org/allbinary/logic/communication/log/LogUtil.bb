; jpackage org.allbinary.logic.communication.log
; jclass LogUtil extends Object
; jfield LogUtil commonSeps logFormatUtil LABEL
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
    LogUtil__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUtil__uset_logFormatUtil(this, LogFormatUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUtil__uset_LABEL(this, jr_str(jls_26b3cf3df2397125))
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
Function LogUtil__m_putFS_3__pSSS%(this%, p_specialMessage%, p_string%, p_functionName%)
    Local l_specialMessage%, l_string%, l_functionName%
    l_specialMessage = p_specialMessage
    l_string = p_string
    l_functionName = p_functionName
    jm_putS_4__hSSSU(this, l_specialMessage, l_string, l_functionName, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__m_put_4__pSOSO%(this%, p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%, l_className%, l_message%
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_exception = p_exception
    l_className = LogUtil__uget_LABEL(this)
    l_className = jr_newString1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_classNameOf(l_anyType)), jgetf_COLON(LogUtil__uget_commonSeps(this))), Integer__s_toHexString_1__hI(jm_hashCode_1__hO(TsUtil__s_getInstance_0(), l_anyType)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_message = jm_get_4__hSSSO(LogUtil__uget_logFormatUtil(this), l_className, l_functionName, l_specialMessage, l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_i_2__hSS(jgetf_Log(android__sget_util()), LogUtil__uget_LABEL(this), l_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUtil__m_putS_4__pSSSO%(this%, p_specialMessage%, p_string%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_string%, l_functionName%, l_exception%, l_className%, l_message%
    l_specialMessage = p_specialMessage
    l_string = p_string
    l_functionName = p_functionName
    l_exception = p_exception
    l_className = LogUtil__uget_LABEL(this)
    l_className = jr_newString1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_string), jgetf_COLON(LogUtil__uget_commonSeps(this))), Integer__s_toHexString_1__hI(jm_hashCode_1__hS(TsUtil__s_getInstance_0(), l_string)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_message = jm_get_4__hSSSO(LogUtil__uget_logFormatUtil(this), l_className, l_functionName, l_specialMessage, l_exception)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_i_2__hSS(jgetf_Log(android__sget_util()), LogUtil__uget_LABEL(this), l_message)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_26b3cf3df2397125 "org.allbinary"

