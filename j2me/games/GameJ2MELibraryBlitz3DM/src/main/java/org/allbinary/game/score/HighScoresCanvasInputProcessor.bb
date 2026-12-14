; jpackage org.allbinary.game.score
; jclass HighScoresCanvasInputProcessor extends PlayerGameInput
; jfield HighScoresCanvasInputProcessor highScoresCanvas
Global HighScoresCanvasInputProcessor__sinit% = 0
Function HighScoresCanvasInputProcessor__clinit%()
    If (HighScoresCanvasInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasInputProcessor__sinit = 1
    PlayerGameInput__clinit()
    Return 0
    Return 0
End Function
Function HighScoresCanvasInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function HighScoresCanvasInputProcessor__init_1%(this%, p_highScoresCanvas%)
    Local l_highScoresCanvas%
    l_highScoresCanvas = p_highScoresCanvas
    PlayerGameInput__init_3(this, BasicArrayListD__new_0(), BasicArrayListD__new_0(), ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasInputProcessor__initFields(this)
    HighScoresCanvasInputProcessor__uset_highScoresCanvas(this, l_highScoresCanvas)
    Return 0
    Return 0
End Function
Function HighScoresCanvasInputProcessor__new_1%(p_highScoresCanvas%)
    Local this%
    HighScoresCanvasInputProcessor__clinit()
    this = jnew(jcid_HighScoresCanvasInputProcessor, jsize_HighScoresCanvasInputProcessor)
    HighScoresCanvasInputProcessor__init_1(this, p_highScoresCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresCanvasInputProcessor__m_open_0%(this%)
    Return 0
    Return 0
End Function
Function HighScoresCanvasInputProcessor__m_close_0%(this%)
    Return 0
    Return 0
End Function
Function HighScoresCanvasInputProcessor__m_onPressGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    PlayerGameInput__m_onPressGameKeyEvent_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvasInputProcessor__m_onDownGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    PlayerGameInput__m_onDownGameKeyEvent_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvasInputProcessor__m_onUpGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    PlayerGameInput__m_onUpGameKeyEvent_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvasInputProcessor__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function HighScoresCanvasInputProcessor__m_getHighScoresCanvas_0%(this%)
    Return HighScoresCanvasInputProcessor__uget_highScoresCanvas(this)
    Return 0
    Return 0
End Function

