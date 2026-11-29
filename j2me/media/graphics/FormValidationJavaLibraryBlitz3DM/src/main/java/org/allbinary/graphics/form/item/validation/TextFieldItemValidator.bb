; jpackage org.allbinary.graphics.form.item.validation
; jclass TextFieldItemValidator extends ValidatorBase
; jfield TextFieldItemValidator textFieldItem min max allowOnEmpty
Global TextFieldItemValidator__sinit% = 0
Function TextFieldItemValidator__clinit%()
    If (TextFieldItemValidator__sinit <> 0) Then
        Return 0
    EndIf
    TextFieldItemValidator__sinit = 1
    ValidatorBase__clinit()
    Return 0
    Return 0
End Function
Function TextFieldItemValidator__initFields%(this%)
    Return 0
    Return 0
End Function
Function TextFieldItemValidator__init_4%(this%, p_textFieldItem%, p_min%, p_max%, p_allowOnEmpty%)
    Local l_textFieldItem%, l_min%, l_max%, l_allowOnEmpty%
    l_textFieldItem = p_textFieldItem
    l_min = p_min
    l_max = p_max
    l_allowOnEmpty = p_allowOnEmpty
    ValidatorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextFieldItemValidator__initFields(this)
    TextFieldItemValidator__uset_textFieldItem(this, l_textFieldItem)
    TextFieldItemValidator__uset_min(this, l_min)
    TextFieldItemValidator__uset_max(this, l_max)
    TextFieldItemValidator__uset_allowOnEmpty(this, l_allowOnEmpty)
    Return 0
    Return 0
End Function
Function TextFieldItemValidator__new_4%(p_textFieldItem%, p_min%, p_max%, p_allowOnEmpty%)
    Local this%
    TextFieldItemValidator__clinit()
    this = jnew(jcid_TextFieldItemValidator, jsize_TextFieldItemValidator)
    TextFieldItemValidator__init_4(this, p_textFieldItem, p_min, p_max, p_allowOnEmpty)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TextFieldItemValidator__m_isValid_0%(this%)
    Local l_booleanFactory%, l_result%, l_string%, l_textLength%, jt_0%, jt_1%, jt_2%
    l_booleanFactory = BooleanFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jgetf_TRUE(l_booleanFactory)
    l_string = jm_getString_0(TextFieldItemValidator__uget_textFieldItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_textLength = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_textLength = 0)
    If jt_0 Then
        jt_0 = (TextFieldItemValidator__uget_allowOnEmpty(this) <> 0)
    EndIf
    jt_2 = (jt_0)
    If Not jt_2 Then
        jt_1 = (l_textLength > TextFieldItemValidator__uget_min(this))
        If jt_1 Then
            jt_1 = (l_textLength < TextFieldItemValidator__uget_max(this))
        EndIf
        jt_2 = jt_1
    EndIf
    If jt_2 Then
    Else
        If (l_textLength < TextFieldItemValidator__uget_min(this)) Then
            l_result = jgetf_FALSE(l_booleanFactory)
        ElseIf (l_textLength > TextFieldItemValidator__uget_max(this)) Then
            l_result = jgetf_FALSE(l_booleanFactory)
        EndIf
    EndIf
    Return l_result
    Return 0
    Return 0
End Function
Function TextFieldItemValidator__m_toList_0%(this%)
    Local l_list%, l_string%, l_textLength%, jt_0%, l_label%, l_name%
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_string = jm_getString_0(TextFieldItemValidator__uget_textFieldItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_textLength = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_textLength > TextFieldItemValidator__uget_min(this))
    If jt_0 Then
        jt_0 = (l_textLength < TextFieldItemValidator__uget_max(this))
    EndIf
    If jt_0 Then
    Else
        l_label = jm_getLabel_0(TextFieldItemValidator__uget_textFieldItem(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_name = jm_substring_2__hII(l_label, 0, (jm_length_0(l_label) - 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_textLength < TextFieldItemValidator__uget_min(this)) Then
            jm_add_1__hS(l_list, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_name), jr_str(jls_9d2dc68bed5b0753))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (l_textLength > TextFieldItemValidator__uget_max(this)) Then
            jm_add_1__hS(l_list, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_name), jr_str(jls_2d1d9edb2f4958cb))))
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
; jstr jls_9d2dc68bed5b0753 " is to short"

