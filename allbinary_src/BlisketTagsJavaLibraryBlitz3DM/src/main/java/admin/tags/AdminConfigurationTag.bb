; jpackage admin.tags
; jclass AdminConfigurationTag extends TableTag
Global AdminConfigurationTag__sinit% = 0
Function AdminConfigurationTag__clinit%()
    If (AdminConfigurationTag__sinit <> 0) Then
        Return 0
    EndIf
    AdminConfigurationTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function AdminConfigurationTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdminConfigurationTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminConfigurationTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, AdminConfigurationHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, AdminConfigurationRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminConfigurationTag__new_0%()
    Local this%
    AdminConfigurationTag__clinit()
    this = jnew(jcid_AdminConfigurationTag, jsize_AdminConfigurationTag)
    AdminConfigurationTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

