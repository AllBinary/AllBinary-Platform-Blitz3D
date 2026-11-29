; jpackage org.allbinary.logic.string
; jclass StringUtil extends Object
; jfield StringUtil INIT_STRING NULL_STRING EMPTY_STRING ONE_EMPTY_STRING_ARRAY ONE_EMPTY_STRING_ARRAY_OF_ARRAYS stringArray
Global StringUtil__sinit% = 0
Global StringUtil__sv_instance% = 0
Function StringUtil__sget_instance%()
    StringUtil__clinit()
    Return StringUtil__sv_instance
    Return 0
End Function
Function StringUtil__sset_instance%(v%)
    StringUtil__clinit()
    StringUtil__sv_instance = v
    Return v
    Return 0
End Function
Function StringUtil__clinit%()
    If (StringUtil__sinit <> 0) Then
        Return 0
    EndIf
    StringUtil__sinit = 1
    Object__clinit()
    StringUtil__sv_instance = StringUtil__new_0()
    Return 0
    Return 0
End Function
Function StringUtil__initFields%(this%)
    Local jt_0%, jt_1%
    StringUtil__uset_INIT_STRING(this, jr_newString1(jr_str(jls_d41d8cd98f00b204)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringUtil__uset_NULL_STRING(this, jr_str(jls_37a6259cc0c1dae2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringUtil__uset_EMPTY_STRING(this, jr_str(jls_d41d8cd98f00b204))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, StringUtil__uget_EMPTY_STRING(this))
    StringUtil__uset_ONE_EMPTY_STRING_ARRAY(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringUtil__uset_ONE_EMPTY_STRING_ARRAY_OF_ARRAYS(this, jr_newArray2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringUtil__uset_stringArray(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StringUtil__s_getInstance_0%()
    StringUtil__clinit()
    Return StringUtil__sget_instance()
    Return 0
    Return 0
End Function
Function StringUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringUtil__initFields(this)
    Return 0
    Return 0
End Function
Function StringUtil__new_0%()
    Local this%
    StringUtil__clinit()
    this = jnew(jcid_StringUtil, jsize_StringUtil)
    StringUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StringUtil__m_getNonNull_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    Return l_string
    Return 0
    Return 0
End Function
Function StringUtil__m_getArrayInstance_0%(this%)
    Return StringUtil__uget_stringArray(this)
    Return 0
    Return 0
End Function
Function StringUtil__m_count_2__pSC%(this%, p_string%, p_aChar%)
    Local l_string%, l_aChar%, l_count%, l_size%, l_index%, jfirst_N66477%
    l_string = p_string
    l_aChar = p_aChar
    l_count = 0
    l_size = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66477 = 1
    Repeat
        If (Not jfirst_N66477) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66477 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        If (jm_charAt_1__hI(l_string, l_index) = l_aChar) Then
            l_count = (l_count + 1)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_count
    Return 0
    Return 0
End Function
Function StringUtil__m_toString_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    If (l_anyType <> 0) Then
        Return jm_toString_0(l_anyType)
    Else
        Return StringUtil__uget_NULL_STRING(this)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_37a6259cc0c1dae2 "null"
; jstr jls_d41d8cd98f00b204 ""

