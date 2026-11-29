; jpackage org.allbinary.graphics.paint
; jclass LocationPaintable extends Object implements LocationPaintableInterface
Global LocationPaintable__sinit% = 0
Global LocationPaintable__sv_instance% = 0
Function LocationPaintable__sget_instance%()
    LocationPaintable__clinit()
    Return LocationPaintable__sv_instance
    Return 0
End Function
Function LocationPaintable__sset_instance%(v%)
    LocationPaintable__clinit()
    LocationPaintable__sv_instance = v
    Return v
    Return 0
End Function
Function LocationPaintable__clinit%()
    If (LocationPaintable__sinit <> 0) Then
        Return 0
    EndIf
    LocationPaintable__sinit = 1
    Object__clinit()
    LocationPaintable__sv_instance = LocationPaintable__new_0()
    Return 0
    Return 0
End Function
Function LocationPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function LocationPaintable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LocationPaintable__initFields(this)
    Return 0
End Function
Function LocationPaintable__new_0%()
    Local this%
    LocationPaintable__clinit()
    this = jnew(jcid_LocationPaintable, jsize_LocationPaintable)
    LocationPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LocationPaintable__s_getInstance_0%()
    LocationPaintable__clinit()
    Return LocationPaintable__sget_instance()
    Return 0
    Return 0
End Function
Function LocationPaintable__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function

