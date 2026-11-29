; jpackage org.allbinary.graphics.paint
; jclass StringLocationPaintable extends LocationPaintable
; jfield StringLocationPaintable value
Global StringLocationPaintable__sinit% = 0
Function StringLocationPaintable__clinit%()
    If (StringLocationPaintable__sinit <> 0) Then
        Return 0
    EndIf
    StringLocationPaintable__sinit = 1
    LocationPaintable__clinit()
    Return 0
    Return 0
End Function
Function StringLocationPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function StringLocationPaintable__init_1%(this%, p_value%)
    Local l_value%
    l_value = p_value
    LocationPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringLocationPaintable__initFields(this)
    StringLocationPaintable__uset_value(this, l_value)
    Return 0
    Return 0
End Function
Function StringLocationPaintable__new_1%(p_value%)
    Local this%
    StringLocationPaintable__clinit()
    this = jnew(jcid_StringLocationPaintable, jsize_StringLocationPaintable)
    StringLocationPaintable__init_1(this, p_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StringLocationPaintable__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawString_4__hSIII(l_graphics, StringLocationPaintable__uget_value(this), l_x, l_y, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

