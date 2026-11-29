; jpackage org.allbinary.logic.string.tokens
; jclass UniqueTokens extends Object
; jfield UniqueTokens specialCharacters
Global UniqueTokens__sinit% = 0
Function UniqueTokens__clinit%()
    If (UniqueTokens__sinit <> 0) Then
        Return 0
    EndIf
    UniqueTokens__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UniqueTokens__initFields%(this%)
    UniqueTokens__uset_specialCharacters(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UniqueTokens__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniqueTokens__initFields(this)
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_9033e0e305f247c0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_518ed29525738ceb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jgetf_POUND(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_c3e97dd6e97fb512))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_0bcef9c45bd8a48e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_7e6a2afe551e067a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jgetf_AMPERSAND(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jgetf_STAR(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_84c40473414caf2e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_9371d7a2e3ae86a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_336d5ebc5436534e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_b14a7b8059d9c055))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_26b17225b626fb92))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_43ec3e5dee6e706a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_28d397e87306b863))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_b99834bc19bbad24))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_c0cb5f0fcf239ab3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_524a507821789980))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_cedf8da05466bb54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_d1457b72c3fb323a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_6666cd76f9695646))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_4c761f170e016836))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(UniqueTokens__uget_specialCharacters(this), jr_str(jls_833344d5e1432da8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UniqueTokens__new_0%()
    Local this%
    UniqueTokens__clinit()
    this = jnew(jcid_UniqueTokens, jsize_UniqueTokens)
    UniqueTokens__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UniqueTokens__m_getWhithoutDashesAndSkipNumberOnlyTokens_1__pO%(this%, p_stringVector%)
    Local l_stringVector%, l_hashSet%, l_index%, l_commonSeps%, l_keywords%, l_tokenizer%, l_keywordVector%
    Local l_forIndex%, jfirst_N68815%, l_cleanString%, l_spaceTokenizer%, l_subKeywordVector%
    Local l_spaceIndex%, jfirst_N69234%, l_subCleanString%, jt_0%, jt_1%, l_e%
    l_stringVector = p_stringVector
    Repeat
        l_hashSet = HashSet__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        l_commonSeps = CommonSeps__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        While (l_index < jm_size_0(l_stringVector))
            l_keywords = jm_get_1__hI(l_stringVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_tokenizer = Tokenizer__new_1(jgetf_COMMA(l_commonSeps))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_keywordVector = jm_getTokensFromString_2__hSO(l_tokenizer, l_keywords, BasicArrayListD__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_forIndex = 0
            jfirst_N68815 = 1
            Repeat
                If (Not jfirst_N68815) Then
                    l_forIndex = (l_forIndex + 1)
                EndIf
                jfirst_N68815 = 0
                If (Not (l_forIndex < jm_size_0(l_keywordVector))) Then
                    Exit
                EndIf
                l_cleanString = jm_get_1__hI(l_keywordVector, l_forIndex)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_cleanString = jm_trim_0(l_cleanString)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (String__m_indexOfChar_1(l_cleanString, 45) <> ($FFFFFFFF)) Then
                    l_cleanString = jm_all_1__hS(Replace__new_2(jr_str(jls_336d5ebc5436534e), jgetf_SPACE(l_commonSeps)), l_cleanString)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_add_1__hS(l_hashSet, l_cleanString)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (String__m_indexOfChar_1(l_cleanString, 32) <> ($FFFFFFFF)) Then
                    l_spaceTokenizer = Tokenizer__new_1(jgetf_SPACE(l_commonSeps))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_subKeywordVector = jm_getTokensFromString_2__hSO(l_spaceTokenizer, l_cleanString, BasicArrayListD__new_0())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_spaceIndex = 0
                    jfirst_N69234 = 1
                    Repeat
                        If (Not jfirst_N69234) Then
                            l_spaceIndex = (l_spaceIndex + 1)
                        EndIf
                        jfirst_N69234 = 0
                        If (Not (l_spaceIndex < jm_size_0(l_subKeywordVector))) Then
                            Exit
                        EndIf
                        l_subCleanString = jm_get_1__hI(l_subKeywordVector, l_spaceIndex)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jt_0 = (UniqueTokens__u_isSpecialCharacter_1__hS(this, l_subCleanString) = 0)
                        If jt_0 Then
                            jt_0 = (UniqueTokens__u_numberOnly_1__hS(this, l_subCleanString) = 0)
                        EndIf
                        If jt_0 Then
                            jm_add_1__hS(l_hashSet, l_subCleanString)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                    Forever
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = (l_index + 1)
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_hashSet
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UniqueTokens__m_numberOnly_1__pS%(this%, p_subCleaningString%)
    Local l_subCleaningString%, jt_0%, l_e%
    l_subCleaningString = p_subCleaningString
    Repeat
        Integer__s_parseInt_1__hS(l_subCleaningString)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_NumberFormatException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UniqueTokens__m_isSpecialCharacter_1__pS%(this%, p_subCleaningString%)
    Local l_subCleaningString%, l_index%, jfirst_N69864%
    l_subCleaningString = p_subCleaningString
    l_index = 0
    jfirst_N69864 = 1
    Repeat
        If (Not jfirst_N69864) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69864 = 0
        If (Not (l_index < jm_size_0(UniqueTokens__uget_specialCharacters(this)))) Then
            Exit
        EndIf
        If (jm_compareTo_1__hO(l_subCleaningString, jm_get_1__hI(UniqueTokens__uget_specialCharacters(this), l_index)) = 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_0bcef9c45bd8a48e "%"
; jstr jls_26b17225b626fb92 "+"
; jstr jls_28d397e87306b863 "\"
; jstr jls_336d5ebc5436534e "-"
; jstr jls_43ec3e5dee6e706a "="
; jstr jls_4c761f170e016836 "~007E"
; jstr jls_518ed29525738ceb "@"
; jstr jls_524a507821789980 "<"
; jstr jls_6666cd76f9695646 "/"
; jstr jls_7e6a2afe551e067a "^"
; jstr jls_833344d5e1432da8 "`"
; jstr jls_84c40473414caf2e "("
; jstr jls_9033e0e305f247c0 "!"
; jstr jls_9371d7a2e3ae86a0 ")"
; jstr jls_b14a7b8059d9c055 "_"
; jstr jls_b99834bc19bbad24 "|"
; jstr jls_c0cb5f0fcf239ab3 ","
; jstr jls_c3e97dd6e97fb512 "$"
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_d1457b72c3fb323a "?"

