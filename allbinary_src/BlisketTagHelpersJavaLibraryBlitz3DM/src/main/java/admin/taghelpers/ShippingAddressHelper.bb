; jpackage admin.taghelpers
; jclass ShippingAddressHelper extends BasicTable
; jfield ShippingAddressHelper logUtil stringUtil weblisketSession request userName streetAddress portion
Global ShippingAddressHelper__sinit% = 0
Function ShippingAddressHelper__clinit%()
    If (ShippingAddressHelper__sinit <> 0) Then
        Return 0
    EndIf
    ShippingAddressHelper__sinit = 1
    BasicTable__clinit()
    Return 0
    Return 0
End Function
Function ShippingAddressHelper__initFields%(this%)
    ShippingAddressHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressHelper__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    BasicTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressHelper__initFields(this)
    ShippingAddressHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressHelper__uset_weblisketSession(this, WeblisketSession__new_2(l_hashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressHelper__uset_portion(this, Portion__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getAddressForm_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    ShippingAddressHelper__clinit()
    this = jnew(jcid_ShippingAddressHelper, jsize_ShippingAddressHelper)
    ShippingAddressHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingAddressHelper__m_getAddressForm_0%(this%)
    ShippingAddressHelper__uset_userName(this, jm_getParameter_1__hS(ShippingAddressHelper__uget_request(this), UserData__sget_USERNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (ShippingAddressHelper__uget_userName(this) = 0) Then
        ShippingAddressHelper__uset_userName(this, jm_getParameter_1__hS(ShippingAddressHelper__uget_request(this), WeblisketSessionData__sget_REMOVABLEUSERNAME()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    ShippingAddressHelper__uset_streetAddress(this, StreetAddress__new_1(ShippingAddressHelper__uget_request(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressHelper__m_drop_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jm_drop_0(ShippingAddressesEntity__new_1(jgetf_EMPTY_STRING(ShippingAddressHelper__uget_stringUtil(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ShippingAddressHelper__uget_logUtil(this), l_success, this, jgetf_DROP(ShippingAddressHelper__uget_commonStrings(this)))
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
        l_error = jr_str(jls_815f64cea45bf104)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingAddressHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressHelper__uget_commonStrings(this)), this, jgetf_DROP(ShippingAddressHelper__uget_commonStrings(this)), l_e)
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
Function ShippingAddressHelper__m_create_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jm_createTable_0(ShippingAddressesEntity__new_1(jgetf_EMPTY_STRING(ShippingAddressHelper__uget_stringUtil(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ShippingAddressHelper__uget_logUtil(this), l_success, this, jr_str(jls_21140cdbfc5adac0))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingAddressHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressHelper__uget_commonStrings(this)), this, jr_str(jls_21140cdbfc5adac0), l_e)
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
Function ShippingAddressHelper__m_restore_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_6f3446d8579a0665)
        l_result = jm_restoreTable_2__hOO(AbSqlTableUtil__s_getInstance_0(), ShippingAddressesEntity__new_1(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())), ShippingAddressHelper__uget_portion(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ShippingAddressHelper__uget_logUtil(this), l_success, this, jr_str(jls_e5c460137a981b96))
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
            jm_put_4__hSOSU(ShippingAddressHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressHelper__uget_commonStrings(this)), this, jr_str(jls_e5c460137a981b96), l_e)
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
Function ShippingAddressHelper__m_backup_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_af662664efcc2c53)
        l_result = jm_backupTable_1__hO(AbSqlTableUtil__s_getInstance_0(), ShippingAddressesEntity__new_1(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ShippingAddressHelper__uget_logUtil(this), l_success, this, jr_str(jls_a1996b8bdb39c650))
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
            jm_put_4__hSOSU(ShippingAddressHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressHelper__uget_commonStrings(this)), this, jr_str(jls_a1996b8bdb39c650), l_e)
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
Function ShippingAddressHelper__m_insert_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_76de22adf1355a4a)
        jm_add_1__hO(jm_getInstance_1__hS(ShippingAddressesEntityFactory__s_getInstance_0(), jm_getUserName_0(ShippingAddressHelper__uget_weblisketSession(this))), ShippingAddressHelper__uget_streetAddress(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ShippingAddressHelper__uget_logUtil(this), l_success, this, jr_str(jls_e0df5f3dfd2650ae))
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
        l_error = jr_str(jls_0c728e8e48edd0fb)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingAddressHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressHelper__uget_commonStrings(this)), this, jr_str(jls_e0df5f3dfd2650ae), l_e)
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
Function ShippingAddressHelper__m_update_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_f4e135de3e3d3dcf)
        jm_update_1__hO(jm_getInstance_1__hS(ShippingAddressesEntityFactory__s_getInstance_0(), jm_getUserName_0(ShippingAddressHelper__uget_weblisketSession(this))), ShippingAddressHelper__uget_streetAddress(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ShippingAddressHelper__uget_logUtil(this), jr_str(jls_76cdb31706ddb41f), this, jr_str(jls_f469e410ff8a1f94))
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
        l_error = jr_str(jls_67d9f20d86d77a46)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingAddressHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressHelper__uget_commonStrings(this)), this, jr_str(jls_3ac340832f29c115), l_e)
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
Function ShippingAddressHelper__m_setToBillingAddress_0%(this%)
    Local l_streetAddress%, jt_0%, l_e%, l_error%
    Repeat
        l_streetAddress = jm_getDefault_0(jm_getInstance_1__hS(BillingAddressesEntityFactory__s_getInstance_0(), jm_getUserName_0(ShippingAddressHelper__uget_weblisketSession(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_streetAddress <> 0) Then
            jm_add_1__hO(jm_getInstance_1__hS(ShippingAddressesEntityFactory__s_getInstance_0(), jm_getUserName_0(ShippingAddressHelper__uget_weblisketSession(this))), l_streetAddress)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            Return jr_str(jls_8418bed2079a78bd)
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
        l_error = jr_str(jls_0fdb616d95aef7dc)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingAddressHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressHelper__uget_commonStrings(this)), this, jr_str(jls_b8f816ea78e4e8e7), l_e)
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
Function ShippingAddressHelper__m_delete_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_d171803a6d9088ff)
        jm_remove_1__hO(jm_getInstance_1__hS(ShippingAddressesEntityFactory__s_getInstance_0(), jm_getUserName_0(ShippingAddressHelper__uget_weblisketSession(this))), Integer__new_1(jm_getId_0(ShippingAddressHelper__uget_streetAddress(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ShippingAddressHelper__uget_logUtil(this), l_success, this, jr_str(jls_0bf7321a236b83d3))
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
        l_error = jr_str(jls_b4753a3f010d13e8)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingAddressHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressHelper__uget_commonStrings(this)), this, jr_str(jls_0bf7321a236b83d3), l_e)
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
Function ShippingAddressHelper__m_set_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_5bb7bf134ee6872f)
        jm_setDefault_1__hS(jm_getInstance_1__hS(ShippingAddressesEntityFactory__s_getInstance_0(), jm_getUserName_0(ShippingAddressHelper__uget_weblisketSession(this))), jm_getId_0(ShippingAddressHelper__uget_streetAddress(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ShippingAddressHelper__uget_logUtil(this), l_success, this, jr_str(jls_4d3be1c35a72b936))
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
        l_error = jr_str(jls_6e17d5869f3b9a33)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingAddressHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressHelper__uget_commonStrings(this)), this, jr_str(jls_4d3be1c35a72b936), l_e)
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
; jstr jls_0bf7321a236b83d3 "remove()"
; jstr jls_0c728e8e48edd0fb "Failed to add Shipping streetAddress"
; jstr jls_0fdb616d95aef7dc "Failed Setting Shipping address to Billing Address"
; jstr jls_21140cdbfc5adac0 "create()"
; jstr jls_3ac340832f29c115 "update"
; jstr jls_4d3be1c35a72b936 "set()"
; jstr jls_553da110e203e4c5 "Failed to create user table"
; jstr jls_5bb7bf134ee6872f "Successfully Set Shipping Address"
; jstr jls_67d9f20d86d77a46 "Failed update of a Users Shipping Address Table"
; jstr jls_6e17d5869f3b9a33 "Failed to set Shipping Address"
; jstr jls_6f3446d8579a0665 "Restore Successful"
; jstr jls_76cdb31706ddb41f "Successfull update of a Users Shipping Address table"
; jstr jls_76de22adf1355a4a "Successfully Added Shipping Address"
; jstr jls_815f64cea45bf104 "Failed to drop Admin table"
; jstr jls_8418bed2079a78bd "No Billing Address"
; jstr jls_a1996b8bdb39c650 "backup()"
; jstr jls_ab33fe29ae5af91d "Failed to make backup"
; jstr jls_af662664efcc2c53 "Backup Successful"
; jstr jls_b4753a3f010d13e8 "Failed to remove Shipping Address"
; jstr jls_b8f816ea78e4e8e7 "setToBillingAddress()"
; jstr jls_cebbb7bd2c2a91d0 "Failed to restore backup"
; jstr jls_d171803a6d9088ff "Successfully Removed Shipping Address"
; jstr jls_e0df5f3dfd2650ae "insert"
; jstr jls_e5c460137a981b96 "restore()"
; jstr jls_f469e410ff8a1f94 "update()"
; jstr jls_f4e135de3e3d3dcf "Successfully Updated Shipping Address"

