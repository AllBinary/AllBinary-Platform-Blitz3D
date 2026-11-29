; jpackage org.allbinary.game.displayable.canvas
; jclass SaveHighScoreRunnable extends Object implements Runnable
; jfield SaveHighScoreRunnable progressCanvas isLast textBox
Global SaveHighScoreRunnable__sinit% = 0
Function SaveHighScoreRunnable__clinit%()
    If (SaveHighScoreRunnable__sinit <> 0) Then
        Return 0
    EndIf
    SaveHighScoreRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SaveHighScoreRunnable__initFields%(this%)
    SaveHighScoreRunnable__uset_progressCanvas(this, ProgressCanvasFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveHighScoreRunnable__init_2%(this%, p_isLast%, p_textBox%)
    Local l_isLast%, l_textBox%
    l_isLast = p_isLast
    l_textBox = p_textBox
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveHighScoreRunnable__initFields(this)
    SaveHighScoreRunnable__uset_isLast(this, l_isLast)
    SaveHighScoreRunnable__uset_textBox(this, l_textBox)
    Return 0
    Return 0
End Function
Function SaveHighScoreRunnable__new_2%(p_isLast%, p_textBox%)
    Local this%
    SaveHighScoreRunnable__clinit()
    this = jnew(jcid_SaveHighScoreRunnable, jsize_SaveHighScoreRunnable)
    SaveHighScoreRunnable__init_2(this, p_isLast, p_textBox)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SaveHighScoreRunnable__m_run_0%(this%)
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        If (SaveHighScoreRunnable__uget_isLast(this) <> 0) Then
            jm_submit_0(SaveHighScoreRunnable__uget_textBox(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_saveHighScore_0(SaveHighScoreRunnable__uget_textBox(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_a53108f7543b75ad), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_end_0(SaveHighScoreRunnable__uget_progressCanvas(this))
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
; jstr jls_a53108f7543b75ad "run"

