; jpackage org.allbinary.game.graphics.hud
; jclass HudGraphicsPosition extends Object
; jfield HudGraphicsPosition anchor point
Global HudGraphicsPosition__sinit% = 0
Global HudGraphicsPosition__sv_NULL_HUD_GRAPHICS_POSITION% = 0
Function HudGraphicsPosition__sget_NULL_HUD_GRAPHICS_POSITION%()
    HudGraphicsPosition__clinit()
    Return HudGraphicsPosition__sv_NULL_HUD_GRAPHICS_POSITION
    Return 0
End Function
Function HudGraphicsPosition__sset_NULL_HUD_GRAPHICS_POSITION%(v%)
    HudGraphicsPosition__clinit()
    HudGraphicsPosition__sv_NULL_HUD_GRAPHICS_POSITION = v
    Return v
    Return 0
End Function
Function HudGraphicsPosition__clinit%()
    If (HudGraphicsPosition__sinit <> 0) Then
        Return 0
    EndIf
    HudGraphicsPosition__sinit = 1
    Object__clinit()
    HudGraphicsPosition__sv_NULL_HUD_GRAPHICS_POSITION = HudGraphicsPosition__new_2(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), 9)
    Return 0
    Return 0
End Function
Function HudGraphicsPosition__initFields%(this%)
    HudGraphicsPosition__uset_point(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HudGraphicsPosition__init_2%(this%, p_point%, p_anchor%)
    Local l_point%, l_anchor%
    l_point = p_point
    l_anchor = p_anchor
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HudGraphicsPosition__initFields(this)
    jm_setAnchor_1__hI(this, l_anchor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPoint_1__hO__xGPoint(this, l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HudGraphicsPosition__new_2%(p_point%, p_anchor%)
    Local this%
    HudGraphicsPosition__clinit()
    this = jnew(jcid_HudGraphicsPosition, jsize_HudGraphicsPosition)
    HudGraphicsPosition__init_2(this, p_point, p_anchor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HudGraphicsPosition__m_getAnchor_0%(this%)
    Return HudGraphicsPosition__uget_anchor(this)
    Return 0
    Return 0
End Function
Function HudGraphicsPosition__m_setAnchor_1__pI%(this%, p_anchor%)
    Local l_anchor%
    l_anchor = p_anchor
    HudGraphicsPosition__uset_anchor(this, l_anchor)
    Return 0
    Return 0
End Function
Function HudGraphicsPosition__m_getPoint_0%(this%)
    Return HudGraphicsPosition__uget_point(this)
    Return 0
    Return 0
End Function
Function HudGraphicsPosition__m_setPoint_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    HudGraphicsPosition__uset_point(this, l_point)
    Return 0
    Return 0
End Function

