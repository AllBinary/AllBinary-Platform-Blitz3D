; jpackage org.allbinary.game.displayable.canvas
; jclass EndLevelIntermissionProcessor extends Processor
; jfield EndLevelIntermissionProcessor gameCanvas
Global EndLevelIntermissionProcessor__sinit% = 0
Function EndLevelIntermissionProcessor__clinit%()
    If (EndLevelIntermissionProcessor__sinit <> 0) Then
        Return 0
    EndIf
    EndLevelIntermissionProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function EndLevelIntermissionProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function EndLevelIntermissionProcessor__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EndLevelIntermissionProcessor__initFields(this)
    EndLevelIntermissionProcessor__uset_gameCanvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function EndLevelIntermissionProcessor__new_1%(p_gameCanvas%)
    Local this%
    EndLevelIntermissionProcessor__clinit()
    this = jnew(jcid_EndLevelIntermissionProcessor, jsize_EndLevelIntermissionProcessor)
    EndLevelIntermissionProcessor__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EndLevelIntermissionProcessor__m_process_0%(this%)
    jm_processEndLevelIntermissionGameState_0(EndLevelIntermissionProcessor__uget_gameCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

