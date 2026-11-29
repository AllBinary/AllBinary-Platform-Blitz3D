; jpackage org.allbinary.input.motion.button
; jclass TouchScreenTypeFactory extends Object
Global TouchScreenTypeFactory__sinit% = 0
Global TouchScreenTypeFactory__sv_instance% = 0
Function TouchScreenTypeFactory__sget_instance%()
    TouchScreenTypeFactory__clinit()
    Return TouchScreenTypeFactory__sv_instance
    Return 0
End Function
Function TouchScreenTypeFactory__sset_instance%(v%)
    TouchScreenTypeFactory__clinit()
    TouchScreenTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TouchScreenTypeFactory__clinit%()
    If (TouchScreenTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchScreenTypeFactory__sinit = 1
    Object__clinit()
    TouchScreenTypeFactory__sv_instance = TouchScreenTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function TouchScreenTypeFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchScreenTypeFactory__s_getInstance_0%()
    TouchScreenTypeFactory__clinit()
    Return TouchScreenTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TouchScreenTypeFactory__init_0%(this%)
    Local l_touchScreenFactory%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchScreenTypeFactory__initFields(this)
    l_touchScreenFactory = TouchScreenFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTouch_1__hZ(l_touchScreenFactory, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchScreenTypeFactory__new_0%()
    Local this%
    TouchScreenTypeFactory__clinit()
    this = jnew(jcid_TouchScreenTypeFactory, jsize_TouchScreenTypeFactory)
    TouchScreenTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

