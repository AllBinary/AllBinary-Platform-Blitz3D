; jpackage org.allbinary.input.motion.button
; jclass NoButtonsTouchInputFactory extends Object
Global NoButtonsTouchInputFactory__sinit% = 0
Global NoButtonsTouchInputFactory__sv_instance% = 0
Function NoButtonsTouchInputFactory__sget_instance%()
    NoButtonsTouchInputFactory__clinit()
    Return NoButtonsTouchInputFactory__sv_instance
    Return 0
End Function
Function NoButtonsTouchInputFactory__sset_instance%(v%)
    NoButtonsTouchInputFactory__clinit()
    NoButtonsTouchInputFactory__sv_instance = v
    Return v
    Return 0
End Function
Function NoButtonsTouchInputFactory__clinit%()
    If (NoButtonsTouchInputFactory__sinit <> 0) Then
        Return 0
    EndIf
    NoButtonsTouchInputFactory__sinit = 1
    Object__clinit()
    NoButtonsTouchInputFactory__sv_instance = BaseTouchInput__new_0()
    Return 0
    Return 0
End Function
Function NoButtonsTouchInputFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoButtonsTouchInputFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoButtonsTouchInputFactory__initFields(this)
    Return 0
End Function
Function NoButtonsTouchInputFactory__new_0%()
    Local this%
    NoButtonsTouchInputFactory__clinit()
    this = jnew(jcid_NoButtonsTouchInputFactory, jsize_NoButtonsTouchInputFactory)
    NoButtonsTouchInputFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoButtonsTouchInputFactory__s_getInstance_0%()
    NoButtonsTouchInputFactory__clinit()
    Return NoButtonsTouchInputFactory__sget_instance()
    Return 0
    Return 0
End Function

