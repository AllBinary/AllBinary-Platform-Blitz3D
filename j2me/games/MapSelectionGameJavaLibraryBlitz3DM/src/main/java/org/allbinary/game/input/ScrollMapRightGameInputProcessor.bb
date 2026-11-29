; jpackage org.allbinary.game.input
; jclass ScrollMapRightGameInputProcessor extends ScrollMapGameInputProcessor
Global ScrollMapRightGameInputProcessor__sinit% = 0
Function ScrollMapRightGameInputProcessor__clinit%()
    If (ScrollMapRightGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ScrollMapRightGameInputProcessor__sinit = 1
    ScrollMapGameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function ScrollMapRightGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollMapRightGameInputProcessor__init_1%(this%, p_scrollMapPlayerGameInput%)
    Local l_scrollMapPlayerGameInput%
    l_scrollMapPlayerGameInput = p_scrollMapPlayerGameInput
    ScrollMapGameInputProcessor__init_1(this, l_scrollMapPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapRightGameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function ScrollMapRightGameInputProcessor__new_1%(p_scrollMapPlayerGameInput%)
    Local this%
    ScrollMapRightGameInputProcessor__clinit()
    this = jnew(jcid_ScrollMapRightGameInputProcessor, jsize_ScrollMapRightGameInputProcessor)
    ScrollMapRightGameInputProcessor__init_1(this, p_scrollMapPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollMapRightGameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_right_0(ScrollMapRightGameInputProcessor__uget_scrollMapPlayerGameInput(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

