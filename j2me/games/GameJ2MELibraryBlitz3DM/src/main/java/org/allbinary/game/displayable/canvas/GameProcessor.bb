; jpackage org.allbinary.game.displayable.canvas
; jclass GameProcessor extends Processor
; jfield GameProcessor gameCanvas
Global GameProcessor__sinit% = 0
Function GameProcessor__clinit%()
    If (GameProcessor__sinit <> 0) Then
        Return 0
    EndIf
    GameProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function GameProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameProcessor__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameProcessor__initFields(this)
    GameProcessor__uset_gameCanvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function GameProcessor__new_1%(p_gameCanvas%)
    Local this%
    GameProcessor__clinit()
    this = jnew(jcid_GameProcessor, jsize_GameProcessor)
    GameProcessor__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameProcessor__m_process_0%(this%)
    jm_processPlayingGame_0(GameProcessor__uget_gameCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

