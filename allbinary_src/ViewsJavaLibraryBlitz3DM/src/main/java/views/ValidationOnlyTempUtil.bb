; jpackage views
; jclass ValidationOnlyTempUtil extends Object
; jfield ValidationOnlyTempUtil logUtil
Global ValidationOnlyTempUtil__sinit% = 0
Global ValidationOnlyTempUtil__sv_instance% = 0
Function ValidationOnlyTempUtil__sget_instance%()
    ValidationOnlyTempUtil__clinit()
    Return ValidationOnlyTempUtil__sv_instance
    Return 0
End Function
Function ValidationOnlyTempUtil__sset_instance%(v%)
    ValidationOnlyTempUtil__clinit()
    ValidationOnlyTempUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ValidationOnlyTempUtil__clinit%()
    If (ValidationOnlyTempUtil__sinit <> 0) Then
        Return 0
    EndIf
    ValidationOnlyTempUtil__sinit = 1
    Object__clinit()
    ValidationOnlyTempUtil__sv_instance = ValidationOnlyTempUtil__new_0()
    Return 0
    Return 0
End Function
Function ValidationOnlyTempUtil__initFields%(this%)
    ValidationOnlyTempUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ValidationOnlyTempUtil__s_getInstance_0%()
    ValidationOnlyTempUtil__clinit()
    Return ValidationOnlyTempUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ValidationOnlyTempUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidationOnlyTempUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ValidationOnlyTempUtil__new_0%()
    Local this%
    ValidationOnlyTempUtil__clinit()
    this = jnew(jcid_ValidationOnlyTempUtil, jsize_ValidationOnlyTempUtil)
    ValidationOnlyTempUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ValidationOnlyTempUtil__m_view_1__pO%(this%, p_validationComponentInterface%)
    Local l_validationComponentInterface%, l_commonStrings%, jt_0%, l_e%
    l_validationComponentInterface = p_validationComponentInterface
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ValidationOnlyTempUtil__uget_logUtil(this), jr_concat(jr_str(jls_a3719120b49eb653), jm_getName_0(jm_getTransformInfoInterface_0(l_validationComponentInterface))), this, jr_str(jls_e7d89f033c027be4))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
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
            jm_put_4__hSOSU(ValidationOnlyTempUtil__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_a3719120b49eb653 "View Name: "
; jstr jls_e7d89f033c027be4 "view()"

