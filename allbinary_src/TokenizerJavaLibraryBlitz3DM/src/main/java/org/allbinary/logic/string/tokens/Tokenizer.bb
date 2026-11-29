; jpackage org.allbinary.logic.string.tokens
; jclass Tokenizer extends Object
; jfield Tokenizer sep endSep
Global Tokenizer__sinit% = 0
Function Tokenizer__clinit%()
    If (Tokenizer__sinit <> 0) Then
        Return 0
    EndIf
    Tokenizer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Tokenizer__initFields%(this%)
    Tokenizer__uset_endSep(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Tokenizer__init_1%(this%, p_sep%)
    Local l_sep%
    l_sep = p_sep
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Tokenizer__initFields(this)
    If (jm_compareTo_2__hSS(TsUtil__s_getInstance_0(), l_sep, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_817ba24ee46a28a5)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Tokenizer__uset_sep(this, l_sep)
    Return 0
    Return 0
End Function
Function Tokenizer__new_1%(p_sep%)
    Local this%
    Tokenizer__clinit()
    this = jnew(jcid_Tokenizer, jsize_Tokenizer)
    Tokenizer__init_1(this, p_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Tokenizer__m_setSep_1__pS%(this%, p_sep%)
    Local l_sep%
    l_sep = p_sep
    Tokenizer__uset_sep(this, l_sep)
    Return 0
    Return 0
End Function
Function Tokenizer__m_setEndSep_1__pS%(this%, p_endSep%)
    Local l_endSep%
    l_endSep = p_endSep
    Tokenizer__uset_endSep(this, l_endSep)
    Return 0
    Return 0
End Function
Function Tokenizer__m_getInsideSep_1__pS%(this%, p_string%)
    Local l_string%, l_tokenList%, l_index%, l_size%, l_end%
    l_string = p_string
    l_tokenList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    l_size = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (l_index < l_size)
        l_index = jm_indexOf_2__hSI(l_string, Tokenizer__uget_sep(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index <> ($FFFFFFFF)) Then
            l_end = jm_indexOf_2__hSI(l_string, Tokenizer__uget_endSep(this), (l_index + jm_length_0(Tokenizer__uget_sep(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_end <> ($FFFFFFFF)) Then
                jm_add_1__hS(l_tokenList, jm_substring_2__hII(l_string, (l_index + jm_length_0(Tokenizer__uget_sep(this))), (l_end - ((jm_length_0(Tokenizer__uget_endSep(this)) - 1)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index = (l_end + jm_length_0(Tokenizer__uget_endSep(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
            EndIf
        Else
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_tokenList
    Return 0
    Return 0
End Function
Function Tokenizer__m_getTokensFromString_2__pSO%(this%, p_string%, p_tokenVector%)
    Local l_string%, l_tokenVector%, l_index%, l_end%
    l_string = p_string
    l_tokenVector = p_tokenVector
    l_index = 0
    l_end = 0
    While (l_index < jm_length_0(l_string))
        l_end = jm_indexOf_2__hSI(l_string, Tokenizer__uget_sep(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_end <> ($FFFFFFFF)) Then
            jm_add_1__hS(l_tokenVector, jm_substring_2__hII(l_string, l_index, l_end))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = (l_end + jm_length_0(Tokenizer__uget_sep(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_add_1__hS(l_tokenVector, jm_substring_2__hII(l_string, l_index, jm_length_0(l_string)))
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_tokenVector
    Return 0
    Return 0
End Function
Function Tokenizer__m_getTokens_1__pO%(this%, p_stringVector%)
    Local l_stringVector%, l_tokenHashtable%, l_string%, l_end%, l_size%, l_index%, jfirst_N69647%
    l_stringVector = p_stringVector
    l_tokenHashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_string = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_end = 0
    l_size = jm_size_0(l_stringVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69647 = 1
    Repeat
        If (Not jfirst_N69647) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69647 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_string = jr_aget(jgetf_objectArray(l_stringVector), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_end = jm_indexOf_1__hS(l_string, Tokenizer__uget_sep(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_end >= 0) Then
            jm_put_2__hSS(l_tokenHashtable, jm_substring_2__hII(l_string, 0, l_end), jm_substring_2__hII(l_string, (l_end + 1), jm_length_0(l_string)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_tokenHashtable
    Return 0
    Return 0
End Function
; jstr jls_817ba24ee46a28a5 "Sep provided is not valid"

