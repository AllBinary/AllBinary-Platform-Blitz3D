; jpackage admin.taghelpers
; jclass BasicOptionItemsHelper extends BasicTable
; jfield BasicOptionItemsHelper logUtil portion
Global BasicOptionItemsHelper__sinit% = 0
Function BasicOptionItemsHelper__clinit%()
    If (BasicOptionItemsHelper__sinit <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsHelper__sinit = 1
    BasicTable__clinit()
    Return 0
    Return 0
End Function
Function BasicOptionItemsHelper__initFields%(this%)
    BasicOptionItemsHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicOptionItemsHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    BasicTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsHelper__initFields(this)
    BasicOptionItemsHelper__uset_portion(this, Portion__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicOptionItemsHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    BasicOptionItemsHelper__clinit()
    this = jnew(jcid_BasicOptionItemsHelper, jsize_BasicOptionItemsHelper)
    BasicOptionItemsHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicOptionItemsHelper__m_create_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jm_createTable_0(jm_getBasicOptionItemsEntityInstance_0(BasicOptionItemsEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicOptionItemsHelper__uget_logUtil(this), l_success, this, jr_str(jls_21140cdbfc5adac0))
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
            jm_put_4__hSOSU(BasicOptionItemsHelper__uget_logUtil(this), jgetf_EXCEPTION(BasicOptionItemsHelper__uget_commonStrings(this)), this, jr_str(jls_21140cdbfc5adac0), l_e)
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
Function BasicOptionItemsHelper__m_drop_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jm_dropTable_0(jm_getBasicOptionItemsEntityInstance_0(BasicOptionItemsEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicOptionItemsHelper__uget_logUtil(this), l_success, this, jgetf_DROP(BasicOptionItemsHelper__uget_commonStrings(this)))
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
        l_error = jr_str(jls_e0e84563c333a318)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicOptionItemsHelper__uget_logUtil(this), jgetf_EXCEPTION(BasicOptionItemsHelper__uget_commonStrings(this)), this, jgetf_DROP(BasicOptionItemsHelper__uget_commonStrings(this)), l_e)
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
Function BasicOptionItemsHelper__m_restore_0%(this%)
    Local l_success%, l_basicOptionItemsEntity%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_6f3446d8579a0665)
        l_basicOptionItemsEntity = jm_getBasicOptionItemsEntityInstance_0(BasicOptionItemsEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_restoreTable_2__hOO(AbSqlTableUtil__s_getInstance_0(), l_basicOptionItemsEntity, BasicOptionItemsHelper__uget_portion(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicOptionItemsHelper__uget_logUtil(this), l_success, this, jr_str(jls_e5c460137a981b96))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicOptionItemsHelper__uget_logUtil(this), jgetf_EXCEPTION(BasicOptionItemsHelper__uget_commonStrings(this)), this, jr_str(jls_e5c460137a981b96), l_e)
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
Function BasicOptionItemsHelper__m_backup_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_6f3446d8579a0665)
        l_result = jm_backupTable_1__hU(AbSqlTableUtil__s_getInstance_0(), jm_getBasicOptionItemsEntityInstance_0(BasicOptionItemsEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(BasicOptionItemsHelper__uget_logUtil(this), l_success, this, jr_str(jls_a1996b8bdb39c650))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicOptionItemsHelper__uget_logUtil(this), jgetf_EXCEPTION(BasicOptionItemsHelper__uget_commonStrings(this)), this, jr_str(jls_a1996b8bdb39c650), l_e)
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
; jstr jls_6f3446d8579a0665 "Restore Successful"
; jstr jls_a1996b8bdb39c650 "backup()"
; jstr jls_ab33fe29ae5af91d "Failed to make backup"
; jstr jls_cebbb7bd2c2a91d0 "Failed to restore backup"
; jstr jls_e0e84563c333a318 "Failed to drop pricing tables"
; jstr jls_e5c460137a981b96 "restore()"

