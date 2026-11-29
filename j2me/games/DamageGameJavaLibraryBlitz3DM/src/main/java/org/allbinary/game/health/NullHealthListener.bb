; jpackage org.allbinary.game.health
; jclass NullHealthListener extends Object implements HealthListenerInterface
Global NullHealthListener__sinit% = 0
Global NullHealthListener__sv_NULL_HEALTH_LISTENER% = 0
Function NullHealthListener__sget_NULL_HEALTH_LISTENER%()
    NullHealthListener__clinit()
    Return NullHealthListener__sv_NULL_HEALTH_LISTENER
    Return 0
End Function
Function NullHealthListener__sset_NULL_HEALTH_LISTENER%(v%)
    NullHealthListener__clinit()
    NullHealthListener__sv_NULL_HEALTH_LISTENER = v
    Return v
    Return 0
End Function
Function NullHealthListener__clinit%()
    If (NullHealthListener__sinit <> 0) Then
        Return 0
    EndIf
    NullHealthListener__sinit = 1
    Object__clinit()
    NullHealthListener__sv_NULL_HEALTH_LISTENER = NullHealthListener__new_0()
    Return 0
    Return 0
End Function
Function NullHealthListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullHealthListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullHealthListener__initFields(this)
    Return 0
End Function
Function NullHealthListener__new_0%()
    Local this%
    NullHealthListener__clinit()
    this = jnew(jcid_NullHealthListener, jsize_NullHealthListener)
    NullHealthListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullHealthListener__m_onHealthChange_0%(this%)
    Return 0
    Return 0
End Function

