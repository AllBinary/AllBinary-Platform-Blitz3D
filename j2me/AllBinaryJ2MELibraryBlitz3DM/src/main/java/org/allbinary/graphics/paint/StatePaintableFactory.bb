; jpackage org.allbinary.graphics.paint
; jclass StatePaintableFactory extends Object
Global StatePaintableFactory__sinit% = 0
Global StatePaintableFactory__sv_instance% = 0
Function StatePaintableFactory__sget_instance%()
    StatePaintableFactory__clinit()
    Return StatePaintableFactory__sv_instance
    Return 0
End Function
Function StatePaintableFactory__sset_instance%(v%)
    StatePaintableFactory__clinit()
    StatePaintableFactory__sv_instance = v
    Return v
    Return 0
End Function
Function StatePaintableFactory__clinit%()
    If (StatePaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    StatePaintableFactory__sinit = 1
    Object__clinit()
    StatePaintableFactory__sv_instance = StatePaintable__new_0()
    Return 0
    Return 0
End Function
Function StatePaintableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StatePaintableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return StatePaintableFactory__initFields(this)
    Return 0
End Function
Function StatePaintableFactory__new_0%()
    Local this%
    StatePaintableFactory__clinit()
    this = jnew(jcid_StatePaintableFactory, jsize_StatePaintableFactory)
    StatePaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StatePaintableFactory__s_getInstance_0%()
    StatePaintableFactory__clinit()
    Return StatePaintableFactory__sget_instance()
    Return 0
    Return 0
End Function

