; jpackage org.allbinary.graphics.form
; jclass ItemIndexDx extends Object
Global ItemIndexDx__sinit% = 0
Global ItemIndexDx__sv_instance% = 0
Function ItemIndexDx__sget_instance%()
    ItemIndexDx__clinit()
    Return ItemIndexDx__sv_instance
    Return 0
End Function
Function ItemIndexDx__sset_instance%(v%)
    ItemIndexDx__clinit()
    ItemIndexDx__sv_instance = v
    Return v
    Return 0
End Function
Function ItemIndexDx__clinit%()
    If (ItemIndexDx__sinit <> 0) Then
        Return 0
    EndIf
    ItemIndexDx__sinit = 1
    Object__clinit()
    ItemIndexDx__sv_instance = ItemIndexDx__new_0()
    Return 0
    Return 0
End Function
Function ItemIndexDx__initFields%(this%)
    Return 0
    Return 0
End Function
Function ItemIndexDx__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ItemIndexDx__initFields(this)
    Return 0
End Function
Function ItemIndexDx__new_0%()
    Local this%
    ItemIndexDx__clinit()
    this = jnew(jcid_ItemIndexDx, jsize_ItemIndexDx)
    ItemIndexDx__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ItemIndexDx__s_getInstance_0%()
    ItemIndexDx__clinit()
    Return ItemIndexDx__sget_instance()
    Return 0
    Return 0
End Function
Function ItemIndexDx__m_getDx_4__pIOII%(this%, p_index%, p_item%, p_dx%, p_dy%)
    Local l_index%, l_item%, l_dx%, l_dy%
    l_index = p_index
    l_item = p_item
    l_dx = p_dx
    l_dy = p_dy
    Return 0
    Return 0
    Return 0
End Function

