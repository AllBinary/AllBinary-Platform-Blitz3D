; jpackage org.allbinary.game.input
; jclass RTSPlayerLeftGameInputProcessor extends RTSPlayerGameInputProcessor
Global RTSPlayerLeftGameInputProcessor__sinit% = 0
Function RTSPlayerLeftGameInputProcessor__clinit%()
    If (RTSPlayerLeftGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    RTSPlayerLeftGameInputProcessor__sinit = 1
    RTSPlayerGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function RTSPlayerLeftGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function RTSPlayerLeftGameInputProcessor__init_1%(this%, p_rtsPlayerGameInput%)
    Local l_rtsPlayerGameInput%
    l_rtsPlayerGameInput = p_rtsPlayerGameInput
    RTSPlayerGameInputProcessor__init_1(this, l_rtsPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerLeftGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function RTSPlayerLeftGameInputProcessor__new_1%(p_rtsPlayerGameInput%)
    Local this%
    RTSPlayerLeftGameInputProcessor__clinit()
    this = jnew(jcid_RTSPlayerLeftGameInputProcessor, jsize_RTSPlayerLeftGameInputProcessor)
    RTSPlayerLeftGameInputProcessor__init_1(this, p_rtsPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSPlayerLeftGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_left_0(RTSPlayerLeftGameInputProcessor__uget_rtsPlayerGameInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

