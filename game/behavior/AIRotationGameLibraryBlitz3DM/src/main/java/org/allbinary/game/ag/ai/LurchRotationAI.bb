; jpackage org.allbinary.game.ag.ai
; jclass LurchRotationAI extends LurchAI
; jfield LurchRotationAI rotationAnimationInterface
Global LurchRotationAI__sinit% = 0
Function LurchRotationAI__clinit%()
    If (LurchRotationAI__sinit <> 0) Then
        Return 0
    EndIf
    LurchRotationAI__sinit = 1
    LurchAI__clinit()
    Return 0
    Return 0
End Function
Function LurchRotationAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function LurchRotationAI__init_2%(this%, p_ownerLayerInterface%, p_gameInput%)
    Local l_ownerLayerInterface%, l_gameInput%, l_rotationAnimationInterfaceCompositeInterface%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    LurchAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LurchRotationAI__initFields(this)
    l_rotationAnimationInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LurchRotationAI__uset_rotationAnimationInterface(this, jm_getRotationAnimationInterface_0(l_rotationAnimationInterfaceCompositeInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LurchRotationAI__new_2%(p_ownerLayerInterface%, p_gameInput%)
    Local this%
    LurchRotationAI__clinit()
    this = jnew(jcid_LurchRotationAI, jsize_LurchRotationAI)
    LurchRotationAI__init_2(this, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LurchRotationAI__m_reverse_0%(this%)
    LurchAI__m_reverse_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LurchRotationAI__m_update_0%(this%)
    Local l_rotationAnimationInterface%, l_angleIncrementInfo%, l_rotationAnimationInterfaceCompositeInterface%
    If (LurchRotationAI__uget_currentRelativeAngle(this) = 0) Then
        l_rotationAnimationInterface = LurchRotationAI__uget_rotationAnimationInterface(this)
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
    ElseIf (LurchRotationAI__uget_currentRelativeAngle(this) = 180) Then
        l_rotationAnimationInterface = LurchRotationAI__uget_rotationAnimationInterface(this)
        l_angleIncrementInfo = jm_getAngleIncrementInfo_0(jm_getAngleInfoP_0(l_rotationAnimationInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rotationAnimationInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setFrame_1__hI(l_rotationAnimationInterfaceCompositeInterface, jm_intValue_0(jgetf_LEFT_FRAME(l_angleIncrementInfo)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

