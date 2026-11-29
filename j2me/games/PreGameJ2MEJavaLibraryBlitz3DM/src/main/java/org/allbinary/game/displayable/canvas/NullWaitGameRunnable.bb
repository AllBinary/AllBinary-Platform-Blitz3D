; jpackage org.allbinary.game.displayable.canvas
; jclass NullWaitGameRunnable extends GameRunnable
Global NullWaitGameRunnable__sinit% = 0
Global NullWaitGameRunnable__sv_instance% = 0
Function NullWaitGameRunnable__sget_instance%()
    NullWaitGameRunnable__clinit()
    Return NullWaitGameRunnable__sv_instance
    Return 0
End Function
Function NullWaitGameRunnable__sset_instance%(v%)
    NullWaitGameRunnable__clinit()
    NullWaitGameRunnable__sv_instance = v
    Return v
    Return 0
End Function
Function NullWaitGameRunnable__clinit%()
    If (NullWaitGameRunnable__sinit <> 0) Then
        Return 0
    EndIf
    NullWaitGameRunnable__sinit = 1
    GameRunnable__clinit()
    NullWaitGameRunnable__sv_instance = NullWaitGameRunnable__new_0()
    Return 0
    Return 0
End Function
Function NullWaitGameRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullWaitGameRunnable__init_0%(this%)
    GameRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullWaitGameRunnable__initFields(this)
    Return 0
End Function
Function NullWaitGameRunnable__new_0%()
    Local this%
    NullWaitGameRunnable__clinit()
    this = jnew(jcid_NullWaitGameRunnable, jsize_NullWaitGameRunnable)
    NullWaitGameRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullWaitGameRunnable__s_getInstance_0%()
    NullWaitGameRunnable__clinit()
    Return NullWaitGameRunnable__sget_instance()
    Return 0
    Return 0
End Function

