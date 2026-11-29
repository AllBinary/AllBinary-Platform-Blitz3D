; jpackage org.allbinary.logic.visual.dhtml.style.css.property.font
; jclass FontFamilyValidation extends FontFamilyView implements ValidationInterface
; jfield FontFamilyValidation logUtil
Global FontFamilyValidation__sinit% = 0
Function FontFamilyValidation__clinit%()
    If (FontFamilyValidation__sinit <> 0) Then
        Return 0
    EndIf
    FontFamilyValidation__sinit = 1
    FontFamilyView__clinit()
    Return 0
    Return 0
End Function
Function FontFamilyValidation__initFields%(this%)
    FontFamilyValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FontFamilyValidation__init_0%(this%)
    FontFamilyView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FontFamilyValidation__initFields(this)
    Return 0
    Return 0
End Function
Function FontFamilyValidation__new_0%()
    Local this%
    FontFamilyValidation__clinit()
    this = jnew(jcid_FontFamilyValidation, jsize_FontFamilyValidation)
    FontFamilyValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FontFamilyValidation__init_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    FontFamilyView__init_1(this, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FontFamilyValidation__initFields(this)
    Return 0
    Return 0
End Function
Function FontFamilyValidation__new_1%(p_node%)
    Local this%
    FontFamilyValidation__clinit()
    this = jnew(jcid_FontFamilyValidation, jsize_FontFamilyValidation)
    FontFamilyValidation__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FontFamilyValidation__m_isValid_0%(this%)
    Local l_valid%, jt_0%, l_e%
    Repeat
        l_valid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(FontFamilyValidation__uget_logUtil(this), jr_str(jls_27489bfc013694db), this, jgetf_IS_VALID(FontFamilyValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(FontFamilyValidation__uget_logUtil(this), jr_concat(jr_str(jls_c40b29ba93f5a49f), jr_strOf(l_valid)), this, jgetf_IS_VALID(FontFamilyValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_valid
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FontFamilyValidation__uget_logUtil(this), jr_str(jls_5098e7fd8387788f), this, jgetf_IS_VALID(FontFamilyValidation__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FontFamilyValidation__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_e4ea87f6f00b9858))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FontFamilyValidation__uget_logUtil(this), jr_str(jls_1b53119f0ad9ba5a), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_8717f89fed0c16f2)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FontFamilyValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function FontFamilyValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_1b53119f0ad9ba5a "Failed to generate validation info error"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_27489bfc013694db "FontFamilyValidation"
; jstr jls_5098e7fd8387788f "Failed to validate data"
; jstr jls_8717f89fed0c16f2 "Error Validating Data"
; jstr jls_c40b29ba93f5a49f "CssValidation: "
; jstr jls_e4ea87f6f00b9858 "Css Font Family Property Validation Error"

