; jpackage org.allbinary.game.input
; jclass NoPlayerGameInput extends PlayerGameInput
Global NoPlayerGameInput__sinit% = 0
Global NoPlayerGameInput__sv_SINGLETON% = 0
Function NoPlayerGameInput__sget_SINGLETON%()
    NoPlayerGameInput__clinit()
    Return NoPlayerGameInput__sv_SINGLETON
    Return 0
End Function
Function NoPlayerGameInput__sset_SINGLETON%(v%)
    NoPlayerGameInput__clinit()
    NoPlayerGameInput__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NoPlayerGameInput__clinit%()
    If (NoPlayerGameInput__sinit <> 0) Then
        Return 0
    EndIf
    NoPlayerGameInput__sinit = 1
    PlayerGameInput__clinit()
    NoPlayerGameInput__sv_SINGLETON = NoPlayerGameInput__new_0()
    Return 0
    Return 0
End Function
Function NoPlayerGameInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoPlayerGameInput__s_getInstance_0%()
    NoPlayerGameInput__clinit()
    Return NoPlayerGameInput__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NoPlayerGameInput__init_0%(this%)
    PlayerGameInput__init_3(this, BasicArrayListD__new_0(), BasicArrayListD__new_0(), ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoPlayerGameInput__initFields(this)
    Return 0
    Return 0
End Function
Function NoPlayerGameInput__new_0%()
    Local this%
    NoPlayerGameInput__clinit()
    this = jnew(jcid_NoPlayerGameInput, jsize_NoPlayerGameInput)
    NoPlayerGameInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoPlayerGameInput__m_onDownGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function NoPlayerGameInput__m_onUpGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function

