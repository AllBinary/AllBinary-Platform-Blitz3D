; jpackage views.admin.customizers
; jclass CustomizersValidationView extends CustomizersView implements ValidationComponentInterface
; jfield CustomizersValidationView logUtil
Global CustomizersValidationView__sinit% = 0
Function CustomizersValidationView__clinit%()
    If (CustomizersValidationView__sinit <> 0) Then
        Return 0
    EndIf
    CustomizersValidationView__sinit = 1
    CustomizersView__clinit()
    Return 0
    Return 0
End Function
Function CustomizersValidationView__initFields%(this%)
    CustomizersValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomizersValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    CustomizersView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomizersValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function CustomizersValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    CustomizersValidationView__clinit()
    this = jnew(jcid_CustomizersValidationView, jsize_CustomizersValidationView)
    CustomizersValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomizersValidationView__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_size_0(CustomizersValidationView__uget_customizersVector(this)) > 0) Then
            Return 1
        Else
            Return 0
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CustomizersValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(CustomizersValidationView__uget_commonStrings(this)), l_e)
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
Function CustomizersValidationView__m_validationInfo_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return jr_str(jls_eeb5bb8d3210e05b)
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
            jm_put_4__hSOSU(CustomizersValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function CustomizersValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CustomizersValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function CustomizersValidationView__m_getTransformInfoInterface_0%(this%)
    Return CustomizersView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_eeb5bb8d3210e05b "No Customizers"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

