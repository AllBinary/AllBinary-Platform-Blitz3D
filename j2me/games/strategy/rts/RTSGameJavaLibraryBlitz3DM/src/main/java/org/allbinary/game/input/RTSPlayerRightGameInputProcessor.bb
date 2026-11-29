; jpackage org.allbinary.game.input
; jclass RTSPlayerRightGameInputProcessor extends RTSPlayerGameInputProcessor
Global RTSPlayerRightGameInputProcessor__sinit% = 0
Function RTSPlayerRightGameInputProcessor__clinit%()
    If (RTSPlayerRightGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    RTSPlayerRightGameInputProcessor__sinit = 1
    RTSPlayerGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function RTSPlayerRightGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function RTSPlayerRightGameInputProcessor__init_1%(this%, p_rtsPlayerGameInput%)
    Local l_rtsPlayerGameInput%
    l_rtsPlayerGameInput = p_rtsPlayerGameInput
    RTSPlayerGameInputProcessor__init_1(this, l_rtsPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerRightGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function RTSPlayerRightGameInputProcessor__new_1%(p_rtsPlayerGameInput%)
    Local this%
    RTSPlayerRightGameInputProcessor__clinit()
    this = jnew(jcid_RTSPlayerRightGameInputProcessor, jsize_RTSPlayerRightGameInputProcessor)
    RTSPlayerRightGameInputProcessor__init_1(this, p_rtsPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSPlayerRightGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_right_0(RTSPlayerRightGameInputProcessor__uget_rtsPlayerGameInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

