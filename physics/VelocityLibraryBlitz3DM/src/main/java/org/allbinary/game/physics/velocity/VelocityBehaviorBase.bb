; jpackage org.allbinary.game.physics.velocity
; jclass VelocityBehaviorBase extends Object
Global VelocityBehaviorBase__sinit% = 0
Function VelocityBehaviorBase__clinit%()
    If (VelocityBehaviorBase__sinit <> 0) Then
        Return 0
    EndIf
    VelocityBehaviorBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VelocityBehaviorBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function VelocityBehaviorBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return VelocityBehaviorBase__initFields(this)
    Return 0
End Function
Function VelocityBehaviorBase__new_0%()
    Local this%
    VelocityBehaviorBase__clinit()
    this = jnew(jcid_VelocityBehaviorBase, jsize_VelocityBehaviorBase)
    VelocityBehaviorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VelocityBehaviorBase__m_reduce_3__pOII%(this%, p_velocityProperties%, p_nominator%, p_denominator%)
    Local l_velocityProperties%, l_nominator%, l_denominator%
    l_velocityProperties = p_velocityProperties
    l_nominator = p_nominator
    l_denominator = p_denominator
    Return 0
    Return 0
End Function
Function VelocityBehaviorBase__m_reduceX_3__pOII%(this%, p_velocityProperties%, p_nominator%, p_denominator%)
    Local l_velocityProperties%, l_nominator%, l_denominator%
    l_velocityProperties = p_velocityProperties
    l_nominator = p_nominator
    l_denominator = p_denominator
    Return 0
    Return 0
End Function
Function VelocityBehaviorBase__m_reduceY_3__pOII%(this%, p_velocityProperties%, p_nominator%, p_denominator%)
    Local l_velocityProperties%, l_nominator%, l_denominator%
    l_velocityProperties = p_velocityProperties
    l_nominator = p_nominator
    l_denominator = p_denominator
    Return 0
    Return 0
End Function

