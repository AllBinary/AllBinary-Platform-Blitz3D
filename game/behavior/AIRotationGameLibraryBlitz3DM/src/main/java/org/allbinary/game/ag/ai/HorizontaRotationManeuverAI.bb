; jpackage org.allbinary.game.ag.ai
; jclass HorizontaRotationManeuverAI extends BasicAI implements ArtificialIntelligenceTransitionInterface
; jfield HorizontaRotationManeuverAI circularIndexUtil currentSpeedDivisor rotationAnimationInterface baseVelocityInterface velocityInterface
Global HorizontaRotationManeuverAI__sinit% = 0
Function HorizontaRotationManeuverAI__clinit%()
    If (HorizontaRotationManeuverAI__sinit <> 0) Then
        Return 0
    EndIf
    HorizontaRotationManeuverAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function HorizontaRotationManeuverAI__initFields%(this%)
    HorizontaRotationManeuverAI__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstanceAt_2__hII(10, Integer__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontaRotationManeuverAI__uset_currentSpeedDivisor(this, 5)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HorizontaRotationManeuverAI__init_2%(this%, p_ownerLayerInterface%, p_gameInput%)
    Local l_ownerLayerInterface%, l_gameInput%, l_rotationAnimationInterfaceCompositeInterface%
    Local l_velocityInterfaceCompositeInterface%, l_rotationAnimationInterface%, l_angleIncrementInfo%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontaRotationManeuverAI__initFields(this)
    l_rotationAnimationInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontaRotationManeuverAI__uset_rotationAnimationInterface(this, jm_getRotationAnimationInterface_0(l_rotationAnimationInterfaceCompositeInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_velocityInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontaRotationManeuverAI__uset_baseVelocityInterface(this, jm_getVelocityProperties_0(l_velocityInterfaceCompositeInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontaRotationManeuverAI__uset_velocityInterface(this, HorizontaRotationManeuverAI__uget_baseVelocityInterface(this))
    l_rotationAnimationInterface = HorizontaRotationManeuverAI__uget_rotationAnimationInterface(this)
    l_angleIncrementInfo = jm_getAngleIncrementInfo_0(jm_getAngleInfoP_0(l_rotationAnimationInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(l_rotationAnimationInterfaceCompositeInterface, jm_intValue_0(jgetf_RIGHT_FRAME(l_angleIncrementInfo)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HorizontaRotationManeuverAI__new_2%(p_ownerLayerInterface%, p_gameInput%)
    Local this%
    HorizontaRotationManeuverAI__clinit()
    this = jnew(jcid_HorizontaRotationManeuverAI, jsize_HorizontaRotationManeuverAI)
    HorizontaRotationManeuverAI__init_2(this, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HorizontaRotationManeuverAI__m_transition_0%(this%)
    Local l_rotationAnimationInterface%, l_angleIncrementInfo%, l_rotationAnimationInterfaceCompositeInterface%
    Local l_allbinaryLayer%
    l_rotationAnimationInterface = HorizontaRotationManeuverAI__uget_rotationAnimationInterface(this)
    l_angleIncrementInfo = jm_getAngleIncrementInfo_0(jm_getAngleInfoP_0(l_rotationAnimationInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rotationAnimationInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(l_rotationAnimationInterfaceCompositeInterface, jm_intValue_0(jgetf_RIGHT_FRAME(l_angleIncrementInfo)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allbinaryLayer = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPosition_3__hIII(l_allbinaryLayer, jm_getXP_0(l_allbinaryLayer), 1, jm_getZP_0(l_allbinaryLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HorizontaRotationManeuverAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_rotationAnimationInterface%, l_angleIncrementInfo%, l_frame%
    Local l_ownerLayerInterface%, jt_0%, l_displayInfo%, jt_1%, l_index%, jt_2%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_rotationAnimationInterface = (HorizontaRotationManeuverAI__uget_rotationAnimationInterface(this))
    l_angleIncrementInfo = jm_getAngleIncrementInfo_0(jm_getAngleInfoP_0(l_rotationAnimationInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_frame = jm_getFrame_0(HorizontaRotationManeuverAI__uget_rotationAnimationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = ((jm_getXP_0(l_ownerLayerInterface) - jm_getWidth_0(l_ownerLayerInterface)) <= 0)
    If jt_0 Then
        jt_0 = (l_frame = jm_intValue_0(jgetf_LEFT_FRAME(l_angleIncrementInfo)))
    EndIf
    If jt_0 Then
        jm_reverse_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drop_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = ((jm_getX2_0(l_ownerLayerInterface) + jm_getWidth_0(l_ownerLayerInterface)) > jm_getLastWidth_0(l_displayInfo))
    If jt_1 Then
        jt_1 = (l_frame = jm_intValue_0(jgetf_RIGHT_FRAME(l_angleIncrementInfo)))
    EndIf
    If jt_1 Then
        jm_reverse_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_accelerate_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drop_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_index = jm_getIndex_0(HorizontaRotationManeuverAI__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_2 = (jirem(l_index, HorizontaRotationManeuverAI__uget_currentSpeedDivisor(this)) = 0)
    If jt_2 Then
        jt_2 = (jirem(l_index, 2) = 0)
    EndIf
    If jt_2 Then
        BasicAI__m_processKeyAI_1__hU(this, Canvas__sget_UP())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_limitMaxXYVelocity_1__hI(HorizontaRotationManeuverAI__uget_velocityInterface(this), jidiv(jm_getMaxForwardVelocity_0(HorizontaRotationManeuverAI__uget_velocityInterface(this)), HorizontaRotationManeuverAI__uget_currentSpeedDivisor(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_next_0(HorizontaRotationManeuverAI__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_frame = jm_intValue_0(jgetf_LEFT_FRAME(l_angleIncrementInfo))) Then
        BasicAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_NUM0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_frame = jm_intValue_0(jgetf_RIGHT_FRAME(l_angleIncrementInfo))) Then
        BasicAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_POUND())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HorizontaRotationManeuverAI__m_reverse_0%(this%)
    Local l_rotationAnimationInterface%, l_angleIncrementInfo%, l_frame%, l_rotationAnimationInterfaceCompositeInterface%
    l_rotationAnimationInterface = HorizontaRotationManeuverAI__uget_rotationAnimationInterface(this)
    l_angleIncrementInfo = jm_getAngleIncrementInfo_0(jm_getAngleInfoP_0(l_rotationAnimationInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_frame = jm_getFrame_0(HorizontaRotationManeuverAI__uget_rotationAnimationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_frame = jm_intValue_0(jgetf_LEFT_FRAME(l_angleIncrementInfo))) Then
        l_rotationAnimationInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setFrame_1__hI(l_rotationAnimationInterfaceCompositeInterface, jm_intValue_0(jgetf_RIGHT_FRAME(l_angleIncrementInfo)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_zero_0(HorizontaRotationManeuverAI__uget_baseVelocityInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_frame = jm_intValue_0(jgetf_RIGHT_FRAME(l_angleIncrementInfo))) Then
        l_rotationAnimationInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setFrame_1__hI(l_rotationAnimationInterfaceCompositeInterface, jm_intValue_0(jgetf_LEFT_FRAME(l_angleIncrementInfo)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_zero_0(HorizontaRotationManeuverAI__uget_baseVelocityInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HorizontaRotationManeuverAI__m_accelerate_0%(this%)
    If (HorizontaRotationManeuverAI__uget_currentSpeedDivisor(this) > 1) Then
        HorizontaRotationManeuverAI__uset_currentSpeedDivisor(this, (HorizontaRotationManeuverAI__uget_currentSpeedDivisor(this) - 1))
    EndIf
    Return 0
    Return 0
End Function
Function HorizontaRotationManeuverAI__m_drop_0%(this%)
    Local l_displayInfo%, l_ownerLayerInterface%, l_y%
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getYP_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((jm_getY2_0(l_ownerLayerInterface) + jm_getHeight_0(l_ownerLayerInterface)) > jm_getLastHeight_0(l_displayInfo)) Then
        l_y = 0
    Else
        l_y = (l_y + (jm_getHeight_0(l_ownerLayerInterface) + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setPosition_3__hIII(l_ownerLayerInterface, jm_getXP_0(l_ownerLayerInterface), l_y, jm_getZP_0(l_ownerLayerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HorizontaRotationManeuverAI__m_getId_0%(this%)
    Return ArtificialIntelligence__sget_AI_ID()
    Return 0
    Return 0
End Function

