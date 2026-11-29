; jpackage org.allbinary.graphics.color
; jclass BasicColorUtilFactory extends Object
Global BasicColorUtilFactory__sinit% = 0
Function BasicColorUtilFactory__clinit%()
    If (BasicColorUtilFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicColorUtilFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicColorUtilFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicColorUtilFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicColorUtilFactory__initFields(this)
    Return 0
End Function
Function BasicColorUtilFactory__new_0%()
    Local this%
    BasicColorUtilFactory__clinit()
    this = jnew(jcid_BasicColorUtilFactory, jsize_BasicColorUtilFactory)
    BasicColorUtilFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicColorUtilFactory__s_getInstance_0%()
    BasicColorUtilFactory__clinit()
    Return BasicColorUtil__s_getInstance_0()
    Return 0
    Return 0
End Function

