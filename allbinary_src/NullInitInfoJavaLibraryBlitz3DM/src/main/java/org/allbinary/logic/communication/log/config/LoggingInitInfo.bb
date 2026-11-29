; jpackage org.allbinary.logic.communication.log.config
; jclass LoggingInitInfo extends Object
Global LoggingInitInfo__sinit% = 0
Global LoggingInitInfo__sv_logConfigInfoList% = 0
Function LoggingInitInfo__sget_logConfigInfoList%()
    LoggingInitInfo__clinit()
    Return LoggingInitInfo__sv_logConfigInfoList
    Return 0
End Function
Function LoggingInitInfo__sset_logConfigInfoList%(v%)
    LoggingInitInfo__clinit()
    LoggingInitInfo__sv_logConfigInfoList = v
    Return v
    Return 0
End Function
Global LoggingInitInfo__sv_hasRead% = 0
Function LoggingInitInfo__sget_hasRead%()
    LoggingInitInfo__clinit()
    Return LoggingInitInfo__sv_hasRead
    Return 0
End Function
Function LoggingInitInfo__sset_hasRead%(v%)
    LoggingInitInfo__clinit()
    LoggingInitInfo__sv_hasRead = v
    Return v
    Return 0
End Function
Function LoggingInitInfo__clinit%()
    If (LoggingInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    LoggingInitInfo__sinit = 1
    Object__clinit()
    LoggingInitInfo__sv_logConfigInfoList = 0
    LoggingInitInfo__sv_hasRead = 0
    Return 0
    Return 0
End Function
Function LoggingInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function LoggingInitInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LoggingInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function LoggingInitInfo__new_0%()
    Local this%
    LoggingInitInfo__clinit()
    this = jnew(jcid_LoggingInitInfo, jsize_LoggingInitInfo)
    LoggingInitInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LoggingInitInfo__s_write_0%()
    Local jt_0%, l_e%
    LoggingInitInfo__clinit()
    Repeat
        LoggingInitInfo__sset_hasRead(0)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_read_0%()
    Local jt_0%, l_e%
    LoggingInitInfo__clinit()
    Repeat
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_setHasRead_1__pZ%(p_value%)
    Local l_value%
    LoggingInitInfo__clinit()
    l_value = p_value
    LoggingInitInfo__sset_hasRead(l_value)
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_updateIfNeeded_0%()
    LoggingInitInfo__clinit()
    If (LoggingInitInfo__sget_hasRead() = 0) Then
        LoggingInitInfo__s_read_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        LoggingInitInfo__sset_hasRead(1)
        If (LoggingInitInfo__sget_logConfigInfoList() = 0) Then
            jthrow(Exception__new_1(jr_str(jls_225d26d36236fc24)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LoggingInitInfo__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_set_1__pO%(p_logConfigInfoList%)
    Local l_logConfigInfoList%
    LoggingInitInfo__clinit()
    l_logConfigInfoList = p_logConfigInfoList
    LoggingInitInfo__sset_logConfigInfoList(l_logConfigInfoList)
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_get_0%()
    LoggingInitInfo__clinit()
    LoggingInitInfo__s_updateIfNeeded_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LoggingInitInfo__sget_logConfigInfoList()
    Return 0
    Return 0
End Function
Function LoggingInitInfo__s_getTypeList_0%()
    Local l_allLogTypeVector%, l_size%, l_index%, jfirst_N67701%, l_logConfigInfo%, l_logTypeVector%
    LoggingInitInfo__clinit()
    LoggingInitInfo__s_updateIfNeeded_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allLogTypeVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(LoggingInitInfo__sget_logConfigInfoList())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67701 = 1
    Repeat
        If (Not jfirst_N67701) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67701 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_logConfigInfo = jr_aget(jgetf_objectArray(LoggingInitInfo__sget_logConfigInfoList()), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_logTypeVector = jm_getTypeVector_0(l_logConfigInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEnabled_0(l_logConfigInfo) <> 0) Then
            jm_addAllList_1__hO(l_allLogTypeVector, l_logTypeVector)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_allLogTypeVector
    Return 0
    Return 0
End Function
Function LoggingInitInfo__m_getNumberOfLogConfigs_0%(this%)
    Return jm_size_0(LoggingInitInfo__sget_logConfigInfoList())
    Return 0
    Return 0
End Function
Function LoggingInitInfo__m_toString_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return 0
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return jr_str(jls_902b0d55fddef6f8)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_225d26d36236fc24 "Read Failed"
; jstr jls_902b0d55fddef6f8 "Error"

