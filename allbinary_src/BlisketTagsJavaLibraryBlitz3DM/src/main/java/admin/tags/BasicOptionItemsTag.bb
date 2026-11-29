; jpackage admin.tags
; jclass BasicOptionItemsTag extends TableTag
; jfield BasicOptionItemsTag propertiesHashMap
Global BasicOptionItemsTag__sinit% = 0
Function BasicOptionItemsTag__clinit%()
    If (BasicOptionItemsTag__sinit <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function BasicOptionItemsTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicOptionItemsTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, BasicOptionItemsHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, BasicOptionItemsRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicOptionItemsTag__new_0%()
    Local this%
    BasicOptionItemsTag__clinit()
    this = jnew(jcid_BasicOptionItemsTag, jsize_BasicOptionItemsTag)
    BasicOptionItemsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

