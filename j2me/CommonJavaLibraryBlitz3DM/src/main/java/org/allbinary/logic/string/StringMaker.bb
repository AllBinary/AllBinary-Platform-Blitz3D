; jpackage org.allbinary.logic.string
; jclass StringMaker extends Object
; jfield StringMaker charArray currentLength
Global StringMaker__sinit% = 0
Function StringMaker__clinit%()
    If (StringMaker__sinit <> 0) Then
        Return 0
    EndIf
    StringMaker__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StringMaker__initFields%(this%)
    Return 0
    Return 0
End Function
Function StringMaker__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringMaker__initFields(this)
    StringMaker__uset_charArray(this, jr_newArray(20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StringMaker__new_0%()
    Local this%
    StringMaker__clinit()
    this = jnew(jcid_StringMaker, jsize_StringMaker)
    StringMaker__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StringMaker__m_append_1__pS%(this%, p_string%)
    Local l_string%, l_stringLength%
    l_string = p_string
    l_stringLength = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_ensureCapacity_1__hI(this, (StringMaker__uget_currentLength(this) + l_stringLength))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getChars_4__hIIAI(l_string, 0, l_stringLength, StringMaker__uget_charArray(this), StringMaker__uget_currentLength(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + l_stringLength))
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_appendchar_1__pC%(this%, p_c%)
    Local l_c%
    l_c = p_c
    jm_ensureCapacity_1__hI(this, (StringMaker__uget_currentLength(this) + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), l_c)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_appendCharArray_3__pAII%(this%, p_charArray%, p_start%, p_end%)
    Local l_charArray%, l_start%, l_end%, l_index%, jfirst_N66354%
    l_charArray = p_charArray
    l_start = p_start
    l_end = p_end
    jm_ensureCapacity_1__hI(this, (StringMaker__uget_currentLength(this) + ((l_end - l_start))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = l_start
    jfirst_N66354 = 1
    Repeat
        If (Not jfirst_N66354) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66354 = 0
        If (Not (l_index < l_end)) Then
            Exit
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), jr_aget(l_charArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_appendbyte_1__pI%(this%, p_b%)
    Local l_b%
    l_b = p_b
    jm_append_1__hS(this, jr_strOfLong(l_b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_appendshort_1__pI%(this%, p_b%)
    Local l_b%
    l_b = p_b
    jm_append_1__hS(this, jr_strOfLong(l_b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_appendint_1__pI%(this%, p_i%)
    Local l_i%
    l_i = p_i
    jm_append_1__hS(this, jr_strOfLong(l_i))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_appendlong_1__pL%(this%, p_l%)
    Local l_l%
    l_l = p_l
    jm_append_1__hS(this, jr_strOfLong(l_l))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_appendfloat_1__pD%(this%, p_f%)
    Local l_f%
    l_f = p_f
    jm_append_1__hS(this, jr_strOfFloat(l_f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_appendboolean_1__pZ%(this%, p_bool%)
    Local l_bool%
    l_bool = p_bool
    If (l_bool <> 0) Then
        jm_ensureCapacity_1__hI(this, (StringMaker__uget_currentLength(this) + 4))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), 116)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), 114)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), 117)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), 101)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_ensureCapacity_1__hI(this, (StringMaker__uget_currentLength(this) + 5))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), 102)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), 97)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), 108)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), 115)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(StringMaker__uget_charArray(this), (StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) + 1)) - 1), 101)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_ensureCapacity_1__pI%(this%, p_minSize%)
    Local l_minSize%, l_oldCapacity%, l_newCapacity%, l_copy%, l_min%
    l_minSize = p_minSize
    l_oldCapacity = jr_alen(StringMaker__uget_charArray(this))
    If (l_minSize > l_oldCapacity) Then
        l_newCapacity = (l_oldCapacity * 3)
        If (l_newCapacity < l_minSize) Then
            l_newCapacity = l_minSize
        EndIf
        l_copy = jr_newArray(l_newCapacity)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_min = jm_min_2__hII(this, jr_alen(StringMaker__uget_charArray(this)), l_newCapacity)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_arraycopy(StringMaker__uget_charArray(this), 0, l_copy, 0, l_min)
        If (jexc <> 0) Then
            Return 0
        EndIf
        StringMaker__uset_charArray(this, l_copy)
    EndIf
    Return 0
    Return 0
End Function
Function StringMaker__m_min_2__pII%(this%, p_value%, p_value2%)
    Local l_value%, l_value2%, jt_0%
    l_value = p_value
    l_value2 = p_value2
    If ((l_value <= l_value2)) Then
        jt_0 = l_value
    Else
        jt_0 = l_value2
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function StringMaker__m_delete_2__pII%(this%, p_start%, p_end%)
    Local l_start%, l_end%
    l_start = p_start
    l_end = p_end
    StringMaker__uset_currentLength(this, (StringMaker__uget_currentLength(this) - ((l_end - l_start))))
    Return this
    Return 0
    Return 0
End Function
Function StringMaker__m_length_0%(this%)
    Return StringMaker__uget_currentLength(this)
    Return 0
    Return 0
End Function
Function StringMaker__m_toString_0%(this%)
    Return jr_newString3(StringMaker__uget_charArray(this), 0, StringMaker__uget_currentLength(this))
    Return 0
    Return 0
End Function

