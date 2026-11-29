; jpackage org.allbinary.graphics.form
; jclass ItemIndexPaintable extends Object
Global ItemIndexPaintable__sinit% = 0
Global ItemIndexPaintable__sv_instance% = 0
Function ItemIndexPaintable__sget_instance%()
    ItemIndexPaintable__clinit()
    Return ItemIndexPaintable__sv_instance
    Return 0
End Function
Function ItemIndexPaintable__sset_instance%(v%)
    ItemIndexPaintable__clinit()
    ItemIndexPaintable__sv_instance = v
    Return v
    Return 0
End Function
Function ItemIndexPaintable__clinit%()
    If (ItemIndexPaintable__sinit <> 0) Then
        Return 0
    EndIf
    ItemIndexPaintable__sinit = 1
    Object__clinit()
    ItemIndexPaintable__sv_instance = ItemIndexPaintable__new_0()
    Return 0
    Return 0
End Function
Function ItemIndexPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ItemIndexPaintable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ItemIndexPaintable__initFields(this)
    Return 0
End Function
Function ItemIndexPaintable__new_0%()
    Local this%
    ItemIndexPaintable__clinit()
    this = jnew(jcid_ItemIndexPaintable, jsize_ItemIndexPaintable)
    ItemIndexPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ItemIndexPaintable__s_getInstance_0%()
    ItemIndexPaintable__clinit()
    Return ItemIndexPaintable__sget_instance()
    Return 0
    Return 0
End Function
Function ItemIndexPaintable__m_paint_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_graphics%, l_index%, l_item%, l_dx%, l_dy%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return 0
    Return 0
    Return 0
End Function

