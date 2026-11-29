; jpackage org.allbinary.game.ag.ai
; jclass ScrollOverXImmediateYStopAI extends BasicAI
Global ScrollOverXImmediateYStopAI__sinit% = 0
Function ScrollOverXImmediateYStopAI__clinit%()
    If (ScrollOverXImmediateYStopAI__sinit <> 0) Then
        Return 0
    EndIf
    ScrollOverXImmediateYStopAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function ScrollOverXImmediateYStopAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollOverXImmediateYStopAI__init_2%(this%, p_ownerLayerInterface%, p_gameInput%)
    Local l_ownerLayerInterface%, l_gameInput%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollOverXImmediateYStopAI__initFields(this)
    Return 0
    Return 0
End Function
Function ScrollOverXImmediateYStopAI__new_2%(p_ownerLayerInterface%, p_gameInput%)
    Local this%
    ScrollOverXImmediateYStopAI__clinit()
    this = jnew(jcid_ScrollOverXImmediateYStopAI, jsize_ScrollOverXImmediateYStopAI)
    ScrollOverXImmediateYStopAI__init_2(this, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollOverXImmediateYStopAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_ownerLayerInterface%, l_x%, l_y%, l_x2%, l_y2%, l_width%
    Local l_height%, l_displayInfo%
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
    l_x2 = jm_getX2_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y2 = jm_getY2_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jm_getWidth_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_x2 > jm_getLastWidth_0(l_displayInfo)) Then
        jm_setPosition_3__hIII(l_ownerLayerInterface, 0, l_y, jm_getZP_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_y2 > jm_getLastHeight_0(l_displayInfo)) Then
        jm_setPosition_3__hIII(l_ownerLayerInterface, l_x, (jm_getLastHeight_0(l_displayInfo) - l_height), jm_getZP_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_x < 0) Then
        jm_setPosition_3__hIII(l_ownerLayerInterface, (jm_getLastWidth_0(l_displayInfo) - l_width), l_y, jm_getZP_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_y < 0) Then
        jm_setPosition_3__hIII(l_ownerLayerInterface, l_x, 0, jm_getZP_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

