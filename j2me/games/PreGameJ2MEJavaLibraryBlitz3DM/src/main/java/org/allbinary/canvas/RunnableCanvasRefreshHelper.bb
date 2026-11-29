; jpackage org.allbinary.canvas
; jclass RunnableCanvasRefreshHelper extends Processor
; jfield RunnableCanvasRefreshHelper runnableCanvas
Global RunnableCanvasRefreshHelper__sinit% = 0
Function RunnableCanvasRefreshHelper__clinit%()
    If (RunnableCanvasRefreshHelper__sinit <> 0) Then
        Return 0
    EndIf
    RunnableCanvasRefreshHelper__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function RunnableCanvasRefreshHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function RunnableCanvasRefreshHelper__init_1%(this%, p_runnableCanvas%)
    Local l_runnableCanvas%
    l_runnableCanvas = p_runnableCanvas
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvasRefreshHelper__initFields(this)
    RunnableCanvasRefreshHelper__uset_runnableCanvas(this, l_runnableCanvas)
    Return 0
    Return 0
End Function
Function RunnableCanvasRefreshHelper__new_1%(p_runnableCanvas%)
    Local this%
    RunnableCanvasRefreshHelper__clinit()
    this = jnew(jcid_RunnableCanvasRefreshHelper, jsize_RunnableCanvasRefreshHelper)
    RunnableCanvasRefreshHelper__init_1(this, p_runnableCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RunnableCanvasRefreshHelper__m_process_0%(this%)
    jm_repaint_0(RunnableCanvasRefreshHelper__uget_runnableCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

