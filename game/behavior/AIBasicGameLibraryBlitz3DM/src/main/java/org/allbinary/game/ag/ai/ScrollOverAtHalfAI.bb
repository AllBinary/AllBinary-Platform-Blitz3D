; jpackage org.allbinary.game.ag.ai
; jclass ScrollOverAtHalfAI extends BasicAI
Global ScrollOverAtHalfAI__sinit% = 0
Function ScrollOverAtHalfAI__clinit%()
    If (ScrollOverAtHalfAI__sinit <> 0) Then
        Return 0
    EndIf
    ScrollOverAtHalfAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function ScrollOverAtHalfAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollOverAtHalfAI__init_2%(this%, p_ownerLayerInterface%, p_gameInput%)
    Local l_ownerLayerInterface%, l_gameInput%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollOverAtHalfAI__initFields(this)
    Return 0
    Return 0
End Function
Function ScrollOverAtHalfAI__new_2%(p_ownerLayerInterface%, p_gameInput%)
    Local this%
    ScrollOverAtHalfAI__clinit()
    this = jnew(jcid_ScrollOverAtHalfAI, jsize_ScrollOverAtHalfAI)
    ScrollOverAtHalfAI__init_2(this, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollOverAtHalfAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_ownerLayerInterface%, l_x%, l_y%, l_halfWidth%, l_halfHeight%
    Local l_displayInfo%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x = jm_getXP_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getYP_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = jm_getHalfWidth_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfHeight = jm_getHalfHeight_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_x > (jm_getLastWidth_0(l_displayInfo) - l_halfWidth)) Then
        jm_setPosition_3__hIII(l_ownerLayerInterface, (l_halfWidth + 1), l_y, jm_getZP_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_y > (jm_getLastHeight_0(l_displayInfo) - l_halfHeight)) Then
        jm_setPosition_3__hIII(l_ownerLayerInterface, l_x, (l_halfHeight + 1), jm_getZP_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_x < (0 - l_halfWidth)) Then
        jm_setPosition_3__hIII(l_ownerLayerInterface, (jm_getLastWidth_0(l_displayInfo) - l_halfWidth), l_y, jm_getZP_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_y < (0 - l_halfHeight)) Then
        jm_setPosition_3__hIII(l_ownerLayerInterface, l_x, (jm_getLastHeight_0(l_displayInfo) - l_halfHeight), jm_getZP_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

