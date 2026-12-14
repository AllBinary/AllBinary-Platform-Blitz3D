; jpackage org.allbinary.graphics.form
; jclass TempHorizontalItemIndexDx extends ItemIndexDx
; jfield TempHorizontalItemIndexDx scrollCurrentSelectionForm
Global TempHorizontalItemIndexDx__sinit% = 0
Function TempHorizontalItemIndexDx__clinit%()
    If (TempHorizontalItemIndexDx__sinit <> 0) Then
        Return 0
    EndIf
    TempHorizontalItemIndexDx__sinit = 1
    ItemIndexDx__clinit()
    Return 0
    Return 0
End Function
Function TempHorizontalItemIndexDx__initFields%(this%)
    Return 0
    Return 0
End Function
Function TempHorizontalItemIndexDx__init_1%(this%, p_scrollCurrentSelectionForm%)
    Local l_scrollCurrentSelectionForm%
    l_scrollCurrentSelectionForm = p_scrollCurrentSelectionForm
    ItemIndexDx__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TempHorizontalItemIndexDx__initFields(this)
    TempHorizontalItemIndexDx__uset_scrollCurrentSelectionForm(this, l_scrollCurrentSelectionForm)
    Return 0
    Return 0
End Function
Function TempHorizontalItemIndexDx__new_1%(p_scrollCurrentSelectionForm%)
    Local this%
    TempHorizontalItemIndexDx__clinit()
    this = jnew(jcid_TempHorizontalItemIndexDx, jsize_TempHorizontalItemIndexDx)
    TempHorizontalItemIndexDx__init_1(this, p_scrollCurrentSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TempHorizontalItemIndexDx__m_getDx_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return jm_getXTempHorizontalForm_4__hIOII__xint_ABCustomItem_int_int(TempHorizontalItemIndexDx__uget_scrollCurrentSelectionForm(this), l_index, l_item, l_dx, l_dy)
    Return 0
    Return 0
End Function

