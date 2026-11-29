; jpackage org.allbinary.logic.visual.transform.data
; jclass TransformDocumentFactory extends Object
Global TransformDocumentFactory__sinit% = 0
Function TransformDocumentFactory__clinit%()
    If (TransformDocumentFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformDocumentFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformDocumentFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformDocumentFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformDocumentFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformDocumentFactory__new_0%()
    Local this%
    TransformDocumentFactory__clinit()
    this = jnew(jcid_TransformDocumentFactory, jsize_TransformDocumentFactory)
    TransformDocumentFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformDocumentFactory__s_getInstance_0%()
    TransformDocumentFactory__clinit()
    Return TransformDocument__new_0()
    Return 0
    Return 0
End Function

