; jpackage org.allbinary.game.displayable.canvas
; jclass GameRunnable extends Object implements Runnable
; jfield GameRunnable WAIT FAST waitInMillis
Global GameRunnable__sinit% = 0
Function GameRunnable__clinit%()
    If (GameRunnable__sinit <> 0) Then
        Return 0
    EndIf
    GameRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameRunnable__initFields%(this%)
    GameRunnable__uset_WAIT(this, 240)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameRunnable__uset_FAST(this, 60)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameRunnable__uset_waitInMillis(this, GameRunnable__uget_WAIT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameRunnable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameRunnable__initFields(this)
    Return 0
    Return 0
End Function
Function GameRunnable__new_0%()
    Local this%
    GameRunnable__clinit()
    this = jnew(jcid_GameRunnable, jsize_GameRunnable)
    GameRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameRunnable__m_run_0%(this%)
    jm_process_0(DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameRunnable__m_processLoopSleep_0%(this%)
    Thread__s_sleep_1__hL(GameRunnable__uget_waitInMillis(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

