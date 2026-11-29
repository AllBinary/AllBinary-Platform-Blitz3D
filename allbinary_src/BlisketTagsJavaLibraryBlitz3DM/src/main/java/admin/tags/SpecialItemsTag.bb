; jpackage admin.tags
; jclass SpecialItemsTag extends TableTag
Global SpecialItemsTag__sinit% = 0
Function SpecialItemsTag__clinit%()
    If (SpecialItemsTag__sinit <> 0) Then
        Return 0
    EndIf
    SpecialItemsTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function SpecialItemsTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialItemsTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialItemsTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, SpecialItemsHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, SpecialItemsRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpecialItemsTag__new_0%()
    Local this%
    SpecialItemsTag__clinit()
    this = jnew(jcid_SpecialItemsTag, jsize_SpecialItemsTag)
    SpecialItemsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

