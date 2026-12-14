; jpackage org.allbinary.graphics.form
; jclass MultipleScrollSelectionFormVerticalPaintable extends ItemIndexPaintable
; jfield MultipleScrollSelectionFormVerticalPaintable multipleScrollSelectionForm
Global MultipleScrollSelectionFormVerticalPaintable__sinit% = 0
Function MultipleScrollSelectionFormVerticalPaintable__clinit%()
    If (MultipleScrollSelectionFormVerticalPaintable__sinit <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionFormVerticalPaintable__sinit = 1
    ItemIndexPaintable__clinit()
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionFormVerticalPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionFormVerticalPaintable__init_1%(this%, p_multipleScrollSelectionForm%)
    Local l_multipleScrollSelectionForm%
    l_multipleScrollSelectionForm = p_multipleScrollSelectionForm
    ItemIndexPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionFormVerticalPaintable__initFields(this)
    MultipleScrollSelectionFormVerticalPaintable__uset_multipleScrollSelectionForm(this, l_multipleScrollSelectionForm)
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionFormVerticalPaintable__new_1%(p_multipleScrollSelectionForm%)
    Local this%
    MultipleScrollSelectionFormVerticalPaintable__clinit()
    this = jnew(jcid_MultipleScrollSelectionFormVerticalPaintable, jsize_MultipleScrollSelectionFormVerticalPaintable)
    MultipleScrollSelectionFormVerticalPaintable__init_1(this, p_multipleScrollSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipleScrollSelectionFormVerticalPaintable__m_paint_5__pOIOII%(this%, p_graphics%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_graphics%, l_index%, l_item%, l_dx%, l_dy%
    l_graphics = p_graphics
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return jm_paintVertical_5__hOIOII__xGraphics_int_ABCustomItem_int_int(MultipleScrollSelectionFormVerticalPaintable__uget_multipleScrollSelectionForm(this), l_graphics, l_index, l_item, l_dx, l_dy)
    Return 0
    Return 0
End Function

