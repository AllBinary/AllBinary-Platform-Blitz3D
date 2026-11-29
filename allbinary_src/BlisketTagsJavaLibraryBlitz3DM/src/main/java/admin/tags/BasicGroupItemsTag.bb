; jpackage admin.tags
; jclass BasicGroupItemsTag extends TableTag
; jfield BasicGroupItemsTag propertiesHashMap
Global BasicGroupItemsTag__sinit% = 0
Function BasicGroupItemsTag__clinit%()
    If (BasicGroupItemsTag__sinit <> 0) Then
        Return 0
    EndIf
    BasicGroupItemsTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function BasicGroupItemsTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicGroupItemsTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGroupItemsTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, BasicGroupItemsHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, BasicGroupItemsRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGroupItemsTag__new_0%()
    Local this%
    BasicGroupItemsTag__clinit()
    this = jnew(jcid_BasicGroupItemsTag, jsize_BasicGroupItemsTag)
    BasicGroupItemsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

