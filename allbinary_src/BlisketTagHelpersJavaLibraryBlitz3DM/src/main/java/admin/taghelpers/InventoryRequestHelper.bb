; jpackage admin.taghelpers
; jclass InventoryRequestHelper extends ModifyTable
; jfield InventoryRequestHelper logUtil basicItemData itemInterface
Global InventoryRequestHelper__sinit% = 0
Function InventoryRequestHelper__clinit%()
    If (InventoryRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    InventoryRequestHelper__sinit = 1
    ModifyTable__clinit()
    Return 0
    Return 0
End Function
Function InventoryRequestHelper__initFields%(this%)
    InventoryRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryRequestHelper__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryRequestHelper__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%, l_inventoryTag%, l_itemView%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    ModifyTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryRequestHelper__initFields(this)
    l_inventoryTag = jm_get_1__hS(l_propertiesHashMap, AbTagData__sget_PARENT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_itemView = jm_getInventoryItemView_1__hO(InventoryItemViewParentTagHelper__s_getInstance_0(), l_inventoryTag)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryRequestHelper__uset_itemInterface(this, jm_getItemInterface_0(l_itemView))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryRequestHelper__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    InventoryRequestHelper__clinit()
    this = jnew(jcid_InventoryRequestHelper, jsize_InventoryRequestHelper)
    InventoryRequestHelper__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryRequestHelper__m_insert_0%(this%)
    Local l_dataMappingInterface%, l_values%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_dataMappingInterface = jm_getItemInterface_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_values = jm_toVector_0(l_dataMappingInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_1__hO(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_str(jls_d0e320286e807a3d)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InventoryRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_ea737e664d79da12))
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
        l_error = jr_str(jls_e373c4cb8950b459)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(InventoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_ea737e664d79da12), l_e)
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
Function InventoryRequestHelper__m_delete_0%(this%)
    Local l_dataMappingInterface%, l_id%, l_stringBuffer%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_dataMappingInterface = jm_getItemInterface_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_id = jm_getKey_0(l_dataMappingInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_deleteWhere_2__hSS(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), jgetf_ID(InventoryRequestHelper__uget_basicItemData(this)), l_id)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_5bd3d72eeb07c3f4))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_ID(InventoryRequestHelper__uget_basicItemData(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_43ec3e5dee6e706a))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_id)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_25201134473eef31))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InventoryRequestHelper__uget_logUtil(this), l_success, this, jgetf_DO_START_TAG(InventoryRequestHelper__uget_tagStrings(this)))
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
        l_error = jr_str(jls_152fb4f90a3695b3)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(InventoryRequestHelper__uget_commonStrings(this)), this, jgetf_DO_START_TAG(InventoryRequestHelper__uget_tagStrings(this)), l_e)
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
Function InventoryRequestHelper__m_update_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        jm_delete_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_str(jls_435dca953ba9f20f)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InventoryRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_f469e410ff8a1f94))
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
        l_error = jr_str(jls_406fff2b5fb26c9c)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(InventoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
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
Function InventoryRequestHelper__m_getItemInterface_0%(this%)
    Return InventoryRequestHelper__uget_itemInterface(this)
    Return 0
    Return 0
End Function
; jstr jls_152fb4f90a3695b3 "Failed to remove item with from Inventory"
; jstr jls_25201134473eef31 " from to the Inventory table"
; jstr jls_406fff2b5fb26c9c "Failed To Update Item"
; jstr jls_435dca953ba9f20f "Item Successfully Updated"
; jstr jls_43ec3e5dee6e706a "="
; jstr jls_5bd3d72eeb07c3f4 "Successfully Removed the item with "
; jstr jls_d0e320286e807a3d "Successfully Added Product"
; jstr jls_e373c4cb8950b459 "Failed to add item to Inventory"
; jstr jls_ea737e664d79da12 "insert()"
; jstr jls_f469e410ff8a1f94 "update()"

