; jpackage org.allbinary.business.category.properties
; jclass CategoryPropertiesValidationView extends CategoryPropertiesView implements ValidationInterface
; jfield CategoryPropertiesValidationView logUtil
Global CategoryPropertiesValidationView__sinit% = 0
Function CategoryPropertiesValidationView__clinit%()
    If (CategoryPropertiesValidationView__sinit <> 0) Then
        Return 0
    EndIf
    CategoryPropertiesValidationView__sinit = 1
    CategoryPropertiesView__clinit()
    Return 0
    Return 0
End Function
Function CategoryPropertiesValidationView__initFields%(this%)
    CategoryPropertiesValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryPropertiesValidationView__init_1%(this%, p_categoryPropertiesInterface%)
    Local l_categoryPropertiesInterface%
    l_categoryPropertiesInterface = p_categoryPropertiesInterface
    CategoryPropertiesView__init_1(this, l_categoryPropertiesInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryPropertiesValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function CategoryPropertiesValidationView__new_1%(p_categoryPropertiesInterface%)
    Local this%
    CategoryPropertiesValidationView__clinit()
    this = jnew(jcid_CategoryPropertiesValidationView, jsize_CategoryPropertiesValidationView)
    CategoryPropertiesValidationView__init_1(this, p_categoryPropertiesInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryPropertiesValidationView__m_isValid_0%(this%)
    Return jm_isValid_0(CategoryPropertiesValidationView__uget_categoryPropertiesInterface(this))
    Return 0
    Return 0
End Function
Function CategoryPropertiesValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, jm_validationInfo_0(CategoryPropertiesValidationView__uget_categoryPropertiesInterface(this)))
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
            jm_put_4__hSOSU(CategoryPropertiesValidationView__uget_logUtil(this), jr_str(jls_1b53119f0ad9ba5a), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function CategoryPropertiesValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CategoryPropertiesValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_1b53119f0ad9ba5a "Failed to generate validation info error"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_8717f89fed0c16f2 "Error Validating Data"

