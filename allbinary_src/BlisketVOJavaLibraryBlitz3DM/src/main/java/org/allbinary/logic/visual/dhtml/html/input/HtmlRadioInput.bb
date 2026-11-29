; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlRadioInput extends HtmlValueInput
; jfield HtmlRadioInput CHECKED
Global HtmlRadioInput__sinit% = 0
Function HtmlRadioInput__clinit%()
    If (HtmlRadioInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlRadioInput__sinit = 1
    HtmlValueInput__clinit()
    Return 0
    Return 0
End Function
Function HtmlRadioInput__initFields%(this%)
    HtmlRadioInput__uset_CHECKED(this, jr_str(jls_3793ea52a7be2d7d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlRadioInput__init_4%(this%, p_before%, p_name%, p_value%, p_after%)
    Local l_before%, l_name%, l_value%, l_after%
    l_before = p_before
    l_name = p_name
    l_value = p_value
    l_after = p_after
    HtmlValueInput__init_5(this, l_before, jgetf_RADIO(HtmlInputData__s_getInstance_0()), l_name, l_value, l_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlRadioInput__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlRadioInput__new_4%(p_before%, p_name%, p_value%, p_after%)
    Local this%
    HtmlRadioInput__clinit()
    this = jnew(jcid_HtmlRadioInput, jsize_HtmlRadioInput)
    HtmlRadioInput__init_4(this, p_before, p_name, p_value, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlRadioInput__m_setSelected_0%(this%)
    HtmlValueInput__m_addAttribute_2__hSS(this, HtmlRadioInput__uget_CHECKED(this), jgetf_TRUE_STRING(BooleanFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3793ea52a7be2d7d "checked"

