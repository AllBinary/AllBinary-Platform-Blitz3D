; jpackage org.allbinary.logic.visual.dhtml.html.table
; jclass HtmlRow extends HtmlTag
; jfield HtmlRow END START ENDTAG numberOfColumns before after htmlCellsVector
Global HtmlRow__sinit% = 0
Function HtmlRow__clinit%()
    If (HtmlRow__sinit <> 0) Then
        Return 0
    EndIf
    HtmlRow__sinit = 1
    HtmlTag__clinit()
    Return 0
    Return 0
End Function
Function HtmlRow__initFields%(this%)
    HtmlRow__uset_END(this, jr_str(jls_cedf8da05466bb54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlRow__uset_START(this, jr_str(jls_6e60d04ee1bae053))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlRow__uset_ENDTAG(this, jr_str(jls_07f30096ac198088))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlRow__uset_numberOfColumns(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlRow__init_2%(this%, p_before%, p_after%)
    Local l_before%, l_after%
    l_before = p_before
    l_after = p_after
    HtmlTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlRow__initFields(this)
    HtmlRow__uset_before(this, jr_newString1(l_before))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlRow__uset_after(this, jr_newString1(l_after))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlRow__uset_htmlCellsVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlRow__new_2%(p_before%, p_after%)
    Local this%
    HtmlRow__clinit()
    this = jnew(jcid_HtmlRow, jsize_HtmlRow)
    HtmlRow__init_2(this, p_before, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlRow__m_addCell_1__pO%(this%, p_htmlCell%)
    Local l_htmlCell%
    l_htmlCell = p_htmlCell
    jm_add_1__hO(HtmlRow__uget_htmlCellsVector(this), l_htmlCell)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlRow__uset_numberOfColumns(this, (HtmlRow__uget_numberOfColumns(this) + 1))
    Return 0
    Return 0
End Function
Function HtmlRow__m_getNumberOfColumns_0%(this%)
    Return HtmlRow__uget_numberOfColumns(this)
    Return 0
    Return 0
End Function
Function HtmlRow__m_toString_0%(this%)
    Local l_stringUtil%, l_result%, l_attributeKeys%, l_attributeSize%, l_cellSize%, l_i%, jfirst_N68501%
    Local l_key%, l_value%, jt_0%, jfirst_N68896%
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jgetf_EMPTY_STRING(l_stringUtil)
    l_attributeKeys = jm_toArray_0(jm_keySet_0(HtmlRow__uget_otherAttributes(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_attributeSize = jr_alen(l_attributeKeys)
    l_cellSize = jm_size_0(HtmlRow__uget_htmlCellsVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = HtmlRow__uget_before(this)
    l_result = jr_concat(l_result, HtmlRow__uget_START(this))
    l_result = jr_concat(l_result, jr_str(jls_7215ee9c7d9dc229))
    l_i = 0
    jfirst_N68501 = 1
    Repeat
        If (Not jfirst_N68501) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N68501 = 0
        If (Not (l_i < l_attributeSize)) Then
            Exit
        EndIf
        l_key = jr_aget(l_attributeKeys, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(HtmlRow__uget_otherAttributes(this), l_key)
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
    l_result = jr_concat(l_result, HtmlRow__uget_END(this))
    l_i = 0
    jfirst_N68896 = 1
    Repeat
        If (Not jfirst_N68896) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N68896 = 0
        If (Not (l_i < l_cellSize)) Then
            Exit
        EndIf
        l_result = jr_concat(l_result, jm_toString_0(jm_get_1__hI(HtmlRow__uget_htmlCellsVector(this), l_i)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jr_concat(l_result, jr_str(jls_7215ee9c7d9dc229))
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jr_concat(l_result, HtmlRow__uget_ENDTAG(this))
    l_result = jr_concat(l_result, HtmlRow__uget_after(this))
    Return l_result
    Return 0
    Return 0
End Function
; jstr jls_07f30096ac198088 "</tr>"
; jstr jls_15b400f399c6b999 "=~0022"
; jstr jls_6e60d04ee1bae053 "<tr "
; jstr jls_7215ee9c7d9dc229 " "
; jstr jls_8fad489673dfb34c "~0022 "
; jstr jls_cedf8da05466bb54 ">"

