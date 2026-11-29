; jpackage org.allbinary.game.displayable.canvas
; jclass StartIntermissionProcessor extends Processor
; jfield StartIntermissionProcessor logUtil commonStrings gameCanvas WAIT
Global StartIntermissionProcessor__sinit% = 0
Function StartIntermissionProcessor__clinit%()
    If (StartIntermissionProcessor__sinit <> 0) Then
        Return 0
    EndIf
    StartIntermissionProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function StartIntermissionProcessor__initFields%(this%)
    StartIntermissionProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionProcessor__uset_WAIT(this, 5000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartIntermissionProcessor__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionProcessor__initFields(this)
    StartIntermissionProcessor__uset_gameCanvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function StartIntermissionProcessor__new_1%(p_gameCanvas%)
    Local this%
    StartIntermissionProcessor__clinit()
    this = jnew(jcid_StartIntermissionProcessor, jsize_StartIntermissionProcessor)
    StartIntermissionProcessor__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StartIntermissionProcessor__m_process_0%(this%)
    If (jm_isElapsedTNT_1__hL(jm_getTimeDelayHelper_0(jm_getStartIntermissionInterface_0(StartIntermissionProcessor__uget_gameCanvas(this))), StartIntermissionProcessor__uget_WAIT(this)) <> 0) Then
        jm_putF_3__hSOS(StartIntermissionProcessor__uget_logUtil(this), jr_str(jls_843d63760925c0ff), this, jgetf_PROCESS(StartIntermissionProcessor__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setEnabled_1__hZ(jm_getStartIntermissionInterface_0(StartIntermissionProcessor__uget_gameCanvas(this)), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_843d63760925c0ff "Intermission End"

