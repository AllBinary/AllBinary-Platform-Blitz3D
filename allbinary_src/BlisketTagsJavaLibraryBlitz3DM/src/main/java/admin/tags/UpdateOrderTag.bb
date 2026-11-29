; jpackage admin.tags
; jclass UpdateOrderTag extends TableTag
Global UpdateOrderTag__sinit% = 0
Function UpdateOrderTag__clinit%()
    If (UpdateOrderTag__sinit <> 0) Then
        Return 0
    EndIf
    UpdateOrderTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function UpdateOrderTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function UpdateOrderTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, UpdateOrderHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, UpdateOrderHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpdateOrderTag__new_0%()
    Local this%
    UpdateOrderTag__clinit()
    this = jnew(jcid_UpdateOrderTag, jsize_UpdateOrderTag)
    UpdateOrderTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

