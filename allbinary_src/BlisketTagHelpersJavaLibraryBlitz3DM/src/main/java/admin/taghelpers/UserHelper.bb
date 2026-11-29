; jpackage admin.taghelpers
; jclass UserHelper extends Table
; jfield UserHelper logUtil hashMap pageContext request path portion
Global UserHelper__sinit% = 0
Function UserHelper__clinit%()
    If (UserHelper__sinit <> 0) Then
        Return 0
    EndIf
    UserHelper__sinit = 1
    Table__clinit()
    Return 0
    Return 0
End Function
Function UserHelper__initFields%(this%)
    UserHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Table__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserHelper__initFields(this)
    UserHelper__uset_hashMap(this, l_hashMap)
    UserHelper__uset_pageContext(this, l_pageContext)
    UserHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserHelper__uset_path(this, jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserHelper__uset_portion(this, Portion__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    UserHelper__clinit()
    this = jnew(jcid_UserHelper, jsize_UserHelper)
    UserHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserHelper__m_delete_0%(this%)
    Local l_requestHashMap%, l_userName%, l_stringBuffer%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_requestHashMap = jm_toHashMap_0(RequestParams__new_1(UserHelper__uget_request(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userName = UserName__new_1(l_requestHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_deleteWhere_2__hSS(UserEntityFactory__s_getInstance_0(), UserData__sget_USERNAME(), jm_get_0(l_userName))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_0dea942b7be34c16))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, UserData__sget_USERNAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_43ec3e5dee6e706a))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_get_0(l_userName))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_8467c21ef2e30b9e))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserHelper__uget_logUtil(this), l_success, this, jr_str(jls_8afcdafdfdcc2862))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_concat(jr_concat(jr_str(jls_4fe8805389294105), UserData__sget_USERNAME()), jr_str(jls_f840f551280a313f))
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserHelper__uget_logUtil(this), jgetf_EXCEPTION(UserHelper__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserHelper__m_insert_0%(this%)
    Local l_userInterface%, l_enable%, l_values%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_userInterface = NewUserFactory__s_getInstance_2__hOO(UserHelper__uget_request(this), UserHelper__uget_hashMap(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_enable = jm_get_1__hS(UserHelper__uget_hashMap(this), jgetf_ENABLE(EntryData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_enable) = 0) Then
            jm_setEnable_1__hS(l_userInterface, l_enable)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_values = jm_toVector_0(l_userInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_1__hO(UserEntityFactory__s_getInstance_0(), l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_str(jls_4be441cccad791f6)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserHelper__uget_logUtil(this), l_success, this, jr_str(jls_8e5a2257d61db965))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_be79f0ae2358e83d)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserHelper__uget_logUtil(this), jgetf_EXCEPTION(UserHelper__uget_commonStrings(this)), this, jr_str(jls_8e5a2257d61db965), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserHelper__m_update_0%(this%)
    Local l_user%, l_values%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_user = NewUserFactory__s_getInstance_2__hOO(UserHelper__uget_request(this), UserHelper__uget_hashMap(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_values = jm_toHashMap_0(l_user)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_2__hSO(UserEntityFactory__s_getInstance_0(), jm_getUserName_0(l_user), l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_str(jls_4be441cccad791f6)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserHelper__uget_logUtil(this), l_success, this, jr_str(jls_f469e410ff8a1f94))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_be79f0ae2358e83d)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserHelper__uget_logUtil(this), jgetf_EXCEPTION(UserHelper__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserHelper__m_drop_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jm_dropTable_0(UserEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserHelper__uget_logUtil(this), l_success, this, jgetf_DROP(UserHelper__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_ff074f401b257b82)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserHelper__uget_logUtil(this), jgetf_EXCEPTION(UserHelper__uget_commonStrings(this)), this, jgetf_DROP(UserHelper__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserHelper__m_create_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jm_createTable_0(UserEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserHelper__uget_logUtil(this), l_success, this, jr_str(jls_21140cdbfc5adac0))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_553da110e203e4c5)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserHelper__uget_logUtil(this), jgetf_EXCEPTION(UserHelper__uget_commonStrings(this)), this, jr_str(jls_21140cdbfc5adac0), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserHelper__m_restore_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_6f3446d8579a0665)
        l_result = jm_restoreTable_2__hUO(AbSqlTableUtil__s_getInstance_0(), UserEntityFactory__s_getInstance_0(), UserHelper__uget_portion(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserHelper__uget_logUtil(this), l_success, this, jr_str(jls_e5c460137a981b96))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_cebbb7bd2c2a91d0)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserHelper__uget_logUtil(this), jgetf_EXCEPTION(UserHelper__uget_commonStrings(this)), this, jr_str(jls_e5c460137a981b96), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserHelper__m_backup_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_6f3446d8579a0665)
        l_result = jm_backupTable_1__hU(AbSqlTableUtil__s_getInstance_0(), UserEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserHelper__uget_logUtil(this), l_success, this, jr_str(jls_a1996b8bdb39c650))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_ab33fe29ae5af91d)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserHelper__uget_logUtil(this), jgetf_EXCEPTION(UserHelper__uget_commonStrings(this)), this, jr_str(jls_a1996b8bdb39c650), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0dea942b7be34c16 "Successfully Removed the user with "
; jstr jls_21140cdbfc5adac0 "create()"
; jstr jls_43ec3e5dee6e706a "="
; jstr jls_4be441cccad791f6 "New User Successfully added to the Users Table"
; jstr jls_4fe8805389294105 "Failed to remove user with "
; jstr jls_553da110e203e4c5 "Failed to create user table"
; jstr jls_6f3446d8579a0665 "Restore Successful"
; jstr jls_8467c21ef2e30b9e " from to the user table"
; jstr jls_8afcdafdfdcc2862 "delete()"
; jstr jls_8e5a2257d61db965 "add()"
; jstr jls_a1996b8bdb39c650 "backup()"
; jstr jls_ab33fe29ae5af91d "Failed to make backup"
; jstr jls_be79f0ae2358e83d "Failed to add User"
; jstr jls_cebbb7bd2c2a91d0 "Failed to restore backup"
; jstr jls_e5c460137a981b96 "restore()"
; jstr jls_f469e410ff8a1f94 "update()"
; jstr jls_f840f551280a313f " from User table"
; jstr jls_ff074f401b257b82 "Failed to drop user table"

