; jpackage org.allbinary.logic.communication.log.config.type
; jclass LogConfigTypesData extends Object
; jfield LogConfigTypesData NAME DESCRIPTION
Global LogConfigTypesData__sinit% = 0
Global LogConfigTypesData__sv_instance% = 0
Function LogConfigTypesData__sget_instance%()
    LogConfigTypesData__clinit()
    Return LogConfigTypesData__sv_instance
    Return 0
End Function
Function LogConfigTypesData__sset_instance%(v%)
    LogConfigTypesData__clinit()
    LogConfigTypesData__sv_instance = v
    Return v
    Return 0
End Function
Function LogConfigTypesData__clinit%()
    If (LogConfigTypesData__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigTypesData__sinit = 1
    Object__clinit()
    LogConfigTypesData__sv_instance = LogConfigTypesData__new_0()
    Return 0
    Return 0
End Function
Function LogConfigTypesData__initFields%(this%)
    LogConfigTypesData__uset_NAME(this, jr_str(jls_6831afa068c384fb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypesData__uset_DESCRIPTION(this, jr_str(jls_74054ccb9b5e28de))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfigTypesData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LogConfigTypesData__initFields(this)
    Return 0
End Function
Function LogConfigTypesData__new_0%()
    Local this%
    LogConfigTypesData__clinit()
    this = jnew(jcid_LogConfigTypesData, jsize_LogConfigTypesData)
    LogConfigTypesData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogConfigTypesData__s_getInstance_0%()
    LogConfigTypesData__clinit()
    Return LogConfigTypesData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_6831afa068c384fb "LOG_CONFIG_TYPES_NAME"
; jstr jls_74054ccb9b5e28de "LOG_CONFIG_TYPES_DESCRIPTION"

