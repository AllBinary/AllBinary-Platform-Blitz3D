; jpackage org.allbinary.graphics.form
; jclass ScrollSelectionFormHorizontalDx extends ItemIndexDx
; jfield ScrollSelectionFormHorizontalDx scrollSelectionForm
Global ScrollSelectionFormHorizontalDx__sinit% = 0
Function ScrollSelectionFormHorizontalDx__clinit%()
    If (ScrollSelectionFormHorizontalDx__sinit <> 0) Then
        Return 0
    EndIf
    ScrollSelectionFormHorizontalDx__sinit = 1
    ItemIndexDx__clinit()
    Return 0
    Return 0
End Function
Function ScrollSelectionFormHorizontalDx__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollSelectionFormHorizontalDx__init_1%(this%, p_scrollSelectionForm%)
    Local l_scrollSelectionForm%
    l_scrollSelectionForm = p_scrollSelectionForm
    ItemIndexDx__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollSelectionFormHorizontalDx__initFields(this)
    ScrollSelectionFormHorizontalDx__uset_scrollSelectionForm(this, l_scrollSelectionForm)
    Return 0
    Return 0
End Function
Function ScrollSelectionFormHorizontalDx__new_1%(p_scrollSelectionForm%)
    Local this%
    ScrollSelectionFormHorizontalDx__clinit()
    this = jnew(jcid_ScrollSelectionFormHorizontalDx, jsize_ScrollSelectionFormHorizontalDx)
    ScrollSelectionFormHorizontalDx__init_1(this, p_scrollSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScrollSelectionFormHorizontalDx__m_getDx_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return jm_getSelectedIndexForPointHorizontalDx_4__hIOII__xint_ABCustomItem_int_int(ScrollSelectionFormHorizontalDx__uget_scrollSelectionForm(this), l_index, l_item, l_dx, l_dy)
    Return 0
    Return 0
End Function

