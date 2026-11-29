; jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.title
; jclass TitleValidation extends TitleView implements ValidationInterface
; jfield TitleValidation logUtil
Global TitleValidation__sinit% = 0
Function TitleValidation__clinit%()
    If (TitleValidation__sinit <> 0) Then
        Return 0
    EndIf
    TitleValidation__sinit = 1
    TitleView__clinit()
    Return 0
    Return 0
End Function
Function TitleValidation__initFields%(this%)
    TitleValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleValidation__init_0%(this%)
    TitleView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleValidation__initFields(this)
    Return 0
    Return 0
End Function
Function TitleValidation__new_0%()
    Local this%
    TitleValidation__clinit()
    this = jnew(jcid_TitleValidation, jsize_TitleValidation)
    TitleValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleValidation__init_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    TitleView__init_1(this, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleValidation__initFields(this)
    Return 0
    Return 0
End Function
Function TitleValidation__new_1%(p_node%)
    Local this%
    TitleValidation__clinit()
    this = jnew(jcid_TitleValidation, jsize_TitleValidation)
    TitleValidation__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleValidation__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    TitleView__init_1(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleValidation__initFields(this)
    Return 0
    Return 0
End Function
Function TitleValidation__new_b_1%(p_hashMap%)
    Local this%
    TitleValidation__clinit()
    this = jnew(jcid_TitleValidation, jsize_TitleValidation)
    TitleValidation__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleValidation__m_isValid_0%(this%)
    Local l_valid%, jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TitleValidation__uget_logUtil(this), jr_str(jls_dad03f63972721c4), this, jgetf_IS_VALID(TitleValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_valid = 1
        If (jm_isValidRequired_3__hUII(StringValidationUtil__s_getInstance_0(), jm_getTitle_0(this), 1, jgetf_MAXLEN(TitleData__s_getInstance_0())) = 0) Then
            l_valid = 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TitleValidation__uget_logUtil(this), jr_concat(jr_str(jls_2c03793528f377b8), jr_strOf(l_valid)), this, jgetf_IS_VALID(TitleValidation__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(TitleValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(TitleValidation__uget_commonStrings(this)), l_e)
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
Function TitleValidation__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_c86a23fbafe8a8c6))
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
            jm_put_4__hSOSU(TitleValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_ecb5124b1671ae89)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TitleValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_2c03793528f377b8 "TitleValidation: "
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_c86a23fbafe8a8c6 "Title is not valid."
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_dad03f63972721c4 "TitleValidation"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

