; jpackage org.allbinary.util
; jclass ImmutableBasicArrayList extends BasicArrayListS
; jfield ImmutableBasicArrayList name
Global ImmutableBasicArrayList__sinit% = 0
Function ImmutableBasicArrayList__clinit%()
    If (ImmutableBasicArrayList__sinit <> 0) Then
        Return 0
    EndIf
    ImmutableBasicArrayList__sinit = 1
    BasicArrayListS__clinit()
    Return 0
    Return 0
End Function
Function ImmutableBasicArrayList__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImmutableBasicArrayList__init_2%(this%, p_name%, p_size%)
    Local l_name%, l_size%
    l_name = p_name
    l_size = p_size
    BasicArrayListS__init_1(this, l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImmutableBasicArrayList__initFields(this)
    ImmutableBasicArrayList__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function ImmutableBasicArrayList__new_2%(p_name%, p_size%)
    Local this%
    ImmutableBasicArrayList__clinit()
    this = jnew(jcid_ImmutableBasicArrayList, jsize_ImmutableBasicArrayList)
    ImmutableBasicArrayList__init_2(this, p_name, p_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImmutableBasicArrayList__m_add_1__pO%(this%, p_e%)
    Local l_e%
    l_e = p_e
    ForcedLogUtil__s_log_2__hSO(ImmutableBasicArrayList__uget_name(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function ImmutableBasicArrayList__m_addAt_2__pIO%(this%, p_index%, p_element%)
    Local l_index%, l_element%
    l_index = p_index
    l_element = p_element
    ForcedLogUtil__s_log_2__hSO(ImmutableBasicArrayList__uget_name(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImmutableBasicArrayList__m_toString_0%(this%)
    Return ImmutableBasicArrayList__uget_name(this)
    Return 0
    Return 0
End Function

