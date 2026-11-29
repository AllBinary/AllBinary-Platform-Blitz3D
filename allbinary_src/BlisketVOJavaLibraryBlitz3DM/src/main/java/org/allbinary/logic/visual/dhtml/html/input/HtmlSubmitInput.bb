; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlSubmitInput extends HtmlValueInput
Global HtmlSubmitInput__sinit% = 0
Function HtmlSubmitInput__clinit%()
    If (HtmlSubmitInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlSubmitInput__sinit = 1
    HtmlValueInput__clinit()
    Return 0
    Return 0
End Function
Function HtmlSubmitInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlSubmitInput__init_4%(this%, p_before%, p_name%, p_value%, p_after%)
    Local l_before%, l_name%, l_value%, l_after%
    l_before = p_before
    l_name = p_name
    l_value = p_value
    l_after = p_after
    HtmlValueInput__init_5(this, l_before, jgetf_SUBMIT(HtmlInputData__s_getInstance_0()), l_name, l_value, l_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSubmitInput__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlSubmitInput__new_4%(p_before%, p_name%, p_value%, p_after%)
    Local this%
    HtmlSubmitInput__clinit()
    this = jnew(jcid_HtmlSubmitInput, jsize_HtmlSubmitInput)
    HtmlSubmitInput__init_4(this, p_before, p_name, p_value, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

