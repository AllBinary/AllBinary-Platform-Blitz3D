; jpackage org.allbinary.graphics.form
; jclass ABCustomForm extends CustomScreen
; jfield ABCustomForm logUtil commonStrings
Global ABCustomForm__sinit% = 0
Function ABCustomForm__clinit%()
    If (ABCustomForm__sinit <> 0) Then
        Return 0
    EndIf
    ABCustomForm__sinit = 1
    CustomScreen__clinit()
    Return 0
    Return 0
End Function
Function ABCustomForm__initFields%(this%)
    ABCustomForm__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABCustomForm__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABCustomForm__init_4%(this%, p_title%, p_items%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_title%, l_items%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_title = p_title
    l_items = p_items
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    CustomScreen__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABCustomForm__initFields(this)
    Return 0
    Return 0
End Function
Function ABCustomForm__new_4%(p_title%, p_items%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    ABCustomForm__clinit()
    this = jnew(jcid_ABCustomForm, jsize_ABCustomForm)
    ABCustomForm__init_4(this, p_title, p_items, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABCustomForm__m_getAllitems_0%(this%)
    Return jr_newArray(0)
    Return 0
    Return 0
End Function
Function ABCustomForm__m_size_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ABCustomForm__m_setSelectedIndex_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return 0
    Return 0
End Function
Function ABCustomForm__m_getSelectedIndex_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ABCustomForm__m_deleteAll_0%(this%)
    Return 0
    Return 0
End Function
Function ABCustomForm__m_delete_1__pI%(this%, p_itemNum%)
    Local l_itemNum%
    l_itemNum = p_itemNum
    Return 0
    Return 0
End Function
Function ABCustomForm__m_append_1__pO%(this%, p_item%)
    Local l_item%
    l_item = p_item
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function ABCustomForm__m_insert_2__pIO%(this%, p_itemNum%, p_item%)
    Local l_itemNum%, l_item%
    l_itemNum = p_itemNum
    l_item = p_item
    Return 0
    Return 0
End Function
Function ABCustomForm__m_set_2__pIO%(this%, p_itemNum%, p_item%)
    Local l_itemNum%, l_item%
    l_itemNum = p_itemNum
    l_item = p_item
    Return 0
    Return 0
End Function
Function ABCustomForm__m_get_1__pI%(this%, p_itemNum%)
    Local l_itemNum%
    l_itemNum = p_itemNum
    Return ABCustomItem__s_getNullInstance_0()
    Return 0
    Return 0
End Function
Function ABCustomForm__m_getWidth_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABCustomForm__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function ABCustomForm__m_getTitle_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

