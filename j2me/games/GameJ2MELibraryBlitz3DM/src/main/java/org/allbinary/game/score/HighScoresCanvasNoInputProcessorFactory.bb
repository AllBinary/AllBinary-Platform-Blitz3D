; jpackage org.allbinary.game.score
; jclass HighScoresCanvasNoInputProcessorFactory extends Object implements HighScoresCanvasInputProcessorFactoryInterface
Global HighScoresCanvasNoInputProcessorFactory__sinit% = 0
Function HighScoresCanvasNoInputProcessorFactory__clinit%()
    If (HighScoresCanvasNoInputProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresCanvasNoInputProcessorFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HighScoresCanvasNoInputProcessorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HighScoresCanvasNoInputProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HighScoresCanvasNoInputProcessorFactory__initFields(this)
    Return 0
End Function
Function HighScoresCanvasNoInputProcessorFactory__new_0%()
    Local this%
    HighScoresCanvasNoInputProcessorFactory__clinit()
    this = jnew(jcid_HighScoresCanvasNoInputProcessorFactory, jsize_HighScoresCanvasNoInputProcessorFactory)
    HighScoresCanvasNoInputProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresCanvasNoInputProcessorFactory__m_getInstance_1__pO%(this%, p_highScoresCanvas%)
    Local l_highScoresCanvas%
    l_highScoresCanvas = p_highScoresCanvas
    Return HighScoresCanvasInputProcessor__new_1(l_highScoresCanvas)
    Return 0
    Return 0
End Function

