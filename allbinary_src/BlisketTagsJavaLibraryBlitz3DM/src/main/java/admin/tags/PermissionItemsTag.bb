; jpackage admin.tags
; jclass PermissionItemsTag extends TableTag
Global PermissionItemsTag__sinit% = 0
Function PermissionItemsTag__clinit%()
    If (PermissionItemsTag__sinit <> 0) Then
        Return 0
    EndIf
    PermissionItemsTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function PermissionItemsTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function PermissionItemsTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, PermissionItemsHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, PermissionItemsRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PermissionItemsTag__new_0%()
    Local this%
    PermissionItemsTag__clinit()
    this = jnew(jcid_PermissionItemsTag, jsize_PermissionItemsTag)
    PermissionItemsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

