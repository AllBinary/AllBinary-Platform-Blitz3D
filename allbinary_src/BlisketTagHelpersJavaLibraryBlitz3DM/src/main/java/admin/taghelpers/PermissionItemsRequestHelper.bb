; jpackage admin.taghelpers
; jclass PermissionItemsRequestHelper extends ModifyTable
; jfield PermissionItemsRequestHelper logUtil basicItemData request id enabled number who what type remoteAddr startTime endTime price timeEntered lastModified
Global PermissionItemsRequestHelper__sinit% = 0
Function PermissionItemsRequestHelper__clinit%()
    If (PermissionItemsRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__sinit = 1
    ModifyTable__clinit()
    Return 0
    Return 0
End Function
Function PermissionItemsRequestHelper__initFields%(this%)
    PermissionItemsRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PermissionItemsRequestHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    ModifyTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__initFields(this)
    PermissionItemsRequestHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PermissionItemsRequestHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    PermissionItemsRequestHelper__clinit()
    this = jnew(jcid_PermissionItemsRequestHelper, jsize_PermissionItemsRequestHelper)
    PermissionItemsRequestHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PermissionItemsRequestHelper__m_getFormData_0%(this%)
    PermissionItemsRequestHelper__uset_id(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), jgetf_ID(PermissionItemsRequestHelper__uget_basicItemData(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_number(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), jgetf_NUMBER(PermissionItemsRequestHelper__uget_basicItemData(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_enabled(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), jgetf_ENABLE(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_who(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), PermissionItemData__sget_WHO()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_what(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), PermissionItemData__sget_WHAT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_type(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), PermissionItemData__sget_TYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_remoteAddr(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), PermissionItemData__sget_REMOTE_ADDR()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_startTime(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), PermissionItemData__sget_START_TIME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_endTime(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), PermissionItemData__sget_END_TIME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_price(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), jgetf_PRICE(PermissionItemsRequestHelper__uget_basicItemData(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_timeEntered(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), jgetf_TIMECREATED(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelper__uset_lastModified(this, jm_getParameter_1__hS(PermissionItemsRequestHelper__uget_request(this), jgetf_LASTMODIFIED(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PermissionItemsRequestHelper__m_getHashMap_0%(this%)
    Local l_values%, l_calendar%, l_time%
    l_values = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_ID(PermissionItemsRequestHelper__uget_basicItemData(this)), PermissionItemsRequestHelper__uget_id(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_NUMBER(PermissionItemsRequestHelper__uget_basicItemData(this)), PermissionItemsRequestHelper__uget_number(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_ENABLE(EntryData__s_getInstance_0()), PermissionItemsRequestHelper__uget_enabled(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, PermissionItemData__sget_WHO(), PermissionItemsRequestHelper__uget_who(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, PermissionItemData__sget_WHAT(), PermissionItemsRequestHelper__uget_what(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, PermissionItemData__sget_TYPE(), PermissionItemsRequestHelper__uget_type(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, PermissionItemData__sget_REMOTE_ADDR(), PermissionItemsRequestHelper__uget_remoteAddr(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, PermissionItemData__sget_START_TIME(), PermissionItemsRequestHelper__uget_startTime(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, PermissionItemData__sget_END_TIME(), PermissionItemsRequestHelper__uget_endTime(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_PRICE(PermissionItemsRequestHelper__uget_basicItemData(this)), PermissionItemsRequestHelper__uget_price(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()), l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_values
    Return 0
    Return 0
End Function
Function PermissionItemsRequestHelper__m_insert_0%(this%)
    Local l_calendar%, l_time%, l_values%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_values = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_id(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_number(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_enabled(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_who(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_what(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_type(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_remoteAddr(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_startTime(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_endTime(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, PermissionItemsRequestHelper__uget_price(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_1__hO(jm_getPermissionItemsEntityInstance_0(PermissionItemsEntityFactory__s_getInstance_0()), l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_concat(jr_concat(jr_str(jls_bbafe46c1f5001be), PermissionItemsRequestHelper__uget_id(this)), jr_str(jls_ac807fd4e8319287))
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PermissionItemsRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_ea737e664d79da12))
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
        l_error = jr_concat(jr_concat(jr_str(jls_744c8d664c0d657e), PermissionItemsRequestHelper__uget_id(this)), jr_str(jls_ac807fd4e8319287))
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PermissionItemsRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(PermissionItemsRequestHelper__uget_commonStrings(this)), this, jr_str(jls_3aef2c1dcfdf4615), l_e)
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
Function PermissionItemsRequestHelper__m_delete_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        jm_delete_1__hS(jm_getPermissionItemsEntityInstance_0(PermissionItemsEntityFactory__s_getInstance_0()), PermissionItemsRequestHelper__uget_id(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_str(jls_998ad6f12ce5285a)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PermissionItemsRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_8afcdafdfdcc2862))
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
        l_error = jr_str(jls_e274abcaad0a7fff)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PermissionItemsRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(PermissionItemsRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e)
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
Function PermissionItemsRequestHelper__m_update_0%(this%)
    Local l_success%, l_values%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_c1c96d834cf17f9b)
        l_values = jm_getHashMap_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_1__hO(jm_getPermissionItemsEntityInstance_0(PermissionItemsEntityFactory__s_getInstance_0()), l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PermissionItemsRequestHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), PermissionItemsRequestHelper__uget_id(this)), jgetf_SPACE(CommonSeps__s_getInstance_0())), l_success)), this, jr_str(jls_f469e410ff8a1f94))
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
        l_error = jr_concat(jr_str(jls_ed65fc4f58d31b58), PermissionItemsRequestHelper__uget_id(this))
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PermissionItemsRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(PermissionItemsRequestHelper__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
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
; jstr jls_3aef2c1dcfdf4615 "inserts()"
; jstr jls_744c8d664c0d657e "Failed to insert "
; jstr jls_8afcdafdfdcc2862 "delete()"
; jstr jls_998ad6f12ce5285a "Successfully deleted"
; jstr jls_ac807fd4e8319287 " into items table"
; jstr jls_bbafe46c1f5001be "Successfully inserted "
; jstr jls_c1c96d834cf17f9b "Update Pricing Successful"
; jstr jls_e274abcaad0a7fff "Failed to delete"
; jstr jls_ea737e664d79da12 "insert()"
; jstr jls_ed65fc4f58d31b58 "Failed to update: "
; jstr jls_f469e410ff8a1f94 "update()"

