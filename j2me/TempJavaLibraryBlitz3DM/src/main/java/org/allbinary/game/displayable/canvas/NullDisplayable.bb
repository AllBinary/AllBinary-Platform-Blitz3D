; jpackage org.allbinary.game.displayable.canvas
; jclass NullDisplayable extends Canvas
Global NullDisplayable__sinit% = 0
Global NullDisplayable__sv_SINGLETON% = 0
Function NullDisplayable__sget_SINGLETON%()
    NullDisplayable__clinit()
    Return NullDisplayable__sv_SINGLETON
    Return 0
End Function
Function NullDisplayable__sset_SINGLETON%(v%)
    NullDisplayable__clinit()
    NullDisplayable__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NullDisplayable__clinit%()
    If (NullDisplayable__sinit <> 0) Then
        Return 0
    EndIf
    NullDisplayable__sinit = 1
    Canvas__clinit()
    NullDisplayable__sv_SINGLETON = NullDisplayable__new_0()
    Return 0
    Return 0
End Function
Function NullDisplayable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullDisplayable__s_getInstance_0%()
    NullDisplayable__clinit()
    Return NullDisplayable__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function NullDisplayable__init_0%(this%)
    Canvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullDisplayable__initFields(this)
    Return 0
    Return 0
End Function
Function NullDisplayable__new_0%()
    Local this%
    NullDisplayable__clinit()
    this = jnew(jcid_NullDisplayable, jsize_NullDisplayable)
    NullDisplayable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullDisplayable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

