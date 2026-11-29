; jpackage views.admin.user
; jclass EditValidationUserView extends UserView implements ValidationComponentInterface
; jfield EditValidationUserView logUtil userName
Global EditValidationUserView__sinit% = 0
Function EditValidationUserView__clinit%()
    If (EditValidationUserView__sinit <> 0) Then
        Return 0
    EndIf
    EditValidationUserView__sinit = 1
    UserView__clinit()
    Return 0
    Return 0
End Function
Function EditValidationUserView__initFields%(this%)
    EditValidationUserView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EditValidationUserView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_httpServletRequest%, l_hashMap%
    l_transformInfoInterface = p_transformInfoInterface
    UserView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditValidationUserView__initFields(this)
    l_httpServletRequest = jm_getRequest_0(jm_getPageContext_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_toHashMap_0(RequestParams__new_1(l_httpServletRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditValidationUserView__uset_userName(this, jm_get_0(UserName__new_1(l_hashMap)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EditValidationUserView__new_1%(p_transformInfoInterface%)
    Local this%
    EditValidationUserView__clinit()
    this = jnew(jcid_EditValidationUserView, jsize_EditValidationUserView)
    EditValidationUserView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EditValidationUserView__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_isValid_1__hS(UserName__s_getInstance_0(), EditValidationUserView__uget_userName(this)) = 1) Then
            EditValidationUserView__uset_user(this, jm_getUser_1__hS(UserEntityFactory__s_getInstance_0(), EditValidationUserView__uget_userName(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (EditValidationUserView__uget_user(this) = 0) Then
                Return 0
            EndIf
        Else
            Return 0
        EndIf
        Return jm_isValid_0(EditValidationUserView__uget_user(this))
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
            jm_put_4__hSOSU(EditValidationUserView__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(EditValidationUserView__uget_commonStrings(this)), l_e)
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
Function EditValidationUserView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hS(UserName__s_getInstance_0(), EditValidationUserView__uget_userName(this)) = 1) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(EditValidationUserView__uget_logUtil(this), jr_str(jls_daac08c821a69970), this, jr_str(jls_214e90bdefb51a26))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            EditValidationUserView__uset_user(this, jm_getUser_1__hS(UserEntityFactory__s_getInstance_0(), EditValidationUserView__uget_userName(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (EditValidationUserView__uget_user(this) = 0) Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_e29c639fa13c982d))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return jm_toString_0(l_stringBuffer)
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jr_str(jls_94d23273ef773295))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_toString_0(l_stringBuffer)
        EndIf
        If (jm_isValid_0(EditValidationUserView__uget_user(this)) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(EditValidationUserView__uget_logUtil(this), jr_str(jls_12a318c29b760c74), this, jr_str(jls_214e90bdefb51a26))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_6be94d3c73e9c02e))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_validationInfo_0(EditValidationUserView__uget_user(this)))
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
            jm_put_4__hSOSU(EditValidationUserView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function EditValidationUserView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function EditValidationUserView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function EditValidationUserView__m_getTransformInfoInterface_0%(this%)
    Return UserView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_12a318c29b760c74 "User exists but is invalid - Probably manually modified"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_6be94d3c73e9c02e "User data is not valid - Please call administrator.<br />"
; jstr jls_94d23273ef773295 "User Name is not valid.<br />"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_daac08c821a69970 "User Name is valid"
; jstr jls_e29c639fa13c982d "User does not exist.<br />"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

