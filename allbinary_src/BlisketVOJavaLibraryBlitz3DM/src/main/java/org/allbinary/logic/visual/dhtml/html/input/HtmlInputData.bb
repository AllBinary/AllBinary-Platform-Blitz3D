; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlInputData extends Object
; jfield HtmlInputData TEXT RADIO CHECKBOX HIDDEN IMAGE PASSWORD RESET SUBMIT TYPES
Global HtmlInputData__sinit% = 0
Global HtmlInputData__sv_instance% = 0
Function HtmlInputData__sget_instance%()
    HtmlInputData__clinit()
    Return HtmlInputData__sv_instance
    Return 0
End Function
Function HtmlInputData__sset_instance%(v%)
    HtmlInputData__clinit()
    HtmlInputData__sv_instance = v
    Return v
    Return 0
End Function
Function HtmlInputData__clinit%()
    If (HtmlInputData__sinit <> 0) Then
        Return 0
    EndIf
    HtmlInputData__sinit = 1
    Object__clinit()
    HtmlInputData__sv_instance = HtmlInputData__new_0()
    Return 0
    Return 0
End Function
Function HtmlInputData__initFields%(this%)
    Local jt_0%, jt_1%
    HtmlInputData__uset_TEXT(this, jr_str(jls_1cb251ec0d568de6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInputData__uset_RADIO(this, jr_str(jls_a398fb77df76e615))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInputData__uset_CHECKBOX(this, jr_str(jls_9fced129522f128b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInputData__uset_HIDDEN(this, jr_str(jls_662f707d5491e9bc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInputData__uset_IMAGE(this, jr_str(jls_78805a221a988e79))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInputData__uset_PASSWORD(this, jr_str(jls_5f4dcc3b5aa765d6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInputData__uset_RESET(this, jr_str(jls_86266ee937d97f81))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlInputData__uset_SUBMIT(this, jr_str(jls_c79bdf421714f508))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(9)
    jr_aput(jt_0, 0, HtmlInputData__uget_TEXT(this))
    jr_aput(jt_0, 1, HtmlInputData__uget_RADIO(this))
    jr_aput(jt_0, 2, HtmlInputData__uget_CHECKBOX(this))
    jr_aput(jt_0, 3, HtmlInputData__uget_HIDDEN(this))
    jr_aput(jt_0, 4, HtmlInputData__uget_IMAGE(this))
    jr_aput(jt_0, 5, HtmlInputData__uget_PASSWORD(this))
    jr_aput(jt_0, 6, HtmlInputData__uget_RADIO(this))
    jr_aput(jt_0, 7, HtmlInputData__uget_RESET(this))
    jr_aput(jt_0, 8, HtmlInputData__uget_SUBMIT(this))
    HtmlInputData__uset_TYPES(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlInputData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HtmlInputData__initFields(this)
    Return 0
End Function
Function HtmlInputData__new_0%()
    Local this%
    HtmlInputData__clinit()
    this = jnew(jcid_HtmlInputData, jsize_HtmlInputData)
    HtmlInputData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlInputData__s_getInstance_0%()
    HtmlInputData__clinit()
    Return HtmlInputData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_1cb251ec0d568de6 "text"
; jstr jls_5f4dcc3b5aa765d6 "password"
; jstr jls_662f707d5491e9bc "hidden"
; jstr jls_78805a221a988e79 "image"
; jstr jls_86266ee937d97f81 "reset"
; jstr jls_9fced129522f128b "checkbox"
; jstr jls_a398fb77df76e615 "radio"
; jstr jls_c79bdf421714f508 "submit"

