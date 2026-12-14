; jpackage org.allbinary.logic.communication.log.config.type
; jclass LogConfigTypeFactory extends Object
; jfield LogConfigTypeFactory NO_DESCRIPTION OS FACTORYERROR FILE FILEERROR IDLOGGING REPLACE REPLACE_INFO REPLACEERROR
Global LogConfigTypeFactory__sinit% = 0
Global LogConfigTypeFactory__sv_instance% = 0
Function LogConfigTypeFactory__sget_instance%()
    LogConfigTypeFactory__clinit()
    Return LogConfigTypeFactory__sv_instance
    Return 0
End Function
Function LogConfigTypeFactory__sset_instance%(v%)
    LogConfigTypeFactory__clinit()
    LogConfigTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LogConfigTypeFactory__clinit%()
    If (LogConfigTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__sinit = 1
    Object__clinit()
    LogConfigTypeFactory__sv_instance = LogConfigTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function LogConfigTypeFactory__initFields%(this%)
    LogConfigTypeFactory__uset_NO_DESCRIPTION(this, jr_str(jls_7e22bdd464b2ce30))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_OS(this, LogConfigType__new_2(jr_str(jls_64d354dc5879cf57), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_FACTORYERROR(this, LogConfigType__new_2(jr_str(jls_d88b72aa1e75e84a), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_FILE(this, LogConfigType__new_2(jr_str(jls_0b27918290ff5323), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_FILEERROR(this, LogConfigType__new_2(jr_str(jls_02c2c1dffe58f2ce), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_IDLOGGING(this, LogConfigType__new_2(jr_str(jls_e33b48604f3e3f8a), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_REPLACE(this, LogConfigType__new_2(jr_str(jls_0ebe6df8a3ac338e), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_REPLACE_INFO(this, LogConfigType__new_2(jr_str(jls_f658c478ad051f8a), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_REPLACEERROR(this, LogConfigType__new_2(jr_str(jls_7a1d2cfeaf50a363), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfigTypeFactory__s_getInstance_0%()
    LogConfigTypeFactory__clinit()
    Return LogConfigTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function LogConfigTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__initFields(this)
    jm_add_1__hO__xLogConfigType(LogConfigTypes__sget_LOGGING(), LogConfigTypeFactory__uget_OS(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(LogConfigTypes__sget_LOGGING(), LogConfigTypeFactory__uget_FACTORYERROR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfigTypeFactory__new_0%()
    Local this%
    LogConfigTypeFactory__clinit()
    this = jnew(jcid_LogConfigTypeFactory, jsize_LogConfigTypeFactory)
    LogConfigTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_02c2c1dffe58f2ce "File Error"
; jstr jls_0b27918290ff5323 "File"
; jstr jls_0ebe6df8a3ac338e "Replace"
; jstr jls_64d354dc5879cf57 "Operating System"
; jstr jls_7a1d2cfeaf50a363 "Replace Error"
; jstr jls_7e22bdd464b2ce30 "No Description"
; jstr jls_d88b72aa1e75e84a "Factory Error"
; jstr jls_e33b48604f3e3f8a "ID Logging"
; jstr jls_f658c478ad051f8a "Replace Info"

