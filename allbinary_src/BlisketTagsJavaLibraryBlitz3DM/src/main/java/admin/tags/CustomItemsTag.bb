; jpackage admin.tags
; jclass CustomItemsTag extends TableTag
Global CustomItemsTag__sinit% = 0
Function CustomItemsTag__clinit%()
    If (CustomItemsTag__sinit <> 0) Then
        Return 0
    EndIf
    CustomItemsTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function CustomItemsTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomItemsTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomItemsTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, CustomItemsHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, CustomItemsRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomItemsTag__new_0%()
    Local this%
    CustomItemsTag__clinit()
    this = jnew(jcid_CustomItemsTag, jsize_CustomItemsTag)
    CustomItemsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

