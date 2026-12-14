; jpackage org.allbinary.graphics.form
; jclass ScrollSelectionFormVericalDx extends ItemIndexDx
; jfield ScrollSelectionFormVericalDx scrollSelectionForm
Global ScrollSelectionFormVericalDx__sinit% = 0
Function ScrollSelectionFormVericalDx__clinit%()
    If (ScrollSelectionFormVericalDx__sinit <> 0) Then
        Return 0
    EndIf
    ScrollSelectionFormVericalDx__sinit = 1
    ItemIndexDx__clinit()
    Return 0
    Return 0
End Function
Function ScrollSelectionFormVericalDx__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollSelectionFormVericalDx__init_1%(this%, p_scrollSelectionForm%)
    Local l_scrollSelectionForm%
    l_scrollSelectionForm = p_scrollSelectionForm
    ItemIndexDx__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollSelectionFormVericalDx__initFields(this)
    ScrollSelectionFormVericalDx__uset_scrollSelectionForm(this, l_scrollSelectionForm)
    Return 0
    Return 0
End Function
Function ScrollSelectionFormVericalDx__new_1%(p_scrollSelectionForm%)
    Local this%
    ScrollSelectionFormVericalDx__clinit()
    this = jnew(jcid_ScrollSelectionFormVericalDx, jsize_ScrollSelectionFormVericalDx)
    ScrollSelectionFormVericalDx__init_1(this, p_scrollSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollSelectionFormVericalDx__m_getDx_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return jm_getSelectedIndexForPointVerticalDx_4__hIOII__xint_ABCustomItem_int_int(ScrollSelectionFormVericalDx__uget_scrollSelectionForm(this), l_index, l_item, l_dx, l_dy)
    Return 0
    Return 0
End Function

