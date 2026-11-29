; jpackage org.allbinary.logic.communication.log.config.type
; jclass LogConfigTypes extends Object
Global LogConfigTypes__sinit% = 0
Global LogConfigTypes__sv_LOGGING% = 0
Function LogConfigTypes__sget_LOGGING%()
    LogConfigTypes__clinit()
    Return LogConfigTypes__sv_LOGGING
    Return 0
End Function
Function LogConfigTypes__sset_LOGGING%(v%)
    LogConfigTypes__clinit()
    LogConfigTypes__sv_LOGGING = v
    Return v
    Return 0
End Function
Function LogConfigTypes__clinit%()
    If (LogConfigTypes__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigTypes__sinit = 1
    Object__clinit()
    LogConfigTypes__sv_LOGGING = BasicArrayListD__new_0()
    Return 0
    Return 0
End Function
Function LogConfigTypes__initFields%(this%)
    Return 0
    Return 0
End Function
Function LogConfigTypes__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypes__initFields(this)
    Return 0
    Return 0
End Function
Function LogConfigTypes__new_0%()
    Local this%
    LogConfigTypes__clinit()
    this = jnew(jcid_LogConfigTypes, jsize_LogConfigTypes)
    LogConfigTypes__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

