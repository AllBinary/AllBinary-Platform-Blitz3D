; jpackage org.allbinary.game.displayable.canvas
; jclass InitGameProcessor extends Processor
; jfield InitGameProcessor gameCanvas
Global InitGameProcessor__sinit% = 0
Function InitGameProcessor__clinit%()
    If (InitGameProcessor__sinit <> 0) Then
        Return 0
    EndIf
    InitGameProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function InitGameProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function InitGameProcessor__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitGameProcessor__initFields(this)
    InitGameProcessor__uset_gameCanvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function InitGameProcessor__new_1%(p_gameCanvas%)
    Local this%
    InitGameProcessor__clinit()
    this = jnew(jcid_InitGameProcessor, jsize_InitGameProcessor)
    InitGameProcessor__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitGameProcessor__m_process_0%(this%)
    If (jm_isInGame_0(ProgressCanvasFactory__s_getInstance_0()) <> 0) Then
        jm_setProcessGameProcessorInit_0(InitGameProcessor__uget_gameCanvas(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

