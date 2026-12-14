; jpackage org.allbinary.physics.movement
; jclass XYOscillateVelocityMovement extends BasicConstantVelocityMovement
; jfield XYOscillateVelocityMovement oscillateMin oscillateMax oscillate oscillatePositive
Global XYOscillateVelocityMovement__sinit% = 0
Function XYOscillateVelocityMovement__clinit%()
    If (XYOscillateVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    XYOscillateVelocityMovement__sinit = 1
    BasicConstantVelocityMovement__clinit()
    Return 0
    Return 0
End Function
Function XYOscillateVelocityMovement__initFields%(this%)
    Return 0
    Return 0
End Function
Function XYOscillateVelocityMovement__init_3%(this%, p_speedBasicDecimal%, p_oscillateMin%, p_oscillateMax%)
    Local l_speedBasicDecimal%, l_oscillateMin%, l_oscillateMax%
    l_speedBasicDecimal = p_speedBasicDecimal
    l_oscillateMin = p_oscillateMin
    l_oscillateMax = p_oscillateMax
    BasicConstantVelocityMovement__init_2(this, l_speedBasicDecimal, VelocityProperties__new_2(jm_getUnscaled_0(l_speedBasicDecimal), jm_getUnscaled_0(l_speedBasicDecimal)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XYOscillateVelocityMovement__initFields(this)
    XYOscillateVelocityMovement__uset_oscillateMin(this, l_oscillateMin)
    XYOscillateVelocityMovement__uset_oscillateMax(this, l_oscillateMax)
    Return 0
    Return 0
End Function
Function XYOscillateVelocityMovement__new_3%(p_speedBasicDecimal%, p_oscillateMin%, p_oscillateMax%)
    Local this%
    XYOscillateVelocityMovement__clinit()
    this = jnew(jcid_XYOscillateVelocityMovement, jsize_XYOscillateVelocityMovement)
    XYOscillateVelocityMovement__init_3(this, p_speedBasicDecimal, p_oscillateMin, p_oscillateMax)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XYOscillateVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer(this, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (XYOscillateVelocityMovement__uget_oscillate(this) < XYOscillateVelocityMovement__uget_oscillateMin(this)) Then
        XYOscillateVelocityMovement__uset_oscillatePositive(this, 1)
        jm_addint_1__hI(jm_getVelocityYBasicDecimalP_0(jm_getVelocityProperties_0(this)), 3000)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (XYOscillateVelocityMovement__uget_oscillate(this) > XYOscillateVelocityMovement__uget_oscillateMax(this)) Then
        XYOscillateVelocityMovement__uset_oscillatePositive(this, 0)
        jm_subtractint_1__hI(jm_getVelocityYBasicDecimalP_0(jm_getVelocityProperties_0(this)), 3000)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (XYOscillateVelocityMovement__uget_oscillatePositive(this) <> 0) Then
        XYOscillateVelocityMovement__uset_oscillate(this, (XYOscillateVelocityMovement__uget_oscillate(this) + 1))
        jm_addint_1__hI(jm_getVelocityXBasicDecimalP_0(jm_getVelocityProperties_0(this)), 5000)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        XYOscillateVelocityMovement__uset_oscillate(this, (XYOscillateVelocityMovement__uget_oscillate(this) - 1))
        jm_subtractint_1__hI(jm_getVelocityXBasicDecimalP_0(jm_getVelocityProperties_0(this)), 5000)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

