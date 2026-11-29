; jpackage org.allbinary.game.score
; jclass HighScoresCanvasChangeLevelInputProcessorFactory extends Object implements HighScoresCanvasInputProcessorFactoryInterface
Global HighScoresCanvasChangeLevelInputProcessorFactory__sinit% = 0
Function HighScoresCanvasChangeLevelInputProcessorFactory__clinit%()
    If (HighScoresCanvasChangeLevelInputProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasChangeLevelInputProcessorFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HighScoresCanvasChangeLevelInputProcessorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HighScoresCanvasChangeLevelInputProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HighScoresCanvasChangeLevelInputProcessorFactory__initFields(this)
    Return 0
End Function
Function HighScoresCanvasChangeLevelInputProcessorFactory__new_0%()
    Local this%
    HighScoresCanvasChangeLevelInputProcessorFactory__clinit()
    this = jnew(jcid_HighScoresCanvasChangeLevelInputProcessorFactory, jsize_HighScoresCanvasChangeLevelInputProcessorFactory)
    HighScoresCanvasChangeLevelInputProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresCanvasChangeLevelInputProcessorFactory__m_getInstance_1__pO%(this%, p_highScoresCanvas%)
    Local l_highScoresCanvas%
    l_highScoresCanvas = p_highScoresCanvas
    Return HighScoresCanvasLevelChangeInputProcessor__new_1(l_highScoresCanvas)
    Return 0
    Return 0
End Function

