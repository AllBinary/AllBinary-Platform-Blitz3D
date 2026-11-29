; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlTextInput extends HtmlLengthInput
Global HtmlTextInput__sinit% = 0
Function HtmlTextInput__clinit%()
    If (HtmlTextInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlTextInput__sinit = 1
    HtmlLengthInput__clinit()
    Return 0
    Return 0
End Function
Function HtmlTextInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlTextInput__init_4%(this%, p_before%, p_name%, p_value%, p_after%)
    Local l_before%, l_name%, l_value%, l_after%
    l_before = p_before
    l_name = p_name
    l_value = p_value
    l_after = p_after
    HtmlLengthInput__init_5(this, l_before, jgetf_TEXT(HtmlInputData__s_getInstance_0()), l_name, l_value, l_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTextInput__initFields(this)
    HtmlTextInput__u_setSize_1__hO(this, Integer__new_1(19))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTextInput__u_setMaxLength_1__hO(this, Integer__new_1(60))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlTextInput__new_4%(p_before%, p_name%, p_value%, p_after%)
    Local this%
    HtmlTextInput__clinit()
    this = jnew(jcid_HtmlTextInput, jsize_HtmlTextInput)
    HtmlTextInput__init_4(this, p_before, p_name, p_value, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

