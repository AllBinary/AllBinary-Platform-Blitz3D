; jpackage org.allbinary.game.input
; jclass ScrollMapUpGameInputProcessor extends ScrollMapGameInputProcessor
Global ScrollMapUpGameInputProcessor__sinit% = 0
Function ScrollMapUpGameInputProcessor__clinit%()
    If (ScrollMapUpGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ScrollMapUpGameInputProcessor__sinit = 1
    ScrollMapGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function ScrollMapUpGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollMapUpGameInputProcessor__init_1%(this%, p_scrollMapPlayerGameInput%)
    Local l_scrollMapPlayerGameInput%
    l_scrollMapPlayerGameInput = p_scrollMapPlayerGameInput
    ScrollMapGameInputProcessor__init_1(this, l_scrollMapPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapUpGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function ScrollMapUpGameInputProcessor__new_1%(p_scrollMapPlayerGameInput%)
    Local this%
    ScrollMapUpGameInputProcessor__clinit()
    this = jnew(jcid_ScrollMapUpGameInputProcessor, jsize_ScrollMapUpGameInputProcessor)
    ScrollMapUpGameInputProcessor__init_1(this, p_scrollMapPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollMapUpGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_up_0(ScrollMapUpGameInputProcessor__uget_scrollMapPlayerGameInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

