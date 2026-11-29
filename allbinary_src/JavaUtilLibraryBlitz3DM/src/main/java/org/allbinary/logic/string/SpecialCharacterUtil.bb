; jpackage org.allbinary.logic.string
; jclass SpecialCharacterUtil extends Object
Global SpecialCharacterUtil__sinit% = 0
Function SpecialCharacterUtil__clinit%()
    If (SpecialCharacterUtil__sinit <> 0) Then
        Return 0
    EndIf
    SpecialCharacterUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SpecialCharacterUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialCharacterUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SpecialCharacterUtil__initFields(this)
    Return 0
End Function
Function SpecialCharacterUtil__new_0%()
    Local this%
    SpecialCharacterUtil__clinit()
    this = jnew(jcid_SpecialCharacterUtil, jsize_SpecialCharacterUtil)
    SpecialCharacterUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialCharacterUtil__s_getHashMap_0%()
    Local l_commonSeps%, l_commonPhoneStrings%, l_stringUtil%, l_hashMap%
    SpecialCharacterUtil__clinit()
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonPhoneStrings = CommonPhoneStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_9033e0e305f247c0), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_518ed29525738ceb), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_POUND(l_commonPhoneStrings), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_c3e97dd6e97fb512), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_0bcef9c45bd8a48e), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_7e6a2afe551e067a), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_AMPERSAND(l_commonSeps), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_STAR(l_commonPhoneStrings), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_PARENTHESIS_OPEN(l_commonSeps), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_PARENTHESIS_CLOSE(l_commonSeps), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_DASH(l_commonSeps), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_UNDERSCORE(l_commonSeps), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_PLUS(MathData__s_getInstance_0()), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_EQUALS(l_commonSeps), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_28d397e87306b863), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_b99834bc19bbad24), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_c0cb5f0fcf239ab3), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_524a507821789980), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_cedf8da05466bb54), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_d1457b72c3fb323a), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_SEPARATOR(AbPathData__s_getInstance_0()), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_4c761f170e016836), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_833344d5e1432da8), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
; jstr jls_0bcef9c45bd8a48e "%"
; jstr jls_28d397e87306b863 "\"
; jstr jls_4c761f170e016836 "~007E"
; jstr jls_518ed29525738ceb "@"
; jstr jls_524a507821789980 "<"
; jstr jls_7e6a2afe551e067a "^"
; jstr jls_833344d5e1432da8 "`"
; jstr jls_9033e0e305f247c0 "!"
; jstr jls_b99834bc19bbad24 "|"
; jstr jls_c0cb5f0fcf239ab3 ","
; jstr jls_c3e97dd6e97fb512 "$"
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_d1457b72c3fb323a "?"

