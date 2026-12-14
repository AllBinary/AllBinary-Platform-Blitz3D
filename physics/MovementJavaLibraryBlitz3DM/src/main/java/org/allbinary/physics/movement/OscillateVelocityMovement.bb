; jpackage org.allbinary.physics.movement
; jclass OscillateVelocityMovement extends BasicConstantVelocityMovement
; jfield OscillateVelocityMovement oscillateMin oscillateMax oscillate oscillatePositive
Global OscillateVelocityMovement__sinit% = 0
Function OscillateVelocityMovement__clinit%()
    If (OscillateVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    OscillateVelocityMovement__sinit = 1
    BasicConstantVelocityMovement__clinit()
    Return 0
    Return 0
End Function
Function OscillateVelocityMovement__initFields%(this%)
    Return 0
    Return 0
End Function
Function OscillateVelocityMovement__init_3%(this%, p_speedBasicDecimal%, p_oscillateMin%, p_oscillateMax%)
    Local l_speedBasicDecimal%, l_oscillateMin%, l_oscillateMax%
    l_speedBasicDecimal = p_speedBasicDecimal
    l_oscillateMin = p_oscillateMin
    l_oscillateMax = p_oscillateMax
    BasicConstantVelocityMovement__init_2(this, l_speedBasicDecimal, VelocityProperties__new_2(jm_getUnscaled_0(l_speedBasicDecimal), jm_getUnscaled_0(l_speedBasicDecimal)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OscillateVelocityMovement__initFields(this)
    OscillateVelocityMovement__uset_oscillateMin(this, l_oscillateMin)
    OscillateVelocityMovement__uset_oscillateMax(this, l_oscillateMax)
    Return 0
    Return 0
End Function
Function OscillateVelocityMovement__new_3%(p_speedBasicDecimal%, p_oscillateMin%, p_oscillateMax%)
    Local this%
    OscillateVelocityMovement__clinit()
    this = jnew(jcid_OscillateVelocityMovement, jsize_OscillateVelocityMovement)
    OscillateVelocityMovement__init_3(this, p_speedBasicDecimal, p_oscillateMin, p_oscillateMax)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OscillateVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer(this, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (OscillateVelocityMovement__uget_oscillate(this) < OscillateVelocityMovement__uget_oscillateMin(this)) Then
        OscillateVelocityMovement__uset_oscillatePositive(this, 1)
    ElseIf (OscillateVelocityMovement__uget_oscillate(this) > OscillateVelocityMovement__uget_oscillateMax(this)) Then
        OscillateVelocityMovement__uset_oscillatePositive(this, 0)
    EndIf
    If (OscillateVelocityMovement__uget_oscillatePositive(this) <> 0) Then
        OscillateVelocityMovement__uset_oscillate(this, (OscillateVelocityMovement__uget_oscillate(this) + 1))
        jm_addint_1__hI(jm_getVelocityXBasicDecimalP_0(jm_getVelocityProperties_0(this)), 2000)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        OscillateVelocityMovement__uset_oscillate(this, (OscillateVelocityMovement__uget_oscillate(this) - 1))
        jm_subtractint_1__hI(jm_getVelocityXBasicDecimalP_0(jm_getVelocityProperties_0(this)), 2000)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

