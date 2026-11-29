; jpackage org.allbinary.game.behavior.topview
; jclass TopViewGameLayerBehavior extends GameLayerBehavior
; jfield TopViewGameLayerBehavior maxGravityActionIndex isJumpAction isJumpOver isFallingWithoutJumpAttempt gravityActionIndex
Global TopViewGameLayerBehavior__sinit% = 0
Function TopViewGameLayerBehavior__clinit%()
    If (TopViewGameLayerBehavior__sinit <> 0) Then
        Return 0
    EndIf
    TopViewGameLayerBehavior__sinit = 1
    GameLayerBehavior__clinit()
    Return 0
    Return 0
End Function
Function TopViewGameLayerBehavior__initFields%(this%)
    TopViewGameLayerBehavior__uset_isJumpAction(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TopViewGameLayerBehavior__uset_isJumpOver(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TopViewGameLayerBehavior__uset_isFallingWithoutJumpAttempt(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TopViewGameLayerBehavior__uset_gravityActionIndex(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TopViewGameLayerBehavior__init_1%(this%, p_maxGravityActionIndex%)
    Local l_maxGravityActionIndex%
    l_maxGravityActionIndex = p_maxGravityActionIndex
    GameLayerBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TopViewGameLayerBehavior__initFields(this)
    TopViewGameLayerBehavior__uset_maxGravityActionIndex(this, l_maxGravityActionIndex)
    Return 0
    Return 0
End Function
Function TopViewGameLayerBehavior__new_1%(p_maxGravityActionIndex%)
    Local this%
    TopViewGameLayerBehavior__clinit()
    this = jnew(jcid_TopViewGameLayerBehavior, jsize_TopViewGameLayerBehavior)
    TopViewGameLayerBehavior__init_1(this, p_maxGravityActionIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TopViewGameLayerBehavior__m_gravity_0%(this%)
    If (TopViewGameLayerBehavior__uget_gravityActionIndex(this) = 0) Then
        TopViewGameLayerBehavior__uset_gravityActionIndex(this, (TopViewGameLayerBehavior__uget_gravityActionIndex(this) + 1))
        TopViewGameLayerBehavior__uset_isFallingWithoutJumpAttempt(this, 1)
    EndIf
    Return 0
    Return 0
End Function
Function TopViewGameLayerBehavior__m_land_1__pO%(this%, p_velocityProperties%)
    Local l_velocityProperties%
    l_velocityProperties = p_velocityProperties
    jm_setint_1__hI(jm_getVelocityYBasicDecimalP_0(l_velocityProperties), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_landReset_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TopViewGameLayerBehavior__m_landReset_0%(this%)
    TopViewGameLayerBehavior__uset_gravityActionIndex(this, 0)
    TopViewGameLayerBehavior__uset_isFallingWithoutJumpAttempt(this, 0)
    TopViewGameLayerBehavior__uset_isJumpAction(this, 1)
    TopViewGameLayerBehavior__uset_isJumpOver(this, 0)
    Return 0
    Return 0
End Function
Function TopViewGameLayerBehavior__m_up_4__pOOOI%(this%, p_velocityProperties%, p_acceleration%, p_jumpBehavior%, p_accelerationMultiplier%)
    Local l_velocityProperties%, l_acceleration%, l_jumpBehavior%, l_accelerationMultiplier%
    Local l_acceleration2%
    l_velocityProperties = p_velocityProperties
    l_acceleration = p_acceleration
    l_jumpBehavior = p_jumpBehavior
    l_accelerationMultiplier = p_accelerationMultiplier
    If (TopViewGameLayerBehavior__uget_isJumpOver(this) = 0) Then
        If (TopViewGameLayerBehavior__uget_gravityActionIndex(this) < TopViewGameLayerBehavior__uget_maxGravityActionIndex(this)) Then
            l_acceleration2 = ((0 - jm_getForward_0(l_acceleration)) * l_accelerationMultiplier)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_addint_1__hI(jm_getVelocityYBasicDecimalP_0(l_velocityProperties), l_acceleration2)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_limitXYToForwardAndReverseMaxVelocity_0(l_velocityProperties)
            If (jexc <> 0) Then
                Return 0
            EndIf
            TopViewGameLayerBehavior__uset_gravityActionIndex(this, (TopViewGameLayerBehavior__uget_gravityActionIndex(this) + 1))
        Else
        EndIf
    Else
    EndIf
    If (TopViewGameLayerBehavior__uget_isJumpAction(this) <> 0) Then
        jm_process_0(l_jumpBehavior)
        If (jexc <> 0) Then
            Return 0
        EndIf
        TopViewGameLayerBehavior__uset_isJumpAction(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function TopViewGameLayerBehavior__m_inputFrames_1__pO%(this%, p_velocityProperties%)
    Local l_velocityProperties%, jt_0%
    l_velocityProperties = p_velocityProperties
    jt_0 = (TopViewGameLayerBehavior__uget_gravityActionIndex(this) > 0)
    If jt_0 Then
        jt_0 = (jm_getUnscaled_0(jm_getVelocityYBasicDecimalP_0(l_velocityProperties)) > 0)
    EndIf
    If jt_0 Then
        TopViewGameLayerBehavior__uset_isJumpOver(this, 1)
    EndIf
    Return 0
    Return 0
End Function

