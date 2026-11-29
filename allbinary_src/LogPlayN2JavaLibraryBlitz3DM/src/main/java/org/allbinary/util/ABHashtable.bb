; jpackage org.allbinary.util
; jclass ABHashtable extends Hashtable
Global ABHashtable__sinit% = 0
Function ABHashtable__clinit%()
    If (ABHashtable__sinit <> 0) Then
        Return 0
    EndIf
    ABHashtable__sinit = 1
    Hashtable__clinit()
    Return 0
    Return 0
End Function
Function ABHashtable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABHashtable__init_0%(this%)
    Hashtable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABHashtable__initFields(this)
    Return 0
    Return 0
End Function
Function ABHashtable__new_0%()
    Local this%
    ABHashtable__clinit()
    this = jnew(jcid_ABHashtable, jsize_ABHashtable)
    ABHashtable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABHashtable__m_size_0%(this%)
    Return Hashtable__m_size_0(this)
    Return 0
    Return 0
End Function
Function ABHashtable__m_isEmpty_0%(this%)
    Return Hashtable__m_isEmpty_0(this)
    Return 0
    Return 0
End Function
Function ABHashtable__m_elements_0%(this%)
    Return Hashtable__m_elements_0(this)
    Return 0
    Return 0
End Function
Function ABHashtable__m_contains_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return Hashtable__m_contains_1__hO(this, l_value)
    Return 0
    Return 0
End Function
Function ABHashtable__m_containsValue_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return Hashtable__m_containsValue_1__hO(this, l_value)
    Return 0
    Return 0
End Function
Function ABHashtable__m_containsKey_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return Hashtable__m_containsKey_1__hO(this, l_key)
    Return 0
    Return 0
End Function
Function ABHashtable__m_get_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return Hashtable__m_get_1__hO(this, l_key)
    Return 0
    Return 0
End Function
Function ABHashtable__m_clear_0%(this%)
    Hashtable__m_clear_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABHashtable__m_clone_0%(this%)
    Return Hashtable__m_clone_0(this)
    Return 0
    Return 0
End Function
Function ABHashtable__m_toString_0%(this%)
    Return Hashtable__m_toString_0(this)
    Return 0
    Return 0
End Function
Function ABHashtable__m_equals_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return Hashtable__m_equals_1__hO(this, l_obj)
    Return 0
    Return 0
End Function
Function ABHashtable__m_hashCode_0%(this%)
    Return Hashtable__m_hashCode_0(this)
    Return 0
    Return 0
End Function

