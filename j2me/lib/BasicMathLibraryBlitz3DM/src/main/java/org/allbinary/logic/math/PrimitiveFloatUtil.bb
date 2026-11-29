; jpackage org.allbinary.logic.math
; jclass PrimitiveFloatUtil extends Object
Global PrimitiveFloatUtil__sinit% = 0
Function PrimitiveFloatUtil__clinit%()
    If (PrimitiveFloatUtil__sinit <> 0) Then
        Return 0
    EndIf
    PrimitiveFloatUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PrimitiveFloatUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PrimitiveFloatUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PrimitiveFloatUtil__initFields(this)
    Return 0
    Return 0
End Function
Function PrimitiveFloatUtil__new_0%()
    Local this%
    PrimitiveFloatUtil__clinit()
    this = jnew(jcid_PrimitiveFloatUtil, jsize_PrimitiveFloatUtil)
    PrimitiveFloatUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PrimitiveFloatUtil__s_getArrayInstance_0%()
    PrimitiveFloatUtil__clinit()
    Return jr_newArray(0)
    Return 0
    Return 0
End Function

