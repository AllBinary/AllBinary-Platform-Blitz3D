; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlPasswordInput extends HtmlLengthInput
Global HtmlPasswordInput__sinit% = 0
Function HtmlPasswordInput__clinit%()
    If (HtmlPasswordInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlPasswordInput__sinit = 1
    HtmlLengthInput__clinit()
    Return 0
    Return 0
End Function
Function HtmlPasswordInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlPasswordInput__init_4%(this%, p_before%, p_name%, p_value%, p_after%)
    Local l_before%, l_name%, l_value%, l_after%
    l_before = p_before
    l_name = p_name
    l_value = p_value
    l_after = p_after
    HtmlLengthInput__init_5(this, l_before, jgetf_PASSWORD(HtmlInputData__s_getInstance_0()), l_name, l_value, l_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlPasswordInput__initFields(this)
    HtmlPasswordInput__u_setSize_1__hO(this, Integer__new_1(32))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlPasswordInput__u_setMaxLength_1__hO(this, Integer__new_1(128))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlPasswordInput__new_4%(p_before%, p_name%, p_value%, p_after%)
    Local this%
    HtmlPasswordInput__clinit()
    this = jnew(jcid_HtmlPasswordInput, jsize_HtmlPasswordInput)
    HtmlPasswordInput__init_4(this, p_before, p_name, p_value, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

