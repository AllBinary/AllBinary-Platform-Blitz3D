; jpackage org.allbinary.graphics.form
; jclass ScrollSelectionFormVerticalPaintable extends ItemIndexPaintable
; jfield ScrollSelectionFormVerticalPaintable scrollSelectionForm
Global ScrollSelectionFormVerticalPaintable__sinit% = 0
Function ScrollSelectionFormVerticalPaintable__clinit%()
    If (ScrollSelectionFormVerticalPaintable__sinit <> 0) Then
        Return 0
    EndIf
    ScrollSelectionFormVerticalPaintable__sinit = 1
    ItemIndexPaintable__clinit()
    Return 0
    Return 0
End Function
Function ScrollSelectionFormVerticalPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollSelectionFormVerticalPaintable__init_1%(this%, p_scrollSelectionForm%)
    Local l_scrollSelectionForm%
    l_scrollSelectionForm = p_scrollSelectionForm
    ItemIndexPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollSelectionFormVerticalPaintable__initFields(this)
    ScrollSelectionFormVerticalPaintable__uset_scrollSelectionForm(this, l_scrollSelectionForm)
    Return 0
    Return 0
End Function
Function ScrollSelectionFormVerticalPaintable__new_1%(p_scrollSelectionForm%)
    Local this%
    ScrollSelectionFormVerticalPaintable__clinit()
    this = jnew(jcid_ScrollSelectionFormVerticalPaintable, jsize_ScrollSelectionFormVerticalPaintable)
    ScrollSelectionFormVerticalPaintable__init_1(this, p_scrollSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollSelectionFormVerticalPaintable__m_paint_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_graphics%, l_index%, l_item%, l_dx%, l_dy%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return jm_paintItemVertical_5__hOIOII__xGraphics_int_ABCustomItem_int_int(ScrollSelectionFormVerticalPaintable__uget_scrollSelectionForm(this), l_graphics, l_index, l_item, l_dx, l_dy)
    Return 0
    Return 0
End Function

