; jpackage org.allbinary.game.ag.ai.tactical
; jclass LurchAI extends BasicAI
; jfield LurchAI currentRelativeAngle currentSpeed
Global LurchAI__sinit% = 0
Function LurchAI__clinit%()
    If (LurchAI__sinit <> 0) Then
        Return 0
    EndIf
    LurchAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function LurchAI__initFields%(this%)
    LurchAI__uset_currentRelativeAngle(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LurchAI__init_2%(this%, p_ownerLayerInterface%, p_gameInput%)
    Local l_ownerLayerInterface%, l_gameInput%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LurchAI__initFields(this)
    Return 0
    Return 0
End Function
Function LurchAI__new_2%(p_ownerLayerInterface%, p_gameInput%)
    Local this%
    LurchAI__clinit()
    this = jnew(jcid_LurchAI, jsize_LurchAI)
    LurchAI__init_2(this, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LurchAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_ownerLayerInterface%, l_x%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (LurchAI__uget_currentSpeed(this) = ($FFFFFFFF)) Then
        LurchAI__uset_currentSpeed(this, 5)
    Else
        LurchAI__uset_currentSpeed(this, ($FFFFFFFF))
    EndIf
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x = jm_getXP_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((jm_getXP_0(l_ownerLayerInterface) - LurchAI__uget_currentSpeed(this)) <= 0) Then
        jm_reverse_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drop_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If ((jm_getX2_0(l_ownerLayerInterface) + LurchAI__uget_currentSpeed(this)) > jm_getLastWidth_0(DisplayInfoSingleton__s_getInstance_0())) Then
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
    If (LurchAI__uget_currentRelativeAngle(this) = 0) Then
        l_x = (l_x + LurchAI__uget_currentSpeed(this))
    ElseIf (LurchAI__uget_currentRelativeAngle(this) = 180) Then
        l_x = (l_x - LurchAI__uget_currentSpeed(this))
    EndIf
    jm_setPosition_3__hIII(l_ownerLayerInterface, l_x, jm_getYP_0(l_ownerLayerInterface), jm_getZP_0(l_ownerLayerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (LurchAI__uget_currentRelativeAngle(this) = 0) Then
        BasicAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_NUM0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (LurchAI__uget_currentRelativeAngle(this) = 180) Then
        BasicAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_POUND())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LurchAI__m_reverse_0%(this%)
    If (LurchAI__uget_currentRelativeAngle(this) = 180) Then
        LurchAI__uset_currentRelativeAngle(this, 0)
    ElseIf (LurchAI__uget_currentRelativeAngle(this) = 0) Then
        LurchAI__uset_currentRelativeAngle(this, 180)
    EndIf
    Return 0
    Return 0
End Function
Function LurchAI__m_accelerate_0%(this%)
    If (LurchAI__uget_currentSpeed(this) < 20) Then
        LurchAI__uset_currentSpeed(this, (LurchAI__uget_currentSpeed(this) + 1))
    EndIf
    Return 0
    Return 0
End Function
Function LurchAI__m_drop_0%(this%)
    Local l_ownerLayerInterface%, l_y%
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getYP_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((jm_getY2_0(l_ownerLayerInterface) + jm_getHeight_0(l_ownerLayerInterface)) > jm_getLastHeight_0(DisplayInfoSingleton__s_getInstance_0())) Then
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

