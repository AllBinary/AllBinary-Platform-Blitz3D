; jpackage tags.transform.info
; jclass TransformInfoTableTag extends TableTag
Global TransformInfoTableTag__sinit% = 0
Function TransformInfoTableTag__clinit%()
    If (TransformInfoTableTag__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoTableTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoTableTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoTableTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoTableTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, TransformInfoHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoTableTag__new_0%()
    Local this%
    TransformInfoTableTag__clinit()
    this = jnew(jcid_TransformInfoTableTag, jsize_TransformInfoTableTag)
    TransformInfoTableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

