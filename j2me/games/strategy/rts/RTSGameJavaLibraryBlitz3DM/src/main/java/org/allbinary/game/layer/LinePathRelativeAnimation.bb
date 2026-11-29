; jpackage org.allbinary.game.layer
; jclass LinePathRelativeAnimation extends LinePathAnimation
Global LinePathRelativeAnimation__sinit% = 0
Global LinePathRelativeAnimation__sv_instanceC% = 0
Function LinePathRelativeAnimation__sget_instanceC%()
    LinePathRelativeAnimation__clinit()
    Return LinePathRelativeAnimation__sv_instanceC
    Return 0
End Function
Function LinePathRelativeAnimation__sset_instanceC%(v%)
    LinePathRelativeAnimation__clinit()
    LinePathRelativeAnimation__sv_instanceC = v
    Return v
    Return 0
End Function
Function LinePathRelativeAnimation__clinit%()
    If (LinePathRelativeAnimation__sinit <> 0) Then
        Return 0
    EndIf
    LinePathRelativeAnimation__sinit = 1
    LinePathAnimation__clinit()
    LinePathRelativeAnimation__sv_instanceC = LinePathRelativeAnimation__new_0()
    Return 0
    Return 0
End Function
Function LinePathRelativeAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function LinePathRelativeAnimation__init_0%(this%)
    LinePathAnimation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LinePathRelativeAnimation__initFields(this)
    Return 0
End Function
Function LinePathRelativeAnimation__new_0%()
    Local this%
    LinePathRelativeAnimation__clinit()
    this = jnew(jcid_LinePathRelativeAnimation, jsize_LinePathRelativeAnimation)
    LinePathRelativeAnimation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LinePathRelativeAnimation__s_getInstance_0%()
    LinePathRelativeAnimation__clinit()
    Return LinePathRelativeAnimation__sget_instanceC()
    Return 0
    Return 0
End Function
Function LinePathRelativeAnimation__m_paint_4__pOOOO%(this%, p_graphics%, p_point%, p_nextPoint%, p_tiledLayer%)
    Local l_graphics%, l_point%, l_nextPoint%, l_tiledLayer%
    l_graphics = p_graphics
    l_point = p_point
    l_nextPoint = p_nextPoint
    l_tiledLayer = p_tiledLayer
    jm_drawLine_4__hIIII(l_graphics, (jm_getX_0(l_nextPoint) - jm_getXP_0(l_tiledLayer)), (jm_getY_0(l_nextPoint) - jm_getYP_0(l_tiledLayer)), (jm_getX_0(l_point) - jm_getXP_0(l_tiledLayer)), (jm_getY_0(l_point) - jm_getYP_0(l_tiledLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

