; jpackage org.allbinary.logic.visual.dhtml.html
; jclass HtmlForm extends Object
; jfield HtmlForm FORMBEGIN END FORMEND ACTION GET POST METHODS METHOD method action inputs
Global HtmlForm__sinit% = 0
Function HtmlForm__clinit%()
    If (HtmlForm__sinit <> 0) Then
        Return 0
    EndIf
    HtmlForm__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlForm__initFields%(this%)
    Local jt_0%, jt_1%
    HtmlForm__uset_FORMBEGIN(this, jr_str(jls_7e00e53631840817))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlForm__uset_END(this, jr_str(jls_cedf8da05466bb54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlForm__uset_FORMEND(this, jr_str(jls_6267e0dce4f44c4e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlForm__uset_ACTION(this, jr_str(jls_e1e56fa36cbf1abe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlForm__uset_GET(this, jr_str(jls_4e04de18e1002a7a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlForm__uset_POST(this, jr_str(jls_8f83ea3174a26b3c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, HtmlForm__uget_GET(this))
    jr_aput(jt_0, 1, HtmlForm__uget_POST(this))
    HtmlForm__uset_METHODS(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlForm__uset_METHOD(this, jr_str(jls_74fc3f5817370698))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlForm__init_1%(this%, p_action%)
    Local l_action%
    l_action = p_action
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlForm__initFields(this)
    HtmlForm__uset_action(this, l_action)
    HtmlForm__uset_inputs(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlForm__new_1%(p_action%)
    Local this%
    HtmlForm__clinit()
    this = jnew(jcid_HtmlForm, jsize_HtmlForm)
    HtmlForm__init_1(this, p_action)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlForm__m_setPost_0%(this%)
    HtmlForm__uset_method(this, HtmlForm__uget_POST(this))
    Return 0
    Return 0
End Function
Function HtmlForm__m_setGet_0%(this%)
    HtmlForm__uset_method(this, HtmlForm__uget_GET(this))
    Return 0
    Return 0
End Function
Function HtmlForm__m_addInput_1__pO%(this%, p_htmlInput%)
    Local l_htmlInput%
    l_htmlInput = p_htmlInput
    jm_add_1__hO(HtmlForm__uget_inputs(this), l_htmlInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlForm__m_addTable_1__pO%(this%, p_htmlTable%)
    Local l_htmlTable%
    l_htmlTable = p_htmlTable
    jm_add_1__hO(HtmlForm__uget_inputs(this), l_htmlTable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlForm__m_toString_0%(this%)
    Local l_stringUtil%, l_result%, l_inputArray%, l_inputSize%, l_i%, jfirst_N69034%
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jgetf_EMPTY_STRING(l_stringUtil)
    l_inputArray = jm_toArray_0(HtmlForm__uget_inputs(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputSize = jr_alen(l_inputArray)
    l_result = HtmlForm__uget_FORMBEGIN(this)
    l_result = jr_concat(l_result, HtmlForm__uget_METHOD(this))
    l_result = jr_concat(l_result, HtmlForm__uget_method(this))
    l_result = jr_concat(l_result, jr_str(jls_8fad489673dfb34c))
    l_result = jr_concat(l_result, HtmlForm__uget_ACTION(this))
    l_result = jr_concat(l_result, HtmlForm__uget_action(this))
    l_result = jr_concat(l_result, jr_str(jls_8fad489673dfb34c))
    l_result = jr_concat(l_result, HtmlForm__uget_END(this))
    l_i = 0
    jfirst_N69034 = 1
    Repeat
        If (Not jfirst_N69034) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N69034 = 0
        If (Not (l_i < l_inputSize)) Then
            Exit
        EndIf
        l_result = jr_concat(l_result, jm_toString_0(jr_aget(l_inputArray, l_i)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jr_concat(l_result, jr_str(jls_7215ee9c7d9dc229))
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jr_concat(l_result, HtmlForm__uget_FORMEND(this))
    Return l_result
    Return 0
    Return 0
End Function
; jstr jls_4e04de18e1002a7a "GET~0022"
; jstr jls_6267e0dce4f44c4e "</form>"
; jstr jls_7215ee9c7d9dc229 " "
; jstr jls_74fc3f5817370698 "METHOD=~0022"
; jstr jls_7e00e53631840817 "<form "
; jstr jls_8f83ea3174a26b3c "POST~0022"
; jstr jls_8fad489673dfb34c "~0022 "
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_e1e56fa36cbf1abe "ACTION=~0022"

