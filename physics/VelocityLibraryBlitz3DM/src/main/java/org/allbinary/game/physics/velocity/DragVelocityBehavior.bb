; jpackage org.allbinary.game.physics.velocity
; jclass DragVelocityBehavior extends VelocityBehaviorBase
Global DragVelocityBehavior__sinit% = 0
Global DragVelocityBehavior__sv_instance% = 0
Function DragVelocityBehavior__sget_instance%()
    DragVelocityBehavior__clinit()
    Return DragVelocityBehavior__sv_instance
    Return 0
End Function
Function DragVelocityBehavior__sset_instance%(v%)
    DragVelocityBehavior__clinit()
    DragVelocityBehavior__sv_instance = v
    Return v
    Return 0
End Function
Function DragVelocityBehavior__clinit%()
    If (DragVelocityBehavior__sinit <> 0) Then
        Return 0
    EndIf
    DragVelocityBehavior__sinit = 1
    VelocityBehaviorBase__clinit()
    DragVelocityBehavior__sv_instance = DragVelocityBehavior__new_0()
    Return 0
    Return 0
End Function
Function DragVelocityBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function DragVelocityBehavior__init_0%(this%)
    VelocityBehaviorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DragVelocityBehavior__initFields(this)
    Return 0
End Function
Function DragVelocityBehavior__new_0%()
    Local this%
    DragVelocityBehavior__clinit()
    this = jnew(jcid_DragVelocityBehavior, jsize_DragVelocityBehavior)
    DragVelocityBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DragVelocityBehavior__m_reduce_3__pOII%(this%, p_velocityProperties%, p_nominator%, p_denominator%)
    Local l_velocityProperties%, l_nominator%, l_denominator%, l_basicDecimal%
    l_velocityProperties = p_velocityProperties
    l_nominator = p_nominator
    l_denominator = p_denominator
    If (jm_getUnscaled_0(jm_getVelocityXBasicDecimalP_0(l_velocityProperties)) <> 0) Then
        l_basicDecimal = jm_getVelocityXBasicDecimalP_0(l_velocityProperties)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_multiplyint_1__hI(l_basicDecimal, l_nominator)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_divideint_1__hI(l_basicDecimal, l_denominator)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getUnscaled_0(jm_getVelocityYBasicDecimalP_0(l_velocityProperties)) <> 0) Then
        l_basicDecimal = jm_getVelocityYBasicDecimalP_0(l_velocityProperties)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_multiplyint_1__hI(l_basicDecimal, l_nominator)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_divideint_1__hI(l_basicDecimal, l_denominator)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DragVelocityBehavior__m_reduceX_3__pOII%(this%, p_velocityProperties%, p_nominator%, p_denominator%)
    Local l_velocityProperties%, l_nominator%, l_denominator%, l_basicDecimal%
    l_velocityProperties = p_velocityProperties
    l_nominator = p_nominator
    l_denominator = p_denominator
    l_basicDecimal = jm_getVelocityXBasicDecimalP_0(l_velocityProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getUnscaled_0(l_basicDecimal) <> 0) Then
        jm_multiplyint_1__hI(l_basicDecimal, l_nominator)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_divideint_1__hI(l_basicDecimal, l_denominator)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DragVelocityBehavior__m_reduceY_3__pOII%(this%, p_velocityProperties%, p_nominator%, p_denominator%)
    Local l_velocityProperties%, l_nominator%, l_denominator%, l_basicDecimal%
    l_velocityProperties = p_velocityProperties
    l_nominator = p_nominator
    l_denominator = p_denominator
    If (jm_getUnscaled_0(jm_getVelocityYBasicDecimalP_0(l_velocityProperties)) <> 0) Then
        l_basicDecimal = jm_getVelocityYBasicDecimalP_0(l_velocityProperties)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_multiplyint_1__hI(l_basicDecimal, l_nominator)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_divideint_1__hI(l_basicDecimal, l_denominator)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

