; jpackage org.allbinary.game.physics.velocity
; jclass VelocityProperties extends BasicVelocityProperties implements VelocityInterface
; jfield VelocityProperties maxForwardVelocity maxReverseVelocity
Global VelocityProperties__sinit% = 0
Global VelocityProperties__sv_NULL_VELOCITY_PROPERTIES% = 0
Function VelocityProperties__sget_NULL_VELOCITY_PROPERTIES%()
    VelocityProperties__clinit()
    Return VelocityProperties__sv_NULL_VELOCITY_PROPERTIES
    Return 0
End Function
Function VelocityProperties__sset_NULL_VELOCITY_PROPERTIES%(v%)
    VelocityProperties__clinit()
    VelocityProperties__sv_NULL_VELOCITY_PROPERTIES = v
    Return v
    Return 0
End Function
Function VelocityProperties__clinit%()
    If (VelocityProperties__sinit <> 0) Then
        Return 0
    EndIf
    VelocityProperties__sinit = 1
    BasicVelocityProperties__clinit()
    VelocityProperties__sv_NULL_VELOCITY_PROPERTIES = VelocityProperties__new_2(0, 0)
    Return 0
    Return 0
End Function
Function VelocityProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function VelocityProperties__init_2%(this%, p_maxForwardVelocity%, p_maxReverseVelocity%)
    Local l_maxForwardVelocity%, l_maxReverseVelocity%
    l_maxForwardVelocity = p_maxForwardVelocity
    l_maxReverseVelocity = p_maxReverseVelocity
    BasicVelocityProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VelocityProperties__initFields(this)
    jm_setMaxForwardVelocity_1__hI(this, l_maxForwardVelocity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxReverseVelocity_1__hI(this, l_maxReverseVelocity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__new_2%(p_maxForwardVelocity%, p_maxReverseVelocity%)
    Local this%
    VelocityProperties__clinit()
    this = jnew(jcid_VelocityProperties, jsize_VelocityProperties)
    VelocityProperties__init_2(this, p_maxForwardVelocity, p_maxReverseVelocity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VelocityProperties__m_getMaxForwardVelocity_0%(this%)
    Return VelocityProperties__uget_maxForwardVelocity(this)
    Return 0
    Return 0
End Function
Function VelocityProperties__m_setMaxForwardVelocity_1__pI%(this%, p_maxForwardVelocity%)
    Local l_maxForwardVelocity%
    l_maxForwardVelocity = p_maxForwardVelocity
    VelocityProperties__uset_maxForwardVelocity(this, l_maxForwardVelocity)
    Return 0
    Return 0
End Function
Function VelocityProperties__m_getMaxReverseVelocity_0%(this%)
    Return VelocityProperties__uget_maxReverseVelocity(this)
    Return 0
    Return 0
End Function
Function VelocityProperties__m_setMaxReverseVelocity_1__pI%(this%, p_maxReverseVelocity%)
    Local l_maxReverseVelocity%
    l_maxReverseVelocity = p_maxReverseVelocity
    VelocityProperties__uset_maxReverseVelocity(this, l_maxReverseVelocity)
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxXYForwardVelocity_0%(this%)
    jm_limitMaxXYVelocity_1__hI(this, jm_getMaxForwardVelocity_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxXYReverseVelocity_0%(this%)
    jm_limitMaxXYVelocity_1__hI(this, jm_getMaxReverseVelocity_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxYForwardVelocity_0%(this%)
    jm_limitMaxYVelocity_1__hI(this, jm_getMaxForwardVelocity_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxYReverseVelocity_0%(this%)
    jm_limitMaxYVelocity_1__hI(this, jm_getMaxReverseVelocity_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxXForwardVelocity_0%(this%)
    jm_limitMaxXVelocity_1__hI(this, jm_getMaxForwardVelocity_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxXReverseVelocity_0%(this%)
    jm_limitMaxXVelocity_1__hI(this, jm_getMaxReverseVelocity_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_isOverXYMaxForwardVelocity_0%(this%)
    Return jm_isOverXYMaxVelocity_1__hI(this, jm_getMaxForwardVelocity_0(this))
    Return 0
    Return 0
End Function
Function VelocityProperties__m_isOverXYMaxReverseVelocity_0%(this%)
    Return jm_isOverXYMaxVelocity_1__hI(this, jm_getMaxReverseVelocity_0(this))
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitXYToForwardAndReverseMaxVelocity_0%(this%)
    jm_limitMaxXYForwardVelocity_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_limitMaxXYReverseVelocity_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxXYVelocity_1__pI%(this%, p_maxVelocity%)
    Local l_maxVelocity%
    l_maxVelocity = p_maxVelocity
    jm_limitMaxXVelocity_1__hI(this, l_maxVelocity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_limitMaxYVelocity_1__hI(this, l_maxVelocity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxPositiveYVelocity_1__pI%(this%, p_maxVelocity%)
    Local l_maxVelocity%
    l_maxVelocity = p_maxVelocity
    If (jm_getUnscaled_0(VelocityProperties__uget_velocityYBasicDecimal(this)) > l_maxVelocity) Then
        jm_setint_1__hI(VelocityProperties__uget_velocityYBasicDecimal(this), l_maxVelocity)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxNegativeYVelocity_1__pI%(this%, p_maxVelocity%)
    Local l_maxVelocity%
    l_maxVelocity = p_maxVelocity
    If (jm_getUnscaled_0(VelocityProperties__uget_velocityYBasicDecimal(this)) < (0 - l_maxVelocity)) Then
        jm_setint_1__hI(VelocityProperties__uget_velocityYBasicDecimal(this), (0 - l_maxVelocity))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxYVelocity_1__pI%(this%, p_maxVelocity%)
    Local l_maxVelocity%
    l_maxVelocity = p_maxVelocity
    jm_limitMaxPositiveYVelocity_1__hI(this, l_maxVelocity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_limitMaxNegativeYVelocity_1__hI(this, l_maxVelocity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_limitMaxXVelocity_1__pI%(this%, p_maxVelocity%)
    Local l_maxVelocity%
    l_maxVelocity = p_maxVelocity
    If (jm_getUnscaled_0(VelocityProperties__uget_velocityXBasicDecimal(this)) > l_maxVelocity) Then
        jm_setint_1__hI(VelocityProperties__uget_velocityXBasicDecimal(this), l_maxVelocity)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getUnscaled_0(VelocityProperties__uget_velocityXBasicDecimal(this)) < (0 - l_maxVelocity)) Then
        jm_setint_1__hI(VelocityProperties__uget_velocityXBasicDecimal(this), (0 - l_maxVelocity))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_isOverXYMaxVelocity_1__pI%(this%, p_maxVelocity%)
    Local l_maxVelocity%
    l_maxVelocity = p_maxVelocity
    If (jm_getUnscaled_0(VelocityProperties__uget_velocityXBasicDecimal(this)) > l_maxVelocity) Then
        Return 1
    EndIf
    If (jm_getUnscaled_0(VelocityProperties__uget_velocityXBasicDecimal(this)) < (0 - l_maxVelocity)) Then
        Return 1
    EndIf
    If (jm_getUnscaled_0(VelocityProperties__uget_velocityYBasicDecimal(this)) > l_maxVelocity) Then
        Return 1
    EndIf
    If (jm_getUnscaled_0(VelocityProperties__uget_velocityYBasicDecimal(this)) < (0 - l_maxVelocity)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function VelocityProperties__m_setVelocityi_3__pLII%(this%, p_magnitude%, p_angle%, p_otherAngle%)
    Local l_magnitude%, l_angle%, l_otherAngle%
    l_magnitude = p_magnitude
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    BasicVelocityProperties__m_setVelocityi_3__hLII(this, l_magnitude, l_angle, l_otherAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_limitXYToForwardAndReverseMaxVelocity_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VelocityProperties__m_addVelocityi_3__pLII%(this%, p_magnitude%, p_angle%, p_otherAngle%)
    Local l_magnitude%, l_angle%, l_otherAngle%
    l_magnitude = p_magnitude
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    BasicVelocityProperties__m_addVelocityi_3__hLII(this, l_magnitude, l_angle, l_otherAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_limitXYToForwardAndReverseMaxVelocity_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

