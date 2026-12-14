; jpackage org.allbinary.game.score.displayable
; jclass HighScoreRunnable extends ARunnable
; jfield HighScoreRunnable highScoresCanvas
Global HighScoreRunnable__sinit% = 0
Function HighScoreRunnable__clinit%()
    If (HighScoreRunnable__sinit <> 0) Then
        Return 0
    EndIf
    HighScoreRunnable__sinit = 1
    ARunnable__clinit()
    Return 0
    Return 0
End Function
Function HighScoreRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function HighScoreRunnable__init_1%(this%, p_highScoresCanvas%)
    Local l_highScoresCanvas%
    l_highScoresCanvas = p_highScoresCanvas
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreRunnable__initFields(this)
    HighScoreRunnable__uset_highScoresCanvas(this, l_highScoresCanvas)
    Return 0
    Return 0
End Function
Function HighScoreRunnable__new_1%(p_highScoresCanvas%)
    Local this%
    HighScoreRunnable__clinit()
    this = jnew(jcid_HighScoreRunnable, jsize_HighScoreRunnable)
    HighScoreRunnable__init_1(this, p_highScoresCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoreRunnable__m_run_0%(this%)
    Local l_commonStrings%, l_logUtil%, l_highScoresCanvas%, l_isHTML%, l_stringMaker%, l_systemWrapper%
    Local l_currentTimeMillis%, jt_0%, l_e%
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_highScoresCanvas = HighScoreRunnable__uget_highScoresCanvas(this)
    Repeat
        l_isHTML = J2MEUtil__s_isHTML_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_isHTML = 0) Then
            While (jgetf_hasPainted(l_highScoresCanvas) = 0)
            Wend
            jsetf_hasPainted(l_highScoresCanvas, 0)
        EndIf
        l_stringMaker = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_systemWrapper = ABSystemWrapper__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_currentTimeMillis = jm_currentTimeMillis_0(l_systemWrapper)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(l_logUtil, jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(l_stringMaker, jr_str(jls_8c1175fc89c96bcc)), l_currentTimeMillis)), this, jgetf_RUN(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onChangeRepaint_1__hO__xHighScoresCanvas(jgetf_repaintBehavior(l_highScoresCanvas), l_highScoresCanvas)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_isHTML = 0) Then
            While (jgetf_hasPainted(l_highScoresCanvas) = 0)
            Wend
        EndIf
        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(l_logUtil, jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(l_stringMaker, jr_str(jls_d934a15e2ca473bb)), l_currentTimeMillis)), this, jgetf_RUN(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_executeUpdate_0(l_highScoresCanvas)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_8c1175fc89c96bcc "HighScoresCanvas - Request repaint to be sure: "
; jstr jls_d934a15e2ca473bb "HighScoresCanvas - Now that the canvas has completed repaint go ahead and fetch the scores: "

