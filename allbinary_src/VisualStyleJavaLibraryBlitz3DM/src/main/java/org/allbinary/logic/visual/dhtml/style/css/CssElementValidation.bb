; jpackage org.allbinary.logic.visual.dhtml.style.css
; jclass CssElementValidation extends CssElementView implements ValidationInterface
; jfield CssElementValidation logUtil
Global CssElementValidation__sinit% = 0
Function CssElementValidation__clinit%()
    If (CssElementValidation__sinit <> 0) Then
        Return 0
    EndIf
    CssElementValidation__sinit = 1
    CssElementView__clinit()
    Return 0
    Return 0
End Function
Function CssElementValidation__initFields%(this%)
    CssElementValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssElementValidation__init_0%(this%)
    CssElementView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementValidation__initFields(this)
    Return 0
    Return 0
End Function
Function CssElementValidation__new_0%()
    Local this%
    CssElementValidation__clinit()
    this = jnew(jcid_CssElementValidation, jsize_CssElementValidation)
    CssElementValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssElementValidation__init_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    CssElementView__init_1(this, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementValidation__initFields(this)
    Return 0
    Return 0
End Function
Function CssElementValidation__new_1%(p_node%)
    Local this%
    CssElementValidation__clinit()
    this = jnew(jcid_CssElementValidation, jsize_CssElementValidation)
    CssElementValidation__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssElementValidation__m_isValid_0%(this%)
    Local l_valid%, jt_0%, l_e%
    Repeat
        l_valid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CssElementValidation__uget_logUtil(this), jr_str(jls_76edace9b355c2f8), this, jgetf_IS_VALID(CssElementValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CssElementValidation__uget_logUtil(this), jr_concat(jr_str(jls_01edaf967aab7bdb), jr_strOf(l_valid)), this, jgetf_IS_VALID(CssElementValidation__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(CssElementValidation__uget_logUtil(this), jr_str(jls_5098e7fd8387788f), this, jgetf_IS_VALID(CssElementValidation__uget_commonStrings(this)), l_e)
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
Function CssElementValidation__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, jm_getValue_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_7127636b639d601d))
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
            jm_put_4__hSOSU(CssElementValidation__uget_logUtil(this), jr_str(jls_1b53119f0ad9ba5a), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function CssElementValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CssElementValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_01edaf967aab7bdb "CssElementValidation: "
; jstr jls_1b53119f0ad9ba5a "Failed to generate validation info error"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_5098e7fd8387788f "Failed to validate data"
; jstr jls_7127636b639d601d " Css Style is not valid."
; jstr jls_76edace9b355c2f8 "CssElementValidation"
; jstr jls_8717f89fed0c16f2 "Error Validating Data"

