; jpackage admin.tags
; jclass InitTag extends TableTag
Global InitTag__sinit% = 0
Function InitTag__clinit%()
    If (InitTag__sinit <> 0) Then
        Return 0
    EndIf
    InitTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function InitTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function InitTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, InitHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, InitHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitTag__new_0%()
    Local this%
    InitTag__clinit()
    this = jnew(jcid_InitTag, jsize_InitTag)
    InitTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

