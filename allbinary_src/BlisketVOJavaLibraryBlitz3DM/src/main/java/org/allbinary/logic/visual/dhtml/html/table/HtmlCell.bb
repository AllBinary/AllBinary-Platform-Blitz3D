; jpackage org.allbinary.logic.visual.dhtml.html.table
; jclass HtmlCell extends HtmlTag
; jfield HtmlCell END START ENDTAG HEIGHT WIDTH height width before body after
Global HtmlCell__sinit% = 0
Function HtmlCell__clinit%()
    If (HtmlCell__sinit <> 0) Then
        Return 0
    EndIf
    HtmlCell__sinit = 1
    HtmlTag__clinit()
    Return 0
    Return 0
End Function
Function HtmlCell__initFields%(this%)
    HtmlCell__uset_END(this, jr_str(jls_cedf8da05466bb54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__uset_START(this, jr_str(jls_9aca3c19bda99f30))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__uset_ENDTAG(this, jr_str(jls_9d8391103d027148))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__uset_HEIGHT(this, jr_str(jls_b435e227d5dd201e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__uset_WIDTH(this, jr_str(jls_eaae26a6fb20ed3e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlCell__init_4%(this%, p_before%, p_width%, p_height%, p_after%)
    Local l_before%, l_width%, l_height%, l_after%
    l_before = p_before
    l_width = p_width
    l_height = p_height
    l_after = p_after
    HtmlTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__initFields(this)
    HtmlCell__uset_before(this, jr_newString1(l_before))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__uset_after(this, jr_newString1(l_after))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__uset_height(this, jr_newString1(l_height))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__uset_width(this, jr_newString1(l_width))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__u_addAttribute_2__hSS(this, HtmlCell__uget_HEIGHT(this), HtmlCell__uget_height(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCell__u_addAttribute_2__hSS(this, HtmlCell__uget_WIDTH(this), HtmlCell__uget_width(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlCell__new_4%(p_before%, p_width%, p_height%, p_after%)
    Local this%
    HtmlCell__clinit()
    this = jnew(jcid_HtmlCell, jsize_HtmlCell)
    HtmlCell__init_4(this, p_before, p_width, p_height, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlCell__m_addText_1__pS%(this%, p_body%)
    Local l_body%
    l_body = p_body
    HtmlCell__uset_body(this, l_body)
    Return 0
    Return 0
End Function
Function HtmlCell__m_toString_0%(this%)
    Local l_stringUtil%, l_result%, l_attributeKeys%, l_attributeSize%, l_i%, jfirst_N67293%
    Local l_key%, l_value%, jt_0%
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jgetf_EMPTY_STRING(l_stringUtil)
    l_attributeKeys = jm_toArray_0(jm_keySet_0(HtmlCell__uget_otherAttributes(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_attributeSize = jr_alen(l_attributeKeys)
    l_result = HtmlCell__uget_before(this)
    l_result = jr_concat(l_result, HtmlCell__uget_START(this))
    l_result = jr_concat(l_result, jr_str(jls_7215ee9c7d9dc229))
    l_i = 0
    jfirst_N67293 = 1
    Repeat
        If (Not jfirst_N67293) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N67293 = 0
        If (Not (l_i < l_attributeSize)) Then
            Exit
        EndIf
        l_key = jr_aget(l_attributeKeys, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(HtmlCell__uget_otherAttributes(this), l_key)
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
    l_result = jr_concat(l_result, HtmlCell__uget_END(this))
    l_result = jr_concat(l_result, HtmlCell__uget_body(this))
    l_result = jr_concat(l_result, HtmlCell__uget_ENDTAG(this))
    l_result = jr_concat(l_result, HtmlCell__uget_after(this))
    Return l_result
    Return 0
    Return 0
End Function
; jstr jls_15b400f399c6b999 "=~0022"
; jstr jls_7215ee9c7d9dc229 " "
; jstr jls_8fad489673dfb34c "~0022 "
; jstr jls_9aca3c19bda99f30 "<td "
; jstr jls_9d8391103d027148 "</td>"
; jstr jls_b435e227d5dd201e "height"
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_eaae26a6fb20ed3e "width"

