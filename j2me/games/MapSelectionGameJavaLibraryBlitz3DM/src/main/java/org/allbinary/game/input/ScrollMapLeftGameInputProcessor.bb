; jpackage org.allbinary.game.input
; jclass ScrollMapLeftGameInputProcessor extends ScrollMapGameInputProcessor
Global ScrollMapLeftGameInputProcessor__sinit% = 0
Function ScrollMapLeftGameInputProcessor__clinit%()
    If (ScrollMapLeftGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ScrollMapLeftGameInputProcessor__sinit = 1
    ScrollMapGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function ScrollMapLeftGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollMapLeftGameInputProcessor__init_1%(this%, p_scrollMapPlayerGameInput%)
    Local l_scrollMapPlayerGameInput%
    l_scrollMapPlayerGameInput = p_scrollMapPlayerGameInput
    ScrollMapGameInputProcessor__init_1(this, l_scrollMapPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapLeftGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function ScrollMapLeftGameInputProcessor__new_1%(p_scrollMapPlayerGameInput%)
    Local this%
    ScrollMapLeftGameInputProcessor__clinit()
    this = jnew(jcid_ScrollMapLeftGameInputProcessor, jsize_ScrollMapLeftGameInputProcessor)
    ScrollMapLeftGameInputProcessor__init_1(this, p_scrollMapPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollMapLeftGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_left_0(ScrollMapLeftGameInputProcessor__uget_scrollMapPlayerGameInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

