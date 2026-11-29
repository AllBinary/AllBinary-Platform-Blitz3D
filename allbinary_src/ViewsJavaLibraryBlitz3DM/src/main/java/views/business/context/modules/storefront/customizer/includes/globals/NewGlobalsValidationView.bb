; jpackage views.business.context.modules.storefront.customizer.includes.globals
; jclass NewGlobalsValidationView extends GlobalsView implements ValidationComponentInterface
; jfield NewGlobalsValidationView logUtil
Global NewGlobalsValidationView__sinit% = 0
Function NewGlobalsValidationView__clinit%()
    If (NewGlobalsValidationView__sinit <> 0) Then
        Return 0
    EndIf
    NewGlobalsValidationView__sinit = 1
    GlobalsView__clinit()
    Return 0
    Return 0
End Function
Function NewGlobalsValidationView__initFields%(this%)
    NewGlobalsValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewGlobalsValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    GlobalsView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewGlobalsValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function NewGlobalsValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    NewGlobalsValidationView__clinit()
    this = jnew(jcid_NewGlobalsValidationView, jsize_NewGlobalsValidationView)
    NewGlobalsValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NewGlobalsValidationView__m_toXmlDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NewGlobalsValidationView__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_insert_2(CustomizerUtil__s_getInstance_0(), jm_getTransformInfoInterface_0(this), jr_strOf(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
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
            jm_put_4__hSOSU(NewGlobalsValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(NewGlobalsValidationView__uget_commonStrings(this)), l_e)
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
Function NewGlobalsValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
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
            jm_put_4__hSOSU(NewGlobalsValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_159b8b9cf207cd12)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewGlobalsValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NewGlobalsValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function NewGlobalsValidationView__m_view_0%(this%)
    Return jm_view_1__hO(ValidationOnlyTempUtil__s_getInstance_0(), this)
    Return 0
    Return 0
End Function
Function NewGlobalsValidationView__m_getTransformInfoInterface_0%(this%)
    Return GlobalsView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

