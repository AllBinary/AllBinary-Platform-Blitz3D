; jpackage org.allbinary.logic.visual.dhtml.html.select
; jclass HtmlSelect extends HtmlTag
; jfield HtmlSelect END STARTSELECT ENDSELECT SIZE NAME STARTOPTION SELETED ENDOPTION before name after size selected options multiple isMultipleSelect
Global HtmlSelect__sinit% = 0
Function HtmlSelect__clinit%()
    If (HtmlSelect__sinit <> 0) Then
        Return 0
    EndIf
    HtmlSelect__sinit = 1
    HtmlTag__clinit()
    Return 0
    Return 0
End Function
Function HtmlSelect__initFields%(this%)
    HtmlSelect__uset_END(this, jr_str(jls_cedf8da05466bb54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__uset_STARTSELECT(this, jr_str(jls_90eacb0512e0d3b8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__uset_ENDSELECT(this, jr_str(jls_331b24ea6b72bb2b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__uset_SIZE(this, jr_str(jls_2de2b631f7a0e704))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__uset_NAME(this, jr_str(jls_b82ef3bb319ee62b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__uset_STARTOPTION(this, jr_str(jls_2c71cff2003b0e97))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__uset_SELETED(this, jr_str(jls_c841881b7f65d9e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__uset_ENDOPTION(this, jr_str(jls_f3faf3906a86861b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__uset_multiple(this, jr_str(jls_ce495ab8d79db0d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__uset_isMultipleSelect(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlSelect__init_4%(this%, p_before%, p_size%, p_name%, p_after%)
    Local l_before%, l_size%, l_name%, l_after%
    l_before = p_before
    l_size = p_size
    l_name = p_name
    l_after = p_after
    HtmlTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlSelect__initFields(this)
    HtmlSelect__uset_before(this, l_before)
    HtmlSelect__uset_size(this, l_size)
    HtmlSelect__uset_name(this, l_name)
    HtmlSelect__uset_after(this, l_after)
    HtmlSelect__uset_options(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlSelect__new_4%(p_before%, p_size%, p_name%, p_after%)
    Local this%
    HtmlSelect__clinit()
    this = jnew(jcid_HtmlSelect, jsize_HtmlSelect)
    HtmlSelect__init_4(this, p_before, p_size, p_name, p_after)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlSelect__m_addOption_1__pS%(this%, p_key%)
    Local l_key%
    l_key = p_key
    jm_add_1__hS(HtmlSelect__uget_options(this), l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlSelect__m_addOptions_1__pS%(this%, p_fileName%)
    Local l_fileName%, l_lineReader%, l_option%, jt_0%, l_e%
    l_fileName = p_fileName
    Repeat
        l_lineReader = LineReader__new_1(l_fileName)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_hasNext_0(l_lineReader) <> 0)
            l_option = jm_next_0(l_lineReader)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addOption_1__hS(this, l_option)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_addOption_1__hS(this, jr_str(jls_902b0d55fddef6f8))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlSelect__m_setSelected_1__pS%(this%, p_selected%)
    Local l_selected%
    l_selected = p_selected
    HtmlSelect__uset_selected(this, l_selected)
    Return 0
    Return 0
End Function
Function HtmlSelect__m_isMultiple_0%(this%)
    Return HtmlSelect__uget_isMultipleSelect(this)
    Return 0
    Return 0
End Function
Function HtmlSelect__m_setMultiple_1__pZ%(this%, p_value%)
    Local l_value%
    l_value = p_value
    HtmlSelect__uset_isMultipleSelect(this, l_value)
    Return 0
    Return 0
End Function
Function HtmlSelect__m_getOptions_0%(this%)
    Local l_stringUtil%, l_result%, l_optionsArray%, l_optionsSize%, l_i%, jfirst_N70350%, l_value%
    Local jt_0%
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jgetf_EMPTY_STRING(l_stringUtil)
    l_optionsArray = jm_toArray_0(HtmlSelect__uget_options(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_optionsSize = jr_alen(l_optionsArray)
    l_i = 0
    jfirst_N70350 = 1
    Repeat
        If (Not jfirst_N70350) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N70350 = 0
        If (Not (l_i < l_optionsSize)) Then
            Exit
        EndIf
        l_value = jr_aget(l_optionsArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_value <> 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_value, jgetf_EMPTY_STRING(l_stringUtil)) <> 0)
        EndIf
        If jt_0 Then
            l_result = jr_concat(l_result, HtmlSelect__uget_STARTOPTION(this))
            l_result = jr_concat(l_result, HtmlSelect__uget_END(this))
            l_result = jr_concat(l_result, l_value)
            l_result = jr_concat(l_result, HtmlSelect__uget_ENDOPTION(this))
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_result
    Return 0
    Return 0
End Function
Function HtmlSelect__m_toString_0%(this%)
    Local l_stringUtil%, l_result%, l_attributeKeys%, l_attributeSize%, l_i%, jfirst_N71111%
    Local l_key%, l_value%, jt_0%
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jgetf_EMPTY_STRING(l_stringUtil)
    l_attributeKeys = jm_toArray_0(jm_keySet_0(HtmlSelect__uget_otherAttributes(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_attributeSize = jr_alen(l_attributeKeys)
    l_result = HtmlSelect__uget_before(this)
    l_result = jr_concat(l_result, HtmlSelect__uget_STARTSELECT(this))
    l_result = jr_concat(l_result, HtmlSelect__uget_NAME(this))
    l_result = jr_concat(l_result, HtmlSelect__uget_name(this))
    l_result = jr_concat(l_result, jr_str(jls_8fad489673dfb34c))
    l_result = jr_concat(l_result, HtmlSelect__uget_SIZE(this))
    l_result = jr_concat(l_result, HtmlSelect__uget_size(this))
    l_result = jr_concat(l_result, jr_str(jls_8fad489673dfb34c))
    l_i = 0
    jfirst_N71111 = 1
    Repeat
        If (Not jfirst_N71111) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N71111 = 0
        If (Not (l_i < l_attributeSize)) Then
            Exit
        EndIf
        l_key = jr_aget(l_attributeKeys, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(HtmlSelect__uget_otherAttributes(this), l_key)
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
    If (jm_isMultiple_0(this) <> 0) Then
        l_result = jr_concat(l_result, jr_concat(jr_concat(jr_str(jls_7215ee9c7d9dc229), HtmlSelect__uget_multiple(this)), jr_str(jls_7215ee9c7d9dc229)))
    EndIf
    l_result = jr_concat(l_result, HtmlSelect__uget_END(this))
    l_result = jr_concat(l_result, jr_strOf(jm_getOptions_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jr_concat(l_result, HtmlSelect__uget_ENDSELECT(this))
    l_result = jr_concat(l_result, HtmlSelect__uget_after(this))
    Return l_result
    Return 0
    Return 0
End Function
; jstr jls_15b400f399c6b999 "=~0022"
; jstr jls_2c71cff2003b0e97 "<OPTION"
; jstr jls_2de2b631f7a0e704 "SIZE=~0022"
; jstr jls_331b24ea6b72bb2b "</SELECT>"
; jstr jls_7215ee9c7d9dc229 " "
; jstr jls_8fad489673dfb34c "~0022 "
; jstr jls_902b0d55fddef6f8 "Error"
; jstr jls_90eacb0512e0d3b8 "<SELECT "
; jstr jls_b82ef3bb319ee62b "NAME=~0022"
; jstr jls_c841881b7f65d9e6 "SELECTED"
; jstr jls_ce495ab8d79db0d3 "multiple"
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_f3faf3906a86861b "</OPTION>"

