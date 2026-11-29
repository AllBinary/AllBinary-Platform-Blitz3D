; jpackage org.allbinary.logic.communication.log
; jclass LogFormatUtil extends Object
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
    Local l_className%, l_functionName%, l_specialMessage%, l_exception%
    l_className = p_className
    l_functionName = p_functionName
    l_specialMessage = p_specialMessage
    l_exception = p_exception
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogFormatUtil__m_getS_3__pSSS%(this%, p_className%, p_functionName%, p_specialMessage%)
    Local l_className%, l_functionName%, l_specialMessage%
    l_className = p_className
    l_functionName = p_functionName
    l_specialMessage = p_specialMessage
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogFormatUtil__m_getO_1__pO%(this%, p_exception%)
    Local l_exception%
    l_exception = p_exception
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

