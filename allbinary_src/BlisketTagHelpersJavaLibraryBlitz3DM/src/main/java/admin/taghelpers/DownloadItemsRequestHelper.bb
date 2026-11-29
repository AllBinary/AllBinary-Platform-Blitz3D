; jpackage admin.taghelpers
; jclass DownloadItemsRequestHelper extends ModifyTable
; jfield DownloadItemsRequestHelper logUtil downloadableItem
Global DownloadItemsRequestHelper__sinit% = 0
Function DownloadItemsRequestHelper__clinit%()
    If (DownloadItemsRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    DownloadItemsRequestHelper__sinit = 1
    ModifyTable__clinit()
    Return 0
    Return 0
End Function
Function DownloadItemsRequestHelper__initFields%(this%)
    DownloadItemsRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadItemsRequestHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, l_inventoryTag%, l_inventoryItemViewParentTagHelper%, l_downloadableInventoryItemView%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    ModifyTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemsRequestHelper__initFields(this)
    l_inventoryTag = jm_get_1__hS(l_hashMap, AbTagData__sget_PARENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inventoryItemViewParentTagHelper = InventoryItemViewParentTagHelper__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_downloadableInventoryItemView = jm_getDownloadableInventoryItemView_1__hO(l_inventoryItemViewParentTagHelper, l_inventoryTag)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemsRequestHelper__uset_downloadableItem(this, jm_getDownloadableItem_0(l_downloadableInventoryItemView))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadItemsRequestHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    DownloadItemsRequestHelper__clinit()
    this = jnew(jcid_DownloadItemsRequestHelper, jsize_DownloadItemsRequestHelper)
    DownloadItemsRequestHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadItemsRequestHelper__m_insert_0%(this%)
    Local l_vector%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_vector = jm_toVector_0(DownloadItemsRequestHelper__uget_downloadableItem(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_1__hO(jm_getDownloadItemsEntityInstance_0(DownloadItemsEntityFactory__s_getInstance_0()), l_vector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_concat(jr_concat(jr_str(jls_bbafe46c1f5001be), jm_getId_0(DownloadItemsRequestHelper__uget_downloadableItem(this))), jr_str(jls_39546fddae314447))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(DownloadItemsRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_ea737e664d79da12))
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
        l_error = jr_concat(jr_concat(jr_str(jls_744c8d664c0d657e), jm_getId_0(DownloadItemsRequestHelper__uget_downloadableItem(this))), jr_str(jls_39546fddae314447))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DownloadItemsRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(DownloadItemsRequestHelper__uget_commonStrings(this)), this, jr_str(jls_3aef2c1dcfdf4615), l_e)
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
Function DownloadItemsRequestHelper__m_delete_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        jm_delete_1__hS(jm_getDownloadItemsEntityInstance_0(DownloadItemsEntityFactory__s_getInstance_0()), jm_getId_0(DownloadItemsRequestHelper__uget_downloadableItem(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_str(jls_998ad6f12ce5285a)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(DownloadItemsRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_8afcdafdfdcc2862))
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
            jm_put_4__hSOSU(DownloadItemsRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(DownloadItemsRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e)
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
Function DownloadItemsRequestHelper__m_update_0%(this%)
    Local l_success%, l_values%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_d46f19e12542a424)
        l_values = jm_toHashMap_0(DownloadItemsRequestHelper__uget_downloadableItem(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_1__hO(jm_getDownloadItemsEntityInstance_0(DownloadItemsEntityFactory__s_getInstance_0()), l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(DownloadItemsRequestHelper__uget_logUtil(this), jr_concat(jr_concat(jm_getId_0(DownloadItemsRequestHelper__uget_downloadableItem(this)), jgetf_SPACE(CommonSeps__s_getInstance_0())), l_success), this, jr_str(jls_f469e410ff8a1f94))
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
        l_error = jr_concat(jr_str(jls_ed65fc4f58d31b58), jm_getId_0(DownloadItemsRequestHelper__uget_downloadableItem(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DownloadItemsRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(DownloadItemsRequestHelper__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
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
; jstr jls_39546fddae314447 " into downloaditems table"
; jstr jls_3aef2c1dcfdf4615 "inserts()"
; jstr jls_744c8d664c0d657e "Failed to insert "
; jstr jls_8afcdafdfdcc2862 "delete()"
; jstr jls_998ad6f12ce5285a "Successfully deleted"
; jstr jls_bbafe46c1f5001be "Successfully inserted "
; jstr jls_d46f19e12542a424 "Update Successful"
; jstr jls_e274abcaad0a7fff "Failed to delete"
; jstr jls_ea737e664d79da12 "insert()"
; jstr jls_ed65fc4f58d31b58 "Failed to update: "
; jstr jls_f469e410ff8a1f94 "update()"

