; jpackage admin.tags
; jclass LogTag extends TableTag
Global LogTag__sinit% = 0
Function LogTag__clinit%()
    If (LogTag__sinit <> 0) Then
        Return 0
    EndIf
    LogTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function LogTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function LogTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, LogHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, LogHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogTag__new_0%()
    Local this%
    LogTag__clinit()
    this = jnew(jcid_LogTag, jsize_LogTag)
    LogTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

