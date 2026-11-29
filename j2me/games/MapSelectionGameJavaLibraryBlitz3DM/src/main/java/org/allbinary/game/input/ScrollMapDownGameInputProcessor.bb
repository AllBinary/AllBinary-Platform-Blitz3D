; jpackage org.allbinary.game.input
; jclass ScrollMapDownGameInputProcessor extends ScrollMapGameInputProcessor
Global ScrollMapDownGameInputProcessor__sinit% = 0
Function ScrollMapDownGameInputProcessor__clinit%()
    If (ScrollMapDownGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ScrollMapDownGameInputProcessor__sinit = 1
    ScrollMapGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function ScrollMapDownGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollMapDownGameInputProcessor__init_1%(this%, p_scrollMapPlayerGameInput%)
    Local l_scrollMapPlayerGameInput%
    l_scrollMapPlayerGameInput = p_scrollMapPlayerGameInput
    ScrollMapGameInputProcessor__init_1(this, l_scrollMapPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapDownGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function ScrollMapDownGameInputProcessor__new_1%(p_scrollMapPlayerGameInput%)
    Local this%
    ScrollMapDownGameInputProcessor__clinit()
    this = jnew(jcid_ScrollMapDownGameInputProcessor, jsize_ScrollMapDownGameInputProcessor)
    ScrollMapDownGameInputProcessor__init_1(this, p_scrollMapPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollMapDownGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_down_0(ScrollMapDownGameInputProcessor__uget_scrollMapPlayerGameInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

