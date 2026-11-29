; jpackage org.allbinary.input.motion.button
; jclass TouchButtonsPaintableFactory extends Object
Global TouchButtonsPaintableFactory__sinit% = 0
Function TouchButtonsPaintableFactory__clinit%()
    If (TouchButtonsPaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonsPaintableFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonsPaintableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonsPaintableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TouchButtonsPaintableFactory__initFields(this)
    Return 0
End Function
Function TouchButtonsPaintableFactory__new_0%()
    Local this%
    TouchButtonsPaintableFactory__clinit()
    this = jnew(jcid_TouchButtonsPaintableFactory, jsize_TouchButtonsPaintableFactory)
    TouchButtonsPaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonsPaintableFactory__s_getInstance_1__pO%(p_basicColor%)
    Local l_basicColor%
    TouchButtonsPaintableFactory__clinit()
    l_basicColor = p_basicColor
    Return TouchButtonsPaintable__new_1(l_basicColor)
    Return 0
    Return 0
End Function

