; jpackage org.allbinary.graphics.form.item.validation
; jclass NumberTextFieldItemValidator extends ValidatorBase
; jfield NumberTextFieldItemValidator textFieldItem min max maxChars
Global NumberTextFieldItemValidator__sinit% = 0
Function NumberTextFieldItemValidator__clinit%()
    If (NumberTextFieldItemValidator__sinit <> 0) Then
        Return 0
    EndIf
    NumberTextFieldItemValidator__sinit = 1
    ValidatorBase__clinit()
    Return 0
    Return 0
End Function
Function NumberTextFieldItemValidator__initFields%(this%)
    Return 0
    Return 0
End Function
Function NumberTextFieldItemValidator__init_4%(this%, p_textFieldItem%, p_maxChars%, p_min%, p_max%)
    Local l_textFieldItem%, l_maxChars%, l_min%, l_max%
    l_textFieldItem = p_textFieldItem
    l_maxChars = p_maxChars
    l_min = p_min
    l_max = p_max
    ValidatorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberTextFieldItemValidator__initFields(this)
    NumberTextFieldItemValidator__uset_textFieldItem(this, l_textFieldItem)
    NumberTextFieldItemValidator__uset_min(this, l_min)
    NumberTextFieldItemValidator__uset_max(this, l_max)
    NumberTextFieldItemValidator__uset_maxChars(this, l_maxChars)
    Return 0
    Return 0
End Function
Function NumberTextFieldItemValidator__new_4%(p_textFieldItem%, p_maxChars%, p_min%, p_max%)
    Local this%
    NumberTextFieldItemValidator__clinit()
    this = jnew(jcid_NumberTextFieldItemValidator, jsize_NumberTextFieldItemValidator)
    NumberTextFieldItemValidator__init_4(this, p_textFieldItem, p_maxChars, p_min, p_max)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NumberTextFieldItemValidator__m_isNumberValid_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return jgetf_TRUE(BooleanFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function NumberTextFieldItemValidator__m_toNumberVector_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return BasicArrayListD__new_0()
    Return 0
    Return 0
End Function
Function NumberTextFieldItemValidator__m_isValid_0%(this%)
    Local l_result%, l_string%, l_textLength%, jt_0%, jt_1%, l_e%
    l_result = jgetf_TRUE(BooleanFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_string = jm_getString_0(NumberTextFieldItemValidator__uget_textFieldItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_textLength = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_textLength > 0)
    If jt_0 Then
        jt_0 = (l_textLength < NumberTextFieldItemValidator__uget_maxChars(this))
    EndIf
    If jt_0 Then
        Repeat
            Integer__s_parseInt_1__hS(jm_getString_0(NumberTextFieldItemValidator__uget_textFieldItem(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_NumberFormatException))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            l_result = jgetf_FALSE(BooleanFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        If (l_textLength < 1) Then
            l_result = jgetf_FALSE(BooleanFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (l_textLength > NumberTextFieldItemValidator__uget_maxChars(this)) Then
            l_result = jgetf_FALSE(BooleanFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return l_result
    Return 0
    Return 0
End Function
Function NumberTextFieldItemValidator__m_toList_0%(this%)
    Local l_list%, l_string%, l_textLength%, l_label%, l_name%, l_smallIntegerSingletonFactory%
    Local l_stringMaker%, jt_0%, l_number%, jt_1%, l_e%
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_string = jm_getString_0(NumberTextFieldItemValidator__uget_textFieldItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_textLength = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_label = jm_getLabel_0(NumberTextFieldItemValidator__uget_textFieldItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_name = jm_substring_2__hII(l_label, 0, (jm_length_0(l_label) - 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_textLength > 0)
    If jt_0 Then
        jt_0 = (l_textLength < NumberTextFieldItemValidator__uget_maxChars(this))
    EndIf
    If jt_0 Then
        Repeat
            l_number = jm_createInstance_1__hI(l_smallIntegerSingletonFactory, Integer__s_parseInt_1__hS(jm_getString_0(NumberTextFieldItemValidator__uget_textFieldItem(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_intValue_0(l_number) > NumberTextFieldItemValidator__uget_min(this)) Then
                jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hS(l_list, jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_name), jr_str(jls_93185ccdc1094a62))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_intValue_0(l_number) > NumberTextFieldItemValidator__uget_max(this)) Then
                jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hS(l_list, jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_name), jr_str(jls_96b9720e77546059))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_NumberFormatException))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hS(l_list, jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_name), jr_str(jls_da923ffa08ac9646))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        If (l_textLength < 1) Then
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hS(l_list, jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_name), jr_str(jls_9d2dc68bed5b0753))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (l_textLength > NumberTextFieldItemValidator__uget_maxChars(this)) Then
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hS(l_list, jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, l_name), jr_str(jls_2d1d9edb2f4958cb))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return l_list
    Return 0
    Return 0
End Function
; jstr jls_2d1d9edb2f4958cb " is to long"
; jstr jls_93185ccdc1094a62 " is to small"
; jstr jls_96b9720e77546059 " is to large"
; jstr jls_9d2dc68bed5b0753 " is to short"
; jstr jls_da923ffa08ac9646 " is not a number"

