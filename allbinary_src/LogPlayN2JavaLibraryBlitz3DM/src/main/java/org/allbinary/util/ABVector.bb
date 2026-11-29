; jpackage org.allbinary.util
; jclass ABVector extends Vector
Global ABVector__sinit% = 0
Function ABVector__clinit%()
    If (ABVector__sinit <> 0) Then
        Return 0
    EndIf
    ABVector__sinit = 1
    Vector__clinit()
    Return 0
    Return 0
End Function
Function ABVector__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABVector__init_0%(this%)
    Vector__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABVector__initFields(this)
    Return 0
End Function
Function ABVector__new_0%()
    Local this%
    ABVector__clinit()
    this = jnew(jcid_ABVector, jsize_ABVector)
    ABVector__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABVector__m_ensureCapacity_1__pI%(this%, p_minCapacity%)
    Local l_minCapacity%
    l_minCapacity = p_minCapacity
    Vector__m_ensureCapacity_1__hI(this, l_minCapacity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABVector__m_capacity_0%(this%)
    Return Vector__m_capacity_0(this)
    Return 0
    Return 0
End Function
Function ABVector__m_size_0%(this%)
    Return Vector__m_size_0(this)
    Return 0
    Return 0
End Function
Function ABVector__m_isEmpty_0%(this%)
    Return Vector__m_isEmpty_0(this)
    Return 0
    Return 0
End Function
Function ABVector__m_contains_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return Vector__m_contains_1__hO(this, l_obj)
    Return 0
    Return 0
End Function
Function ABVector__m_indexOf_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return Vector__m_indexOf_1__hO(this, l_obj)
    Return 0
    Return 0
End Function
Function ABVector__m_lastIndexOf_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return Vector__m_lastIndexOf_1__hO(this, l_obj)
    Return 0
    Return 0
End Function
Function ABVector__m_elementAt_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return Vector__m_elementAt_1__hI(this, l_index)
    Return 0
    Return 0
End Function
Function ABVector__m_firstElement_0%(this%)
    Return Vector__m_firstElement_0(this)
    Return 0
    Return 0
End Function
Function ABVector__m_lastElement_0%(this%)
    Return Vector__m_lastElement_0(this)
    Return 0
    Return 0
End Function
Function ABVector__m_setElementAt_2__pOI%(this%, p_obj%, p_index%)
    Local l_obj%, l_index%
    l_obj = p_obj
    l_index = p_index
    Vector__m_setElementAt_2__hOI(this, l_obj, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABVector__m_removeElementAt_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Vector__m_removeElementAt_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABVector__m_addElement_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Vector__m_addElement_1__hO(this, l_obj)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABVector__m_insertElementAt_2__pOI%(this%, p_obj%, p_index%)
    Local l_obj%, l_index%
    l_obj = p_obj
    l_index = p_index
    Vector__m_insertElementAt_2__hOI(this, l_obj, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABVector__m_removeElement_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return Vector__m_removeElement_1__hO(this, l_obj)
    Return 0
    Return 0
End Function
Function ABVector__m_removeAllElements_0%(this%)
    Vector__m_removeAllElements_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABVector__m_clone_0%(this%)
    Return Vector__m_clone_0(this)
    Return 0
    Return 0
End Function
Function ABVector__m_toArray_0%(this%)
    Return Vector__m_toArray_0(this)
    Return 0
    Return 0
End Function
Function ABVector__m_set_2__pIO%(this%, p_index%, p_element%)
    Local l_index%, l_element%
    l_index = p_index
    l_element = p_element
    Return Vector__m_set_2__hIO(this, l_index, l_element)
    Return 0
    Return 0
End Function
Function ABVector__m_add_1__pO%(this%, p_element%)
    Local l_element%
    l_element = p_element
    Return Vector__m_add_1__hO(this, l_element)
    Return 0
    Return 0
End Function
Function ABVector__m_remove_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return Vector__m_remove_1__hO(this, l_obj)
    Return 0
    Return 0
End Function
Function ABVector__m_add_2__pIO%(this%, p_index%, p_element%)
    Local l_index%, l_element%
    l_index = p_index
    l_element = p_element
    Vector__m_add_2__hIO(this, l_index, l_element)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABVector__m_remove_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return Vector__m_remove_1__hI(this, l_index)
    Return 0
    Return 0
End Function
Function ABVector__m_clear_0%(this%)
    Vector__m_clear_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABVector__m_equals_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return Vector__m_equals_1__hO(this, l_obj)
    Return 0
    Return 0
End Function
Function ABVector__m_hashCode_0%(this%)
    Return Vector__m_hashCode_0(this)
    Return 0
    Return 0
End Function
Function ABVector__m_toString_0%(this%)
    Return Vector__m_toString_0(this)
    Return 0
    Return 0
End Function
Function ABVector__m_removeRange_2__pII%(this%, p_fromIndex%, p_toIndex%)
    Local l_fromIndex%, l_toIndex%
    l_fromIndex = p_fromIndex
    l_toIndex = p_toIndex
    Vector__m_removeRange_2__hII(this, l_fromIndex, l_toIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

