; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoFactory extends Object
Global TransformInfoFactory__sinit% = 0
Function TransformInfoFactory__clinit%()
    If (TransformInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransformInfoFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoFactory__new_0%()
    Local this%
    TransformInfoFactory__clinit()
    this = jnew(jcid_TransformInfoFactory, jsize_TransformInfoFactory)
    TransformInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoFactory__m_getInstance_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

