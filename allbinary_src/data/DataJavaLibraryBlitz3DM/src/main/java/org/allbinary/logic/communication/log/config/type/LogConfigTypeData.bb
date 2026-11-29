; jpackage org.allbinary.logic.communication.log.config.type
; jclass LogConfigTypeData extends Object
; jfield LogConfigTypeData NAME DESCRIPTION
Global LogConfigTypeData__sinit% = 0
Global LogConfigTypeData__sv_instance% = 0
Function LogConfigTypeData__sget_instance%()
    LogConfigTypeData__clinit()
    Return LogConfigTypeData__sv_instance
    Return 0
End Function
Function LogConfigTypeData__sset_instance%(v%)
    LogConfigTypeData__clinit()
    LogConfigTypeData__sv_instance = v
    Return v
    Return 0
End Function
Function LogConfigTypeData__clinit%()
    If (LogConfigTypeData__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigTypeData__sinit = 1
    Object__clinit()
    LogConfigTypeData__sv_instance = LogConfigTypeData__new_0()
    Return 0
    Return 0
End Function
Function LogConfigTypeData__initFields%(this%)
    LogConfigTypeData__uset_NAME(this, jr_str(jls_401aef23205e78da))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeData__uset_DESCRIPTION(this, jr_str(jls_daf2e2b5b63fafe1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfigTypeData__s_getInstance_0%()
    LogConfigTypeData__clinit()
    Return LogConfigTypeData__sget_instance()
    Return 0
    Return 0
End Function
Function LogConfigTypeData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeData__initFields(this)
    Return 0
    Return 0
End Function
Function LogConfigTypeData__new_0%()
    Local this%
    LogConfigTypeData__clinit()
    this = jnew(jcid_LogConfigTypeData, jsize_LogConfigTypeData)
    LogConfigTypeData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_401aef23205e78da "LOG_CONFIG_TYPE_NAME"
; jstr jls_daf2e2b5b63fafe1 "LOG_CONFIG_TYPE_DESCRIPTION"

