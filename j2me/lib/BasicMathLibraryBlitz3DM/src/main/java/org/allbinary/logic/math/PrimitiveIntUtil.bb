; jpackage org.allbinary.logic.math
; jclass PrimitiveIntUtil extends Object
Global PrimitiveIntUtil__sinit% = 0
Function PrimitiveIntUtil__clinit%()
    If (PrimitiveIntUtil__sinit <> 0) Then
        Return 0
    EndIf
    PrimitiveIntUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PrimitiveIntUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function PrimitiveIntUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PrimitiveIntUtil__initFields(this)
    Return 0
    Return 0
End Function
Function PrimitiveIntUtil__new_0%()
    Local this%
    PrimitiveIntUtil__clinit()
    this = jnew(jcid_PrimitiveIntUtil, jsize_PrimitiveIntUtil)
    PrimitiveIntUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PrimitiveIntUtil__s_getArrayInstance_0%()
    PrimitiveIntUtil__clinit()
    Return jgetf_NULL_INT_ARRAY(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function PrimitiveIntUtil__s_getTwoDimensionalArrayInstance_0%()
    PrimitiveIntUtil__clinit()
    Return jgetf_NULL_INT_ARRAY_ARRAY(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

