; jpackage views.admin.user
; jclass UsersValidationView extends UsersView implements ValidationComponentInterface
; jfield UsersValidationView logUtil
Global UsersValidationView__sinit% = 0
Function UsersValidationView__clinit%()
    If (UsersValidationView__sinit <> 0) Then
        Return 0
    EndIf
    UsersValidationView__sinit = 1
    UsersView__clinit()
    Return 0
    Return 0
End Function
Function UsersValidationView__initFields%(this%)
    UsersValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UsersValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_httpTransformInfoInterface%, l_role%, l_userRole%
    l_transformInfoInterface = p_transformInfoInterface
    UsersView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UsersValidationView__initFields(this)
    l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_role = jm_get_1__hS(jm_getPropertiesHashMap_0(l_httpTransformInfoInterface), jm_toString_0(UserRoleData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userRole = UserRoleB__s_getRole_1__hS(l_role)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UsersValidationView__uset_userVector(this, jm_getUsersWithRole_1__hO(UserEntityFactory__s_getInstance_0(), l_userRole))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UsersValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    UsersValidationView__clinit()
    this = jnew(jcid_UsersValidationView, jsize_UsersValidationView)
    UsersValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UsersValidationView__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_size_0(UsersValidationView__uget_userVector(this)) > 0) Then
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
            jm_put_4__hSOSU(UsersValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(UsersValidationView__uget_commonStrings(this)), l_e)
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
Function UsersValidationView__m_validationInfo_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return jr_str(jls_6fe17b14a818a73e)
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
            jm_put_4__hSOSU(UsersValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function UsersValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function UsersValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function UsersValidationView__m_getTransformInfoInterface_0%(this%)
    Return UsersView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_6fe17b14a818a73e "No Users"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

