; jpackage views.generic.user
; jclass AddValidationUserView extends HttpStoreComponentView implements ValidationComponentInterface
; jfield AddValidationUserView logUtil user
Global AddValidationUserView__sinit% = 0
Function AddValidationUserView__clinit%()
    If (AddValidationUserView__sinit <> 0) Then
        Return 0
    EndIf
    AddValidationUserView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function AddValidationUserView__initFields%(this%)
    AddValidationUserView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AddValidationUserView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AddValidationUserView__initFields(this)
    AddValidationUserView__uset_user(this, NewUserFactory__s_getInstance_1__hO(l_transformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AddValidationUserView__new_1%(p_transformInfoInterface%)
    Local this%
    AddValidationUserView__clinit()
    this = jnew(jcid_AddValidationUserView, jsize_AddValidationUserView)
    AddValidationUserView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AddValidationUserView__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_getUser_1__hS(UserEntityFactory__s_getInstance_0(), jm_getUserName_0(AddValidationUserView__uget_user(this))) <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AddValidationUserView__uget_logUtil(this), jr_str(jls_40bb76157d538f37), this, jgetf_IS_VALID(AddValidationUserView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        If (jm_isValid_0(AddValidationUserView__uget_user(this)) = 0) Then
            Return 0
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
            jm_put_4__hSOSU(AddValidationUserView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(AddValidationUserView__uget_commonStrings(this)), l_e)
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
Function AddValidationUserView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getUser_1__hS(UserEntityFactory__s_getInstance_0(), jm_getUserName_0(AddValidationUserView__uget_user(this))) <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AddValidationUserView__uget_logUtil(this), jr_str(jls_bd454fc3d32f4425), this, jr_str(jls_214e90bdefb51a26))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_8b65c398fa7aca85))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isValid_0(AddValidationUserView__uget_user(this)) = 0) Then
            jm_append_1__hU(l_stringBuffer, jm_validationInfo_0(AddValidationUserView__uget_user(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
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
            jm_put_4__hSOSU(AddValidationUserView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function AddValidationUserView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AddValidationUserView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function AddValidationUserView__m_view_0%(this%)
    Return jm_view_1__hO(ValidationOnlyTempUtil__s_getInstance_0(), this)
    Return 0
    Return 0
End Function
Function AddValidationUserView__m_getTransformInfoInterface_0%(this%)
    Return HttpStoreComponentView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_40bb76157d538f37 "User already in existance."
; jstr jls_8b65c398fa7aca85 "The User Name you selected is already in use.<br/>  Please select another User Name.<br />"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_bd454fc3d32f4425 "User already exists"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

