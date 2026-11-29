; jpackage org.allbinary.logic.communication.log.config
; jclass LogConfigData extends Object
; jfield LogConfigData NAME DESCRIPTION FILE
Global LogConfigData__sinit% = 0
Global LogConfigData__sv_instance% = 0
Function LogConfigData__sget_instance%()
    LogConfigData__clinit()
    Return LogConfigData__sv_instance
    Return 0
End Function
Function LogConfigData__sset_instance%(v%)
    LogConfigData__clinit()
    LogConfigData__sv_instance = v
    Return v
    Return 0
End Function
Function LogConfigData__clinit%()
    If (LogConfigData__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigData__sinit = 1
    Object__clinit()
    LogConfigData__sv_instance = LogConfigData__new_0()
    Return 0
    Return 0
End Function
Function LogConfigData__initFields%(this%)
    LogConfigData__uset_NAME(this, jr_str(jls_69a6adfa561efbb5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigData__uset_DESCRIPTION(this, jr_str(jls_dfe30a3a2a9c1622))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigData__uset_FILE(this, jr_str(jls_afe2b756cc74ad6e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfigData__s_getInstance_0%()
    LogConfigData__clinit()
    Return LogConfigData__sget_instance()
    Return 0
    Return 0
End Function
Function LogConfigData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigData__initFields(this)
    Return 0
    Return 0
End Function
Function LogConfigData__new_0%()
    Local this%
    LogConfigData__clinit()
    this = jnew(jcid_LogConfigData, jsize_LogConfigData)
    LogConfigData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_69a6adfa561efbb5 "LOG_CONFIG_NAME"
; jstr jls_afe2b756cc74ad6e "LOG_CONFIG_FILE"
; jstr jls_dfe30a3a2a9c1622 "LOG_CONFIG_DESCRIPTION"

