; jpackage org.allbinary.graphics.form
; jclass ItemPaintable extends Object
Global ItemPaintable__sinit% = 0
Function ItemPaintable__clinit%()
    If (ItemPaintable__sinit <> 0) Then
        Return 0
    EndIf
    ItemPaintable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ItemPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ItemPaintable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ItemPaintable__initFields(this)
    Return 0
End Function
Function ItemPaintable__new_0%()
    Local this%
    ItemPaintable__clinit()
    this = jnew(jcid_ItemPaintable, jsize_ItemPaintable)
    ItemPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ItemPaintable__m_paint_4__pOIII%(this%, p_graphics%, p_currentIndex%, p_x%, p_y%)
    Local l_graphics%, l_currentIndex%, l_x%, l_y%
    l_graphics = p_graphics
    l_currentIndex = p_currentIndex
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function

