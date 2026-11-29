; jpackage org.allbinary.game.layer
; jclass LinePathAnimation extends Object
Global LinePathAnimation__sinit% = 0
Global LinePathAnimation__sv_instance% = 0
Function LinePathAnimation__sget_instance%()
    LinePathAnimation__clinit()
    Return LinePathAnimation__sv_instance
    Return 0
End Function
Function LinePathAnimation__sset_instance%(v%)
    LinePathAnimation__clinit()
    LinePathAnimation__sv_instance = v
    Return v
    Return 0
End Function
Function LinePathAnimation__clinit%()
    If (LinePathAnimation__sinit <> 0) Then
        Return 0
    EndIf
    LinePathAnimation__sinit = 1
    Object__clinit()
    LinePathAnimation__sv_instance = LinePathAnimation__new_0()
    Return 0
    Return 0
End Function
Function LinePathAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function LinePathAnimation__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LinePathAnimation__initFields(this)
    Return 0
End Function
Function LinePathAnimation__new_0%()
    Local this%
    LinePathAnimation__clinit()
    this = jnew(jcid_LinePathAnimation, jsize_LinePathAnimation)
    LinePathAnimation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LinePathAnimation__s_getInstance_0%()
    LinePathAnimation__clinit()
    Return LinePathAnimation__sget_instance()
    Return 0
    Return 0
End Function
Function LinePathAnimation__m_paint_4__pOOOO%(this%, p_graphics%, p_point%, p_nextPoint%, p_tiledLayer%)
    Local l_graphics%, l_point%, l_nextPoint%, l_tiledLayer%
    l_graphics = p_graphics
    l_point = p_point
    l_nextPoint = p_nextPoint
    l_tiledLayer = p_tiledLayer
    jm_drawLine_4__hIIII(l_graphics, jm_getX_0(l_nextPoint), jm_getY_0(l_nextPoint), jm_getX_0(l_point), jm_getY_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

