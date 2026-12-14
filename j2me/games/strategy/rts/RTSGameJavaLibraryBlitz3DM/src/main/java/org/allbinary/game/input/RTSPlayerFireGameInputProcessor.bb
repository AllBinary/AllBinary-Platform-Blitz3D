; jpackage org.allbinary.game.input
; jclass RTSPlayerFireGameInputProcessor extends RTSPlayerGameInputProcessor
Global RTSPlayerFireGameInputProcessor__sinit% = 0
Function RTSPlayerFireGameInputProcessor__clinit%()
    If (RTSPlayerFireGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    RTSPlayerFireGameInputProcessor__sinit = 1
    RTSPlayerGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function RTSPlayerFireGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function RTSPlayerFireGameInputProcessor__init_1%(this%, p_rtsPlayerGameInput%)
    Local l_rtsPlayerGameInput%
    l_rtsPlayerGameInput = p_rtsPlayerGameInput
    RTSPlayerGameInputProcessor__init_1(this, l_rtsPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerFireGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function RTSPlayerFireGameInputProcessor__new_1%(p_rtsPlayerGameInput%)
    Local this%
    RTSPlayerFireGameInputProcessor__clinit()
    this = jnew(jcid_RTSPlayerFireGameInputProcessor, jsize_RTSPlayerFireGameInputProcessor)
    RTSPlayerFireGameInputProcessor__init_1(this, p_rtsPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSPlayerFireGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_addForRemoval_1__hO__xGameKeyEvent(RTSPlayerFireGameInputProcessor__uget_rtsPlayerGameInput(this), l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

