; jpackage org.allbinary.logic.communication.log.config
; jclass LogConfigsData extends Object
; jfield LogConfigsData NAME
Global LogConfigsData__sinit% = 0
Global LogConfigsData__sv_instance% = 0
Function LogConfigsData__sget_instance%()
    LogConfigsData__clinit()
    Return LogConfigsData__sv_instance
    Return 0
End Function
Function LogConfigsData__sset_instance%(v%)
    LogConfigsData__clinit()
    LogConfigsData__sv_instance = v
    Return v
    Return 0
End Function
Function LogConfigsData__clinit%()
    If (LogConfigsData__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigsData__sinit = 1
    Object__clinit()
    LogConfigsData__sv_instance = LogConfigsData__new_0()
    Return 0
    Return 0
End Function
Function LogConfigsData__initFields%(this%)
    LogConfigsData__uset_NAME(this, jr_str(jls_a1054b20d69e524e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfigsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LogConfigsData__initFields(this)
    Return 0
End Function
Function LogConfigsData__new_0%()
    Local this%
    LogConfigsData__clinit()
    this = jnew(jcid_LogConfigsData, jsize_LogConfigsData)
    LogConfigsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogConfigsData__s_getInstance_0%()
    LogConfigsData__clinit()
    Return LogConfigsData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_a1054b20d69e524e "LOG_CONFIGS_NAME"

