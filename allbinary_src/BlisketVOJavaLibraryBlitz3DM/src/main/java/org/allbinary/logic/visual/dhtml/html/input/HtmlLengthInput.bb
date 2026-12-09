; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlLengthInput extends HtmlValueInput
; jfield HtmlLengthInput MAXLENGTH SIZE length size
Global HtmlLengthInput__sinit% = 0
Function HtmlLengthInput__clinit%()
    If (HtmlLengthInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlLengthInput__sinit = 1
    HtmlValueInput__clinit()
    Return 0
    Return 0
End Function
Function HtmlLengthInput__initFields%(this%)
    HtmlLengthInput__uset_MAXLENGTH(this, jr_str(jls_1ee1fe71d351f943))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlLengthInput__uset_SIZE(this, jr_str(jls_62e5cef85d46f1a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlLengthInput__init_5%(this%, p_before%, p_type%, p_name%, p_value%, p_after%)
    Local l_before%, l_type%, l_name%, l_value%, l_after%
    l_before = p_before
    l_type = p_type
    l_name = p_name
    l_value = p_value
    l_after = p_after
    HtmlValueInput__init_5(this, l_before, l_type, l_name, l_value, l_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlLengthInput__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlLengthInput__new_5%(p_before%, p_type%, p_name%, p_value%, p_after%)
    Local this%
    HtmlLengthInput__clinit()
    this = jnew(jcid_HtmlLengthInput, jsize_HtmlLengthInput)
    HtmlLengthInput__init_5(this, p_before, p_type, p_name, p_value, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlLengthInput__m_setMaxLength_1__pO%(this%, p_length%)
    Local l_length%
    l_length = p_length
    HtmlLengthInput__uset_length(this, jr_newString1(jm_toString_0(l_length)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlLengthInput__u_addAttribute_2__hSI(this, HtmlLengthInput__uget_MAXLENGTH(this), HtmlLengthInput__uget_length(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlLengthInput__m_setSize_1__pO%(this%, p_size%)
    Local l_size%
    l_size = p_size
    HtmlLengthInput__uset_size(this, jr_newString1(jm_toString_0(l_size)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlLengthInput__u_addAttribute_2__hSO(this, HtmlLengthInput__uget_MAXLENGTH(this), HtmlLengthInput__uget_size(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1ee1fe71d351f943 "MAXLENGTH"
; jstr jls_62e5cef85d46f1a5 "SIZE"

