; jpackage org.allbinary.data
; jclass CamelCaseUtil extends Object
; jfield CamelCaseUtil commonSeps
Global CamelCaseUtil__sinit% = 0
Global CamelCaseUtil__sv_instance% = 0
Function CamelCaseUtil__sget_instance%()
    CamelCaseUtil__clinit()
    Return CamelCaseUtil__sv_instance
    Return 0
End Function
Function CamelCaseUtil__sset_instance%(v%)
    CamelCaseUtil__clinit()
    CamelCaseUtil__sv_instance = v
    Return v
    Return 0
End Function
Function CamelCaseUtil__clinit%()
    If (CamelCaseUtil__sinit <> 0) Then
        Return 0
    EndIf
    CamelCaseUtil__sinit = 1
    Object__clinit()
    CamelCaseUtil__sv_instance = CamelCaseUtil__new_0()
    Return 0
    Return 0
End Function
Function CamelCaseUtil__initFields%(this%)
    CamelCaseUtil__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CamelCaseUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CamelCaseUtil__initFields(this)
    Return 0
End Function
Function CamelCaseUtil__new_0%()
    Local this%
    CamelCaseUtil__clinit()
    this = jnew(jcid_CamelCaseUtil, jsize_CamelCaseUtil)
    CamelCaseUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CamelCaseUtil__s_getInstance_0%()
    CamelCaseUtil__clinit()
    Return CamelCaseUtil__sget_instance()
    Return 0
    Return 0
End Function
Function CamelCaseUtil__m_getAsCamelCase_2__pSO%(this%, p_string%, p_stringBuilder%)
    Local l_string%, l_stringBuilder%, l_stringValidationUtil%, l_list%, l_tokenizer%, l_size%
    Local l_word%, l_i%, jfirst_N69269%, jt_0%
    l_string = p_string
    l_stringBuilder = p_stringBuilder
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuilder, 0, jm_length_0(l_stringBuilder))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tokenizer = Tokenizer__new_1(jgetf_UNDERSCORE(CamelCaseUtil__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getTokensFromString_2__hSO__xString_BasicArrayList(l_tokenizer, l_string, l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_word = 0
    l_i = 0
    jfirst_N69269 = 1
    Repeat
        If (Not jfirst_N69269) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N69269 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_word = jm_get_1__hI(l_list, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(l_stringValidationUtil, l_word) <> 0) Then
            jt_0 = l_word
        Else
            jt_0 = jm_toString_0(jm_append_1__hS(jm_appendchar_1__hS(StringMaker__new_0(), Character__s_toUpperCase_1__hC(jm_charAt_1__hI(l_word, 0))), jm_toLowerCase_0(jm_substring_1__hI(l_word, 1))))
        EndIf
        l_word = jt_0
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuilder, l_word)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuilder)
    Return 0
    Return 0
End Function

