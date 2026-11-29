; jpackage org.allbinary.data.tables.log
; jclass LogTableEntityFactory extends Object
; jfield LogTableEntityFactory logUtil
Global LogTableEntityFactory__sinit% = 0
Global LogTableEntityFactory__sv_instance% = 0
Function LogTableEntityFactory__sget_instance%()
    LogTableEntityFactory__clinit()
    Return LogTableEntityFactory__sv_instance
    Return 0
End Function
Function LogTableEntityFactory__sset_instance%(v%)
    LogTableEntityFactory__clinit()
    LogTableEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LogTableEntityFactory__clinit%()
    If (LogTableEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    LogTableEntityFactory__sinit = 1
    Object__clinit()
    LogTableEntityFactory__sv_instance = LogTableEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function LogTableEntityFactory__initFields%(this%)
    LogTableEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogTableEntityFactory__s_getInstance_0%()
    LogTableEntityFactory__clinit()
    Return LogTableEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function LogTableEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogTableEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function LogTableEntityFactory__new_0%()
    Local this%
    LogTableEntityFactory__clinit()
    this = jnew(jcid_LogTableEntityFactory, jsize_LogTableEntityFactory)
    LogTableEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogTableEntityFactory__m_getLogTableEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return LogTableEntity__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(LogTableEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

