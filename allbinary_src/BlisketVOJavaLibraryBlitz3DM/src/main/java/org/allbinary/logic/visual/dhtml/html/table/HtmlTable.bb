; jpackage org.allbinary.logic.visual.dhtml.html.table
; jclass HtmlTable extends HtmlTag
; jfield HtmlTable END START ENDTAG CLASS DIRECTION ID LANG UNITS BORDER CELLPADDING CELLSPACING COLS FLOAT FRAME RULES STYLE BORDERCOLLAPSE numberOfColumns before border cellpadding cellspacing style name after htmlRowsVector
Global HtmlTable__sinit% = 0
Function HtmlTable__clinit%()
    If (HtmlTable__sinit <> 0) Then
        Return 0
    EndIf
    HtmlTable__sinit = 1
    HtmlTag__clinit()
    Return 0
    Return 0
End Function
Function HtmlTable__initFields%(this%)
    HtmlTable__uset_END(this, jr_str(jls_cedf8da05466bb54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_START(this, jr_str(jls_6fc4c0b097489f50))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_ENDTAG(this, jr_str(jls_fa660a8ad5055476))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_CLASS(this, jr_str(jls_a2f2ed4f8ebc2cbb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_DIRECTION(this, jr_str(jls_736007832d2167ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_ID(this, jr_str(jls_b80bb7740288fda1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_LANG(this, jr_str(jls_7572559ca86e781b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_UNITS(this, jr_str(jls_b98b3dfbd27e710e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_BORDER(this, jr_str(jls_2de42fbb00305f82))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_CELLPADDING(this, jr_str(jls_4da23ea1bc1fd952))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_CELLSPACING(this, jr_str(jls_f13673f52b0d9e7c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_COLS(this, jr_str(jls_07d43db2a74336dc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_FLOAT(this, jr_str(jls_546ade640b6edfbc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_FRAME(this, jr_str(jls_dcf3e36ee8115282))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_RULES(this, jr_str(jls_a4f86f7bfc24194b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_STYLE(this, jr_str(jls_a1b01e734b573fca))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_BORDERCOLLAPSE(this, jr_str(jls_0f49ce8733ec0259))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__uset_numberOfColumns(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlTable__init_4%(this%, p_before%, p_cellpadding%, p_cellspacing%, p_after%)
    Local l_before%, l_cellpadding%, l_cellspacing%, l_after%
    l_before = p_before
    l_cellpadding = p_cellpadding
    l_cellspacing = p_cellspacing
    l_after = p_after
    HtmlTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__initFields(this)
    HtmlTable__uset_before(this, l_before)
    HtmlTable__uset_cellpadding(this, l_cellpadding)
    HtmlTable__uset_cellspacing(this, l_cellspacing)
    HtmlTable__uset_after(this, l_after)
    HtmlTable__uset_htmlRowsVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__u_addAttribute_2__hSS(this, HtmlTable__uget_BORDER(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__u_addAttribute_2__hSS(this, HtmlTable__uget_CELLPADDING(this), HtmlTable__uget_cellpadding(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__u_addAttribute_2__hSS(this, HtmlTable__uget_CELLSPACING(this), HtmlTable__uget_cellspacing(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlTable__u_addAttribute_2__hSS(this, HtmlTable__uget_STYLE(this), HtmlTable__uget_BORDERCOLLAPSE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlTable__new_4%(p_before%, p_cellpadding%, p_cellspacing%, p_after%)
    Local this%
    HtmlTable__clinit()
    this = jnew(jcid_HtmlTable, jsize_HtmlTable)
    HtmlTable__init_4(this, p_before, p_cellpadding, p_cellspacing, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlTable__m_addRow_1__pO%(this%, p_htmlRow%)
    Local l_htmlRow%
    l_htmlRow = p_htmlRow
    If (HtmlTable__uget_numberOfColumns(this) < jm_getNumberOfColumns_0(l_htmlRow)) Then
        HtmlTable__uset_numberOfColumns(this, jm_getNumberOfColumns_0(l_htmlRow))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_add_1__hO(HtmlTable__uget_htmlRowsVector(this), l_htmlRow)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlTable__m_toString_0%(this%)
    Local l_stringUtil%, l_result%, l_attributeKeys%, l_i%, jfirst_N69551%, l_key%, l_value%
    Local jt_0%, l_size%, jfirst_N70003%
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jgetf_EMPTY_STRING(l_stringUtil)
    l_attributeKeys = jm_toArray_0(jm_keySet_0(HtmlTable__uget_otherAttributes(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = HtmlTable__uget_before(this)
    l_result = jr_concat(l_result, HtmlTable__uget_START(this))
    l_result = jr_concat(l_result, jr_str(jls_7215ee9c7d9dc229))
    l_i = 0
    jfirst_N69551 = 1
    Repeat
        If (Not jfirst_N69551) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N69551 = 0
        If (Not (l_i < jr_alen(l_attributeKeys))) Then
            Exit
        EndIf
        l_key = jr_aget(l_attributeKeys, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(HtmlTable__uget_otherAttributes(this), l_key)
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
    l_result = jr_concat(l_result, HtmlTable__uget_END(this))
    l_size = jm_size_0(HtmlTable__uget_htmlRowsVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N70003 = 1
    Repeat
        If (Not jfirst_N70003) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N70003 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_result = jr_concat(l_result, jm_toString_0(jm_get_1__hI(HtmlTable__uget_htmlRowsVector(this), l_i)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jr_concat(l_result, jr_str(jls_7215ee9c7d9dc229))
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jr_concat(l_result, HtmlTable__uget_ENDTAG(this))
    l_result = jr_concat(l_result, HtmlTable__uget_after(this))
    Return l_result
    Return 0
    Return 0
End Function
; jstr jls_07d43db2a74336dc "cols"
; jstr jls_0f49ce8733ec0259 "border-collapse: collapse"
; jstr jls_15b400f399c6b999 "=~0022"
; jstr jls_2de42fbb00305f82 "border"
; jstr jls_4da23ea1bc1fd952 "cellpadding"
; jstr jls_546ade640b6edfbc "float"
; jstr jls_6fc4c0b097489f50 "<table "
; jstr jls_7215ee9c7d9dc229 " "
; jstr jls_736007832d2167ba "dir"
; jstr jls_7572559ca86e781b "lang"
; jstr jls_8fad489673dfb34c "~0022 "
; jstr jls_a1b01e734b573fca "style"
; jstr jls_a2f2ed4f8ebc2cbb "class"
; jstr jls_a4f86f7bfc24194b "rules"
; jstr jls_b80bb7740288fda1 "id"
; jstr jls_b98b3dfbd27e710e "units"
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_dcf3e36ee8115282 "frame"
; jstr jls_f13673f52b0d9e7c "cellspacing"
; jstr jls_fa660a8ad5055476 "</table>"

