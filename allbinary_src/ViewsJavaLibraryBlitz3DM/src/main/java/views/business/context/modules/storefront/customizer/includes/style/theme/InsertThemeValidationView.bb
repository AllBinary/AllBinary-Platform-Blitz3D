; jpackage views.business.context.modules.storefront.customizer.includes.style.theme
; jclass InsertThemeValidationView extends ThemeCustomizerView implements ValidationComponentInterface
; jfield InsertThemeValidationView logUtil requestHashMap
Global InsertThemeValidationView__sinit% = 0
Function InsertThemeValidationView__clinit%()
    If (InsertThemeValidationView__sinit <> 0) Then
        Return 0
    EndIf
    InsertThemeValidationView__sinit = 1
    ThemeCustomizerView__clinit()
    Return 0
    Return 0
End Function
Function InsertThemeValidationView__initFields%(this%)
    InsertThemeValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InsertThemeValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ThemeCustomizerView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InsertThemeValidationView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InsertThemeValidationView__uget_logUtil(this), jgetf_CONSTRUCTOR(InsertThemeValidationView__uget_commonStrings(this)), this, jr_str(jls_3bebb2f89180b03f))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    InsertThemeValidationView__uset_requestHashMap(this, jm_toHashMap_0(NameSpaceRequestParams__new_1(jm_getPageContext_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InsertThemeValidationView__uget_logUtil(this), jgetf_CONSTRUCTOR(InsertThemeValidationView__uget_commonStrings(this)), this, jr_str(jls_08a4f2c45151d220))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InsertThemeValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    InsertThemeValidationView__clinit()
    this = jnew(jcid_InsertThemeValidationView, jsize_InsertThemeValidationView)
    InsertThemeValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InsertThemeValidationView__m_toXmlDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function InsertThemeValidationView__m_isValid_0%(this%)
    Local l_isValid%, l_themeValidation%, jt_0%, l_e%
    Repeat
        l_isValid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InsertThemeValidationView__uget_logUtil(this), jr_str(jls_dd9b41de3aab247d), this, jgetf_IS_VALID(InsertThemeValidationView__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_themeValidation = ThemeValidation__new_2(jm_getTransformInfoInterface_0(this), InsertThemeValidationView__uget_requestHashMap(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_0(l_themeValidation) = 0) Then
            l_isValid = 0
        EndIf
        InsertThemeValidationView__uset_validationInterface(this, jm_getCssStyleValidation_0(l_themeValidation))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_isValid = jm_isValid_0(InsertThemeValidationView__uget_validationInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_isValid = 1) Then
            jm_insert_2(CustomizerUtil__s_getInstance_0(), jm_getTransformInfoInterface_0(this), jr_strOf(InsertThemeValidationView__uget_validationInterface(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_isValid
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
            jm_put_4__hSOSU(InsertThemeValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(InsertThemeValidationView__uget_commonStrings(this)), l_e)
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
Function InsertThemeValidationView__m_validationInfo_0%(this%)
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
            jm_put_4__hSOSU(InsertThemeValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function InsertThemeValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function InsertThemeValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function InsertThemeValidationView__m_view_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return jm_generate_2__hUO(StoreCustomizerComponentUtil__s_getInstance_0(), InsertThemeValidationView__uget_abeClientInformation(this), jm_getTransformInfoInterface_0(this))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InsertThemeValidationView__uget_logUtil(this), jgetf_EXCEPTION(InsertThemeValidationView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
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
Function InsertThemeValidationView__m_getTransformInfoInterface_0%(this%)
    Return ThemeCustomizerView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_08a4f2c45151d220 "begin loading theme"
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_3bebb2f89180b03f "started"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_dd9b41de3aab247d "Started Validation"
; jstr jls_e7d89f033c027be4 "view()"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

