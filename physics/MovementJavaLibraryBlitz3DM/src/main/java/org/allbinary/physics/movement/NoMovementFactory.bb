; jpackage org.allbinary.physics.movement
; jclass NoMovementFactory extends Object
; jfield NoMovementFactory movement
Global NoMovementFactory__sinit% = 0
Global NoMovementFactory__sv_instance% = 0
Function NoMovementFactory__sget_instance%()
    NoMovementFactory__clinit()
    Return NoMovementFactory__sv_instance
    Return 0
End Function
Function NoMovementFactory__sset_instance%(v%)
    NoMovementFactory__clinit()
    NoMovementFactory__sv_instance = v
    Return v
    Return 0
End Function
Function NoMovementFactory__clinit%()
    If (NoMovementFactory__sinit <> 0) Then
        Return 0
    EndIf
    NoMovementFactory__sinit = 1
    Object__clinit()
    NoMovementFactory__sv_instance = NoMovementFactory__new_0()
    Return 0
    Return 0
End Function
Function NoMovementFactory__initFields%(this%)
    NoMovementFactory__uset_movement(this, Movement__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoMovementFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoMovementFactory__initFields(this)
    Return 0
End Function
Function NoMovementFactory__new_0%()
    Local this%
    NoMovementFactory__clinit()
    this = jnew(jcid_NoMovementFactory, jsize_NoMovementFactory)
    NoMovementFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoMovementFactory__s_getInstance_0%()
    NoMovementFactory__clinit()
    Return NoMovementFactory__sget_instance()
    Return 0
    Return 0
End Function
Function NoMovementFactory__m_getMovmentInstance_0%(this%)
    Return NoMovementFactory__uget_movement(this)
    Return 0
    Return 0
End Function

