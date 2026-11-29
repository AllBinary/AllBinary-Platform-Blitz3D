; jpackage org.allbinary.game.physics.acceleration
; jclass BasicAccelerationProperties extends Object
; jfield BasicAccelerationProperties forward reverse
Global BasicAccelerationProperties__sinit% = 0
Function BasicAccelerationProperties__clinit%()
    If (BasicAccelerationProperties__sinit <> 0) Then
        Return 0
    EndIf
    BasicAccelerationProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicAccelerationProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicAccelerationProperties__init_2%(this%, p_forward%, p_reverse%)
    Local l_forward%, l_reverse%
    l_forward = p_forward
    l_reverse = p_reverse
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAccelerationProperties__initFields(this)
    jm_setForward_1__hI(this, l_forward)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setReverse_1__hI(this, l_reverse)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicAccelerationProperties__new_2%(p_forward%, p_reverse%)
    Local this%
    BasicAccelerationProperties__clinit()
    this = jnew(jcid_BasicAccelerationProperties, jsize_BasicAccelerationProperties)
    BasicAccelerationProperties__init_2(this, p_forward, p_reverse)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicAccelerationProperties__m_setReverse_1__pI%(this%, p_reverse%)
    Local l_reverse%
    l_reverse = p_reverse
    BasicAccelerationProperties__uset_reverse(this, l_reverse)
    Return 0
    Return 0
End Function
Function BasicAccelerationProperties__m_getReverse_0%(this%)
    Return BasicAccelerationProperties__uget_reverse(this)
    Return 0
    Return 0
End Function
Function BasicAccelerationProperties__m_setForward_1__pI%(this%, p_forward%)
    Local l_forward%
    l_forward = p_forward
    BasicAccelerationProperties__uset_forward(this, l_forward)
    Return 0
    Return 0
End Function
Function BasicAccelerationProperties__m_getForward_0%(this%)
    Return BasicAccelerationProperties__uget_forward(this)
    Return 0
    Return 0
End Function

