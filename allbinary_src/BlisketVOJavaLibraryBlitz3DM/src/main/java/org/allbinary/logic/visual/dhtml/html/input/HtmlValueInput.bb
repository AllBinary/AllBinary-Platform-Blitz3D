; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlValueInput extends HtmlInput
; jfield HtmlValueInput value VALUE
Global HtmlValueInput__sinit% = 0
Function HtmlValueInput__clinit%()
    If (HtmlValueInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlValueInput__sinit = 1
    HtmlInput__clinit()
    Return 0
    Return 0
End Function
Function HtmlValueInput__initFields%(this%)
    HtmlValueInput__uset_VALUE(this, jr_str(jls_ecc2e9c313faddb0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlValueInput__init_5%(this%, p_before%, p_type%, p_name%, p_value%, p_after%)
    Local l_before%, l_type%, l_name%, l_value%, l_after%, l_stringUtil%
    l_before = p_before
    l_type = p_type
    l_name = p_name
    l_value = p_value
    l_after = p_after
    HtmlInput__init_4(this, l_before, l_type, l_name, l_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlValueInput__initFields(this)
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlValueInput__uset_value(this, jgetf_EMPTY_STRING(l_stringUtil))
    HtmlValueInput__u_addAttribute_2__hSS(this, HtmlValueInput__uget_VALUE(this), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlValueInput__new_5%(p_before%, p_type%, p_name%, p_value%, p_after%)
    Local this%
    HtmlValueInput__clinit()
    this = jnew(jcid_HtmlValueInput, jsize_HtmlValueInput)
    HtmlValueInput__init_5(this, p_before, p_type, p_name, p_value, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_ecc2e9c313faddb0 "VALUE"

