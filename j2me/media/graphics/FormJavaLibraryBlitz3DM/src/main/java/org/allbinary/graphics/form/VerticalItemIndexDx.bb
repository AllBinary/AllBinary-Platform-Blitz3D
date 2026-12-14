; jpackage org.allbinary.graphics.form
; jclass VerticalItemIndexDx extends ItemIndexDx
; jfield VerticalItemIndexDx scrollCurrentSelectionForm
Global VerticalItemIndexDx__sinit% = 0
Function VerticalItemIndexDx__clinit%()
    If (VerticalItemIndexDx__sinit <> 0) Then
        Return 0
    EndIf
    VerticalItemIndexDx__sinit = 1
    ItemIndexDx__clinit()
    Return 0
    Return 0
End Function
Function VerticalItemIndexDx__initFields%(this%)
    Return 0
    Return 0
End Function
Function VerticalItemIndexDx__init_1%(this%, p_scrollCurrentSelectionForm%)
    Local l_scrollCurrentSelectionForm%
    l_scrollCurrentSelectionForm = p_scrollCurrentSelectionForm
    ItemIndexDx__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VerticalItemIndexDx__initFields(this)
    VerticalItemIndexDx__uset_scrollCurrentSelectionForm(this, l_scrollCurrentSelectionForm)
    Return 0
    Return 0
End Function
Function VerticalItemIndexDx__new_1%(p_scrollCurrentSelectionForm%)
    Local this%
    VerticalItemIndexDx__clinit()
    this = jnew(jcid_VerticalItemIndexDx, jsize_VerticalItemIndexDx)
    VerticalItemIndexDx__init_1(this, p_scrollCurrentSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VerticalItemIndexDx__m_getDx_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return jm_getXVerticalForm_4__hIOII__xint_ABCustomItem_int_int(VerticalItemIndexDx__uget_scrollCurrentSelectionForm(this), l_index, l_item, l_dx, l_dy)
    Return 0
    Return 0
End Function

