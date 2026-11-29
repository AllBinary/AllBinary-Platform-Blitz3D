; jpackage org.allbinary.util
; jclass ABHashMap extends HashMap
Global ABHashMap__sinit% = 0
Function ABHashMap__clinit%()
    If (ABHashMap__sinit <> 0) Then
        Return 0
    EndIf
    ABHashMap__sinit = 1
    HashMap__clinit()
    Return 0
    Return 0
End Function
Function ABHashMap__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABHashMap__init_0%(this%)
    HashMap__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABHashMap__initFields(this)
    Return 0
End Function
Function ABHashMap__new_0%()
    Local this%
    ABHashMap__clinit()
    this = jnew(jcid_ABHashMap, jsize_ABHashMap)
    ABHashMap__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABHashMap__m_size_0%(this%)
    Return HashMap__m_size_0(this)
    Return 0
    Return 0
End Function
Function ABHashMap__m_isEmpty_0%(this%)
    Return HashMap__m_isEmpty_0(this)
    Return 0
    Return 0
End Function
Function ABHashMap__m_get_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return HashMap__m_get_1__hO(this, l_key)
    Return 0
    Return 0
End Function
Function ABHashMap__m_containsKey_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return HashMap__m_containsKey_1__hO(this, l_key)
    Return 0
    Return 0
End Function
Function ABHashMap__m_put_2__pOO%(this%, p_key%, p_value%)
    Local l_key%, l_value%
    l_key = p_key
    l_value = p_value
    Return HashMap__m_put_2__hOO(this, l_key, l_value)
    Return 0
    Return 0
End Function
Function ABHashMap__m_putAll_1__pO%(this%, p_map%)
    Local l_map%
    l_map = p_map
    HashMap__m_putAll_1__hO(this, l_map)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABHashMap__m_remove_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return HashMap__m_remove_1__hO(this, l_key)
    Return 0
    Return 0
End Function
Function ABHashMap__m_clear_0%(this%)
    HashMap__m_clear_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABHashMap__m_containsValue_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return HashMap__m_containsValue_1__hO(this, l_value)
    Return 0
    Return 0
End Function
Function ABHashMap__m_keySet_0%(this%)
    Return HashMap__m_keySet_0(this)
    Return 0
    Return 0
End Function
Function ABHashMap__m_entrySet_0%(this%)
    Return HashMap__m_entrySet_0(this)
    Return 0
    Return 0
End Function
Function ABHashMap__m_getOrDefault_2__pOO%(this%, p_key%, p_defaultValue%)
    Local l_key%, l_defaultValue%
    l_key = p_key
    l_defaultValue = p_defaultValue
    Return HashMap__m_getOrDefault_2__hOO(this, l_key, l_defaultValue)
    Return 0
    Return 0
End Function
Function ABHashMap__m_putIfAbsent_2__pOO%(this%, p_key%, p_value%)
    Local l_key%, l_value%
    l_key = p_key
    l_value = p_value
    Return HashMap__m_putIfAbsent_2__hOO(this, l_key, l_value)
    Return 0
    Return 0
End Function
Function ABHashMap__m_clone_0%(this%)
    Return HashMap__m_clone_0(this)
    Return 0
    Return 0
End Function

