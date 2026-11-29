; jpackage org.allbinary.game.score
; jclass NoScoreable extends Scoreable
Global NoScoreable__sinit% = 0
Global NoScoreable__sv_SINGLETON% = 0
Function NoScoreable__sget_SINGLETON%()
    NoScoreable__clinit()
    Return NoScoreable__sv_SINGLETON
    Return 0
End Function
Function NoScoreable__sset_SINGLETON%(v%)
    NoScoreable__clinit()
    NoScoreable__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NoScoreable__clinit%()
    If (NoScoreable__sinit <> 0) Then
        Return 0
    EndIf
    NoScoreable__sinit = 1
    Scoreable__clinit()
    NoScoreable__sv_SINGLETON = NoScoreable__new_0()
    Return 0
    Return 0
End Function
Function NoScoreable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoScoreable__s_getInstance_0%()
    NoScoreable__clinit()
    Return NoScoreable__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NoScoreable__init_0%(this%)
    Scoreable__init_1(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoScoreable__initFields(this)
    Return 0
    Return 0
End Function
Function NoScoreable__new_0%()
    Local this%
    NoScoreable__clinit()
    this = jnew(jcid_NoScoreable, jsize_NoScoreable)
    NoScoreable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoScoreable__m_addPoints_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Return 0
    Return 0
End Function
Function NoScoreable__m_removePoints_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Return 0
    Return 0
End Function

