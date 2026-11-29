; jpackage admin.taghelpers
; jclass AdminConfigurationHelper extends BasicTable
; jfield AdminConfigurationHelper logUtil
Global AdminConfigurationHelper__sinit% = 0
Function AdminConfigurationHelper__clinit%()
    If (AdminConfigurationHelper__sinit <> 0) Then
        Return 0
    EndIf
    AdminConfigurationHelper__sinit = 1
    BasicTable__clinit()
    Return 0
    Return 0
End Function
Function AdminConfigurationHelper__initFields%(this%)
    AdminConfigurationHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminConfigurationHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    BasicTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminConfigurationHelper__initFields(this)
    Return 0
    Return 0
End Function
Function AdminConfigurationHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    AdminConfigurationHelper__clinit()
    this = jnew(jcid_AdminConfigurationHelper, jsize_AdminConfigurationHelper)
    AdminConfigurationHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminConfigurationHelper__m_create_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_f58750818f145587)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AdminConfigurationHelper__uget_logUtil(this), l_success, this, jr_str(jls_21140cdbfc5adac0))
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
        l_error = jr_str(jls_67179e34e360dd53)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AdminConfigurationHelper__uget_logUtil(this), jgetf_EXCEPTION(AdminConfigurationHelper__uget_commonStrings(this)), this, jr_str(jls_21140cdbfc5adac0), l_e)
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
Function AdminConfigurationHelper__m_drop_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_f58750818f145587)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AdminConfigurationHelper__uget_logUtil(this), l_success, this, jgetf_DROP(AdminConfigurationHelper__uget_commonStrings(this)))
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
        l_error = jr_str(jls_7eff91071ae89270)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AdminConfigurationHelper__uget_logUtil(this), jgetf_EXCEPTION(AdminConfigurationHelper__uget_commonStrings(this)), this, jgetf_DROP(AdminConfigurationHelper__uget_commonStrings(this)), l_e)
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
Function AdminConfigurationHelper__m_restore_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_f58750818f145587)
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
        l_error = jr_str(jls_cebbb7bd2c2a91d0)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AdminConfigurationHelper__uget_logUtil(this), jgetf_EXCEPTION(AdminConfigurationHelper__uget_commonStrings(this)), this, jr_str(jls_e5c460137a981b96), l_e)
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
Function AdminConfigurationHelper__m_backup_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_af662664efcc2c53)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AdminConfigurationHelper__uget_logUtil(this), l_success, this, jr_str(jls_a1996b8bdb39c650))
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
        l_error = jr_str(jls_ab33fe29ae5af91d)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AdminConfigurationHelper__uget_logUtil(this), jgetf_EXCEPTION(AdminConfigurationHelper__uget_commonStrings(this)), this, jr_str(jls_a1996b8bdb39c650), l_e)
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
; jstr jls_21140cdbfc5adac0 "create()"
; jstr jls_67179e34e360dd53 "Failed to create table"
; jstr jls_7eff91071ae89270 "Failed to drop table"
; jstr jls_a1996b8bdb39c650 "backup()"
; jstr jls_ab33fe29ae5af91d "Failed to make backup"
; jstr jls_af662664efcc2c53 "Backup Successful"
; jstr jls_cebbb7bd2c2a91d0 "Failed to restore backup"
; jstr jls_e5c460137a981b96 "restore()"
; jstr jls_f58750818f145587 "No Imp"

