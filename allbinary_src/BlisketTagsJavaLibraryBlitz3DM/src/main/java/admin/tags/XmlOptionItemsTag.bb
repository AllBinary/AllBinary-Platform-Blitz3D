; jpackage admin.tags
; jclass XmlOptionItemsTag extends TableTag
Global XmlOptionItemsTag__sinit% = 0
Function XmlOptionItemsTag__clinit%()
    If (XmlOptionItemsTag__sinit <> 0) Then
        Return 0
    EndIf
    XmlOptionItemsTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function XmlOptionItemsTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function XmlOptionItemsTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlOptionItemsTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, XmlOptionItemsHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, XmlOptionItemsRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlOptionItemsTag__new_0%()
    Local this%
    XmlOptionItemsTag__clinit()
    this = jnew(jcid_XmlOptionItemsTag, jsize_XmlOptionItemsTag)
    XmlOptionItemsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

