; jpackage org.allbinary.data.tables.user.commerce.inventory.order
; jclass OrderItemsEntity extends AbSqlBean implements OrderItemsEntityInterface
; jfield OrderItemsEntity logUtil basicItemData tableName
Global OrderItemsEntity__sinit% = 0
Function OrderItemsEntity__clinit%()
    If (OrderItemsEntity__sinit <> 0) Then
        Return 0
    EndIf
    OrderItemsEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function OrderItemsEntity__initFields%(this%)
    OrderItemsEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemsEntity__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemsEntity__uset_tableName(this, jr_str(jls_b697d20a9e977c16))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemsEntity__init_0%(this%)
    AbSqlBean__init_1(this, HistoryDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemsEntity__initFields(this)
    jm_setTableName_1__hS(this, OrderItemsEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemsEntity__new_0%()
    Local this%
    OrderItemsEntity__clinit()
    this = jnew(jcid_OrderItemsEntity, jsize_OrderItemsEntity)
    OrderItemsEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderItemsEntity__m_insert_2__pSO%(this%, p_userName%, p_order%)
    Local l_userName%, l_order%, l_vector%, l_basket%, l_items%, l_ZERO_STRING%, l_EMPTY_STRING%
    Local l_inventoryEntity%, l_itemsArray%, l_itemsSize%, l_i%, jfirst_N79454%, l_item%, l_itemInterface%
    Local jt_0%, l_e%
    l_userName = p_userName
    l_order = p_order
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_basket = jm_getBasket_0(l_order)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_items = jm_getIds_0(l_basket)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_ZERO_STRING = jgetf_ZERO_STRING(TableDataFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inventoryEntity = jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_itemsArray = jm_toArray_0(l_items)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_itemsSize = jr_alen(l_itemsArray)
        l_i = 0
        jfirst_N79454 = 1
        Repeat
            If (Not jfirst_N79454) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N79454 = 0
            If (Not (l_i < l_itemsSize)) Then
                Exit
            EndIf
            l_item = jr_aget(l_itemsArray, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_itemInterface = jm_getItem_1__hS(l_inventoryEntity, l_item)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_vector = BasicArrayListD__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getNext_0(OrderItemIdGenerator__new_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getId_0(l_order))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jgetf_INTEGER_MAX_VALUE_STRING(TableDataFactory__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_userName)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getStoreName_0(l_order))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getId_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_toString_0(jm_getNumberOf_1__hS(l_basket, l_item)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getNewOrUsed_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getSummary_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getDistributor_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getIdUsedByDistributor_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getProducedBy_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getProductionDate_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getStartProductionDate_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getDescription_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getKeywords_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getCategory_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hU(l_vector, jm_getType_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getSmallImage_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getMediumImage_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getLargeImage_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getWeight_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_toString_0(jm_getPrice_0(l_itemInterface)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getComment_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getCustoms_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, jm_getDownloads_0(l_itemInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_EMPTY_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_ZERO_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_ZERO_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_ZERO_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_vector, l_ZERO_STRING)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_insert_1__hO(this, l_vector)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(OrderItemsEntity__uget_logUtil(this), jr_concat(jr_str(jls_b14afa9058f4a05d), jr_strOfLong(jm_size_0(l_items))), this, OrderItemsEntity__uget_INSERT(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOUU(OrderItemsEntity__uget_logUtil(this), jr_concat(jr_str(jls_b2c4679533f8dc89), jm_toString_0(l_vector)), this, OrderItemsEntity__uget_INSERT(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemsEntity__m_setStatus_3__pSSS%(this%, p_orderId%, p_groupId%, p_status%)
    Local l_orderId%, l_groupId%, l_status%, l_whereHashMap%, l_updateHashMap%, jt_0%, l_e%
    l_orderId = p_orderId
    l_groupId = p_groupId
    l_status = p_status
    Repeat
        l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_updateHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereHashMap, OrderData__sget_ID(), l_orderId)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereHashMap, ShippingMethodData__sget_GROUP(), l_groupId)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_updateHashMap, OrderHistoryData__sget_STATUS(), l_status)
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_updateWhere_2__hOO(this, l_whereHashMap, l_updateHashMap)
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(OrderItemsEntity__uget_logUtil(this), jgetf_FAILURE(OrderItemsEntity__uget_commonStrings(this)), this, jr_str(jls_37bfbdde861cda1a), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemsEntity__m_isEverythingShipped_1__pS%(this%, p_orderId%)
    Local l_orderId%, l_itemStatusVector%, l_size%, l_index%, jfirst_N82294%, l_status%, jt_0%
    Local l_e%
    l_orderId = p_orderId
    Repeat
        l_itemStatusVector = AbSqlBean__m_getColumnWhere_3__hSSS(this, OrderHistoryData__sget_STATUS(), OrderData__sget_ID(), l_orderId)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_itemStatusVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N82294 = 1
        Repeat
            If (Not jfirst_N82294) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N82294 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_status = jm_get_1__hI(l_itemStatusVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(l_status, OrderHistoryData__sget_SHIPPED()) <> 0) Then
                Return 0
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(OrderItemsEntity__uget_logUtil(this), jgetf_FAILURE(OrderItemsEntity__uget_commonStrings(this)), this, jr_str(jls_2d1826be483f78ba), l_e)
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
Function OrderItemsEntity__m_getBasketReview_1__pS%(this%, p_orderId%)
    Local l_orderId%, l_basketReview%, l_keyValues%, l_items%, l_entryData%, jt_0%, l_EMPTY_STRING%
    Local l_itemsArray%, l_itemsSize%, l_i%, jfirst_N83165%, l_itemHashMap%, l_item%, jt_1%
    Local l_e%
    l_orderId = p_orderId
    Repeat
        l_basketReview = BasketReview__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keyValues, OrderData__sget_ID(), l_orderId)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_items = AbSqlBean__m_getRows_1__hO(this, l_keyValues)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_entryData = EntryData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_items <> 0)
        If jt_0 Then
            jt_0 = (jm_size_0(l_items) > 0)
        EndIf
        If jt_0 Then
            l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_itemsArray = jm_toArray_0(l_items)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_itemsSize = jr_alen(l_itemsArray)
            l_i = 0
            jfirst_N83165 = 1
            Repeat
                If (Not jfirst_N83165) Then
                    l_i = (l_i + 1)
                EndIf
                jfirst_N83165 = 0
                If (Not (l_i < l_itemsSize)) Then
                    Exit
                EndIf
                l_itemHashMap = jr_aget(l_itemsArray, l_i)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_itemHashMap, jgetf_INBASKETS(OrderItemsEntity__uget_basicItemData(this)), l_EMPTY_STRING)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_itemHashMap, jgetf_ENABLE(l_entryData), l_EMPTY_STRING)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_itemHashMap, jgetf_TIMECREATED(l_entryData), l_EMPTY_STRING)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_itemHashMap, jgetf_LASTMODIFIED(l_entryData), l_EMPTY_STRING)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_itemHashMap, jgetf_GROUPS(OrderItemsEntity__uget_basicItemData(this)), l_EMPTY_STRING)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_itemHashMap, jgetf_OPTIONS(OrderItemsEntity__uget_basicItemData(this)), l_EMPTY_STRING)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_itemHashMap, jgetf_PERMISSIONS(OrderItemsEntity__uget_basicItemData(this)), l_EMPTY_STRING)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_itemHashMap, jgetf_SPECIALS(OrderItemsEntity__uget_basicItemData(this)), l_EMPTY_STRING)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_item = Item__new_1(l_itemHashMap)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addItem_1__hO(l_basketReview, l_item)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_basketReview
        Else
            Return 0
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(OrderItemsEntity__uget_logUtil(this), jgetf_FAILURE(OrderItemsEntity__uget_commonStrings(this)), this, jr_str(jls_48566d98f2d61b3d), l_e)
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
Function OrderItemsEntity__m_createTableStatement_0%(this%)
    Local l_entryData%, l_stringBuffer%
    l_entryData = EntryData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f587077792fd994a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderItemsEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_bbee82c7d7ba77f5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ID(l_entryData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderData__sget_ID())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingMethodData__sget_GROUP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UserData__sget_USERNAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ID(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NUMBER(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEWORUSED(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SUMMARY(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DISTRIBUTOR(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_IDUSEDBYDISTRIBUTOR(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRODUCEDBY(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRODUCTIONDATE(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_STARTPRODUCTIONDATE(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DESCRIPTION(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_BLOB_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_KEYWORDS(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jgetf_CATEGORY(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jgetf_TYPE(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SMALLIMAGE(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MEDIUMIMAGE(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_LARGEIMAGE(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WEIGHT(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRICE(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cb472485454e93f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMENT(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_BLOB_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CUSTOMS(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DOWNLOADS(OrderItemsEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingMethodData__sget_COST())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, OrderHistoryData__sget_TAX())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_STREET())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_CITY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_STATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_CODE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingAddressData__sget_COUNTRY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, ShippingMethodData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPECIAL(l_entryData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a79dddc510b0a8cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_STATUS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_CANCELINFO())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_CANCELTYPE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_SHIPPEDDATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6c6282270c79f023))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_ORDERDATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(OrderItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_TRANSDATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6c6282270c79f023))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, OrderHistoryData__sget_CANCELDATE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6c6282270c79f023))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7ed6a231b886969c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ID(l_entryData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9afe002a02e3c342))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function OrderItemsEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function OrderItemsEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
Function OrderItemsEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%
    l_values = p_values
    AbSqlBean__m_insert_1__hO(this, l_values)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2d1826be483f78ba "isEverythingShipped"
; jstr jls_37bfbdde861cda1a "setStatus"
; jstr jls_48566d98f2d61b3d "getBasketReview"
; jstr jls_6c6282270c79f023 " BIGINT(19) UNSIGNED ,"
; jstr jls_7ed6a231b886969c "PRIMARY KEY("
; jstr jls_9afe002a02e3c342 ") )"
; jstr jls_a79dddc510b0a8cf " VARCHAR(255) ,"
; jstr jls_b14afa9058f4a05d "Command Success Added: "
; jstr jls_b2c4679533f8dc89 "Command Failed: "
; jstr jls_b697d20a9e977c16 "orderitems"
; jstr jls_bbee82c7d7ba77f5 " ("
; jstr jls_cb472485454e93f0 " VARCHAR(20) NOT NULL,"
; jstr jls_f587077792fd994a "CREATE TABLE "

