; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlInput extends HtmlTag
; jfield HtmlInput END STARTINPUT ENDINPUT TYPE NAME before type name after
Global HtmlInput__sinit% = 0
Function HtmlInput__clinit%()
    If (HtmlInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlInput__sinit = 1
    HtmlTag__clinit()
    Return 0
    Return 0
End Function
Function HtmlInput__initFields%(this%)
    HtmlInput__uset_END(this, jr_str(jls_cedf8da05466bb54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInput__uset_STARTINPUT(this, jr_str(jls_0a9db5a2fc7f0079))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInput__uset_ENDINPUT(this, jr_str(jls_aa0801fc70c14280))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInput__uset_TYPE(this, jr_str(jls_9c05082df2761883))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInput__uset_NAME(this, jr_str(jls_b82ef3bb319ee62b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlInput__init_4%(this%, p_before%, p_type%, p_name%, p_after%)
    Local l_before%, l_type%, l_name%, l_after%
    l_before = p_before
    l_type = p_type
    l_name = p_name
    l_after = p_after
    HtmlTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInput__initFields(this)
    HtmlInput__uset_before(this, l_before)
    HtmlInput__uset_type(this, l_type)
    HtmlInput__uset_name(this, l_name)
    HtmlInput__uset_after(this, l_after)
    Return 0
    Return 0
End Function
Function HtmlInput__new_4%(p_before%, p_type%, p_name%, p_after%)
    Local this%
    HtmlInput__clinit()
    this = jnew(jcid_HtmlInput, jsize_HtmlInput)
    HtmlInput__init_4(this, p_before, p_type, p_name, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlInput__m_toString_0%(this%)
    Local l_stringUtil%, l_result%, l_attributeKeys%, l_attributeSize%, l_i%, jfirst_N67178%
    Local l_key%, l_value%, jt_0%
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jgetf_EMPTY_STRING(l_stringUtil)
    l_attributeKeys = jm_toArray_0(jm_keySet_0(HtmlInput__uget_otherAttributes(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_attributeSize = jr_alen(l_attributeKeys)
    l_result = HtmlInput__uget_before(this)
    l_result = jr_concat(l_result, HtmlInput__uget_STARTINPUT(this))
    l_result = jr_concat(l_result, HtmlInput__uget_TYPE(this))
    l_result = jr_concat(l_result, HtmlInput__uget_type(this))
    l_result = jr_concat(l_result, jr_str(jls_8fad489673dfb34c))
    l_result = jr_concat(l_result, HtmlInput__uget_NAME(this))
    l_result = jr_concat(l_result, HtmlInput__uget_name(this))
    l_result = jr_concat(l_result, jr_str(jls_8fad489673dfb34c))
    l_i = 0
    jfirst_N67178 = 1
    Repeat
        If (Not jfirst_N67178) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N67178 = 0
        If (Not (l_i < l_attributeSize)) Then
            Exit
        EndIf
        l_key = jr_aget(l_attributeKeys, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(HtmlInput__uget_otherAttributes(this), l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_value <> 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_value, jgetf_EMPTY_STRING(l_stringUtil)) <> 0)
        EndIf
        If jt_0 Then
            l_result = jr_concat(l_result, l_key)
            l_result = jr_concat(l_result, jr_str(jls_15b400f399c6b999))
            l_result = jr_concat(l_result, l_value)
            l_result = jr_concat(l_result, jr_str(jls_8fad489673dfb34c))
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jr_concat(l_result, HtmlInput__uget_END(this))
    l_result = jr_concat(l_result, HtmlInput__uget_ENDINPUT(this))
    l_result = jr_concat(l_result, HtmlInput__uget_after(this))
    Return l_result
    Return 0
    Return 0
End Function
; jstr jls_0a9db5a2fc7f0079 "<INPUT "
; jstr jls_15b400f399c6b999 "=~0022"
; jstr jls_8fad489673dfb34c "~0022 "
; jstr jls_9c05082df2761883 "TYPE=~0022"
; jstr jls_aa0801fc70c14280 "</INPUT>"
; jstr jls_b82ef3bb319ee62b "NAME=~0022"
; jstr jls_cedf8da05466bb54 ">"

