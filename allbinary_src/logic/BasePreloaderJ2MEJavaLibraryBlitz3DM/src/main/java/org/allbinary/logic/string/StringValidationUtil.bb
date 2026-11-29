; jpackage org.allbinary.logic.string
; jclass StringValidationUtil extends Object
; jfield StringValidationUtil stringUtil tsUtil
Global StringValidationUtil__sinit% = 0
Global StringValidationUtil__sv_instance% = 0
Function StringValidationUtil__sget_instance%()
    StringValidationUtil__clinit()
    Return StringValidationUtil__sv_instance
    Return 0
End Function
Function StringValidationUtil__sset_instance%(v%)
    StringValidationUtil__clinit()
    StringValidationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function StringValidationUtil__clinit%()
    If (StringValidationUtil__sinit <> 0) Then
        Return 0
    EndIf
    StringValidationUtil__sinit = 1
    Object__clinit()
    StringValidationUtil__sv_instance = StringValidationUtil__new_0()
    Return 0
    Return 0
End Function
Function StringValidationUtil__initFields%(this%)
    StringValidationUtil__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringValidationUtil__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StringValidationUtil__s_getInstance_0%()
    StringValidationUtil__clinit()
    Return StringValidationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function StringValidationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringValidationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function StringValidationUtil__new_0%()
    Local this%
    StringValidationUtil__clinit()
    this = jnew(jcid_StringValidationUtil, jsize_StringValidationUtil)
    StringValidationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StringValidationUtil__m_containsSpaces_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    If (String__m_indexOfChar_1(l_value, 32) >= 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function StringValidationUtil__m_isNumber_1__pS%(this%, p_value%)
    Local l_value%, l_numberOfDecimalPoints%, l_index%, jfirst_N66225%, l_digit%
    l_value = p_value
    l_numberOfDecimalPoints = 0
    l_index = 0
    jfirst_N66225 = 1
    Repeat
        If (Not jfirst_N66225) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66225 = 0
        If (Not (l_index < jm_length_0(l_value))) Then
            Exit
        EndIf
        l_digit = jm_charAt_1__hI(l_value, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If ((jm_isNumberFromChar_1__hC(this, l_digit) = 0) And (l_digit <> 46)) Then
            Return 0
        EndIf
        If (l_digit = 46) Then
            l_numberOfDecimalPoints = (l_numberOfDecimalPoints + 1)
            If (l_numberOfDecimalPoints > 1) Then
                Return 0
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function StringValidationUtil__m_isNumberFromChar_1__pC%(this%, p_digit%)
    Local l_digit%
    l_digit = p_digit
    If ((((((((((l_digit <> 48) And (l_digit <> 49)) And (l_digit <> 50)) And (l_digit <> 51)) And (l_digit <> 52)) And (l_digit <> 53)) And (l_digit <> 54)) And (l_digit <> 55)) And (l_digit <> 56)) And (l_digit <> 57)) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function StringValidationUtil__m_isValidRequired_3__pSII%(this%, p_value%, p_min%, p_max%)
    Local l_value%, l_min%, l_max%, jt_0%
    l_value = p_value
    l_min = p_min
    l_max = p_max
    jt_0 = (jm_length_0(l_value) < l_min)
    If Not jt_0 Then
        jt_0 = (jm_length_0(l_value) > l_max)
    EndIf
    If jt_0 Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function StringValidationUtil__m_isValidRequiredNumber_3__pSII%(this%, p_value%, p_min%, p_max%)
    Local l_value%, l_min%, l_max%, jt_0%, jt_1%
    l_value = p_value
    l_min = p_min
    l_max = p_max
    jt_0 = (jm_isEmpty_1__hS(this, l_value) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_length_0(l_value) < l_min)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_length_0(l_value) > l_max)
    EndIf
    If jt_1 Then
        Return 0
    EndIf
    If (jm_isNumber_1__hS(this, l_value) = 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function StringValidationUtil__m_isValidNotRequired_3__pSII%(this%, p_value%, p_min%, p_max%)
    Local l_value%, l_min%, l_max%, jt_0%
    l_value = p_value
    l_min = p_min
    l_max = p_max
    If (jm_length_0(l_value) > 0) Then
        jt_0 = (jm_length_0(l_value) < l_min)
        If Not jt_0 Then
            jt_0 = (jm_length_0(l_value) > l_max)
        EndIf
        If jt_0 Then
            Return 0
        EndIf
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function StringValidationUtil__m_isValidNotRequiredNumber_3__pSII%(this%, p_value%, p_min%, p_max%)
    Local l_value%, l_min%, l_max%, jt_0%, jt_1%
    l_value = p_value
    l_min = p_min
    l_max = p_max
    If (jm_length_0(l_value) > 0) Then
        jt_0 = (jm_compareTo_2__hSS(StringValidationUtil__uget_tsUtil(this), l_value, jgetf_NULL_STRING(StringValidationUtil__uget_stringUtil(this))) = 0)
        If Not jt_0 Then
            jt_0 = (jm_length_0(l_value) < l_min)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_length_0(l_value) > l_max)
        EndIf
        If jt_1 Then
            Return 0
        EndIf
        If (jm_isNumber_1__hS(this, l_value) = 0) Then
            Return 0
        EndIf
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function StringValidationUtil__m_isEmpty_1__pS%(this%, p_string%)
    Local l_string%, jt_0%
    l_string = p_string
    jt_0 = (jm_compareTo_2__hSS(StringValidationUtil__uget_tsUtil(this), l_string, jgetf_NULL_STRING(StringValidationUtil__uget_stringUtil(this))) <> 0)
    If jt_0 Then
        jt_0 = (jm_compareTo_2__hSS(StringValidationUtil__uget_tsUtil(this), l_string, jgetf_EMPTY_STRING(StringValidationUtil__uget_stringUtil(this))) <> 0)
    EndIf
    If jt_0 Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function

