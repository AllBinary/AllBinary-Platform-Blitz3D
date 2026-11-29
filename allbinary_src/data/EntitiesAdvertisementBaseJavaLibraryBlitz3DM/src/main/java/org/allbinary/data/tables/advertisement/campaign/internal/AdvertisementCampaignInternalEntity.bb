; jpackage org.allbinary.data.tables.advertisement.campaign.internal
; jclass AdvertisementCampaignInternalEntity extends AbSqlBean implements AdvertisementCampaignInternalEntityInterface
; jfield AdvertisementCampaignInternalEntity logUtil tableName
Global AdvertisementCampaignInternalEntity__sinit% = 0
Function AdvertisementCampaignInternalEntity__clinit%()
    If (AdvertisementCampaignInternalEntity__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaignInternalEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__initFields%(this%)
    AdvertisementCampaignInternalEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaignInternalEntity__uset_tableName(this, jr_str(jls_52d93abefa3a007d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__init_0%(this%)
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaignInternalEntity__initFields(this)
    jm_setTableName_1__hS(this, AdvertisementCampaignInternalEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__new_0%()
    Local this%
    AdvertisementCampaignInternalEntity__clinit()
    this = jnew(jcid_AdvertisementCampaignInternalEntity, jsize_AdvertisementCampaignInternalEntity)
    AdvertisementCampaignInternalEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__m_delete_1__pS%(this%, p_value%)
    Local l_value%, jt_0%, l_e%
    l_value = p_value
    Repeat
        AbSqlBean__m_deleteWhere_2__hSS(this, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AdvertisementCampaignInternalEntity__uget_logUtil(this), jgetf_SUCCESS(AdvertisementCampaignInternalEntity__uget_commonStrings(this)), this, jgetf_delete(AdvertisementCampaignInternalEntity__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(AdvertisementCampaignInternalEntity__uget_logUtil(this), jgetf_FAILURE(AdvertisementCampaignInternalEntity__uget_commonStrings(this)), this, jgetf_delete(AdvertisementCampaignInternalEntity__uget_commonStrings(this)), l_e)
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
Function AdvertisementCampaignInternalEntity__m_getCampaignsInStore_1__pS%(this%, p_storeName%)
    Local l_storeName%, l_keysAndValues%, l_hashMapVector%, l_vector%, l_size%, l_index%, jfirst_N74279%
    Local l_hashMap%
    l_storeName = p_storeName
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMapVector = AbSqlBean__m_getRows_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_hashMapVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74279 = 1
    Repeat
        If (Not jfirst_N74279) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74279 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_hashMap = jm_get_1__hI(l_hashMapVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_hashMap <> 0) Then
            jm_add_1__hO(l_vector, AdvertisementCampaign__new_1(l_hashMap))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AdvertisementCampaigns__new_1(l_vector)
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__m_get_2__pSS%(this%, p_storeName%, p_name%)
    Local l_storeName%, l_name%, l_keysAndValues%, l_hashMap%
    l_storeName = p_storeName
    l_name = p_name
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jgetf_NAME(AdvertisementCampaignData__s_getInstance_0()), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = AbSqlBean__m_getRow_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_hashMap <> 0) Then
        Return AdvertisementCampaign__new_1(l_hashMap)
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__m_update_1__pO%(this%, p_updatedValues%)
    Local l_updatedValues%
    l_updatedValues = p_updatedValues
    AbSqlBean__m_updateWhere_3__hSOO(this, jgetf_ID(jm_getInstance_0(EntryData__s_getInstance_0())), jm_get_1__hS(l_updatedValues, jgetf_ID(jm_getInstance_0(EntryData__s_getInstance_0()))), l_updatedValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__m_createTableStatement_0%(this%)
    Local l_entryData%, l_advertisementCampaignData%, l_stringBuffer%
    l_entryData = jm_getInstance_0(EntryData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_advertisementCampaignData = AdvertisementCampaignData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(AdvertisementCampaignInternalEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START(AdvertisementCampaignInternalEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jgetf_ID(l_entryData)), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(AdvertisementCampaignInternalEntity__uget_sqlTypeStrings(this))), jgetf_NAME(StoreFrontData__s_getInstance_0())), jgetf_MAX_CHAR_COLUMN_NOT_NULL(AdvertisementCampaignInternalEntity__uget_sqlTypeStrings(this))), jgetf_NAME(l_advertisementCampaignData)), jgetf_MAX_CHAR_COLUMN_NOT_NULL(AdvertisementCampaignInternalEntity__uget_sqlTypeStrings(this))), jgetf_DESCRIPTION(l_advertisementCampaignData)), jgetf_MAX_CHAR_COLUMN_NOT_NULL(AdvertisementCampaignInternalEntity__uget_sqlTypeStrings(this))), jgetf_CONFIG(l_advertisementCampaignData)), jgetf_BLOB_NOT_NULL(AdvertisementCampaignInternalEntity__uget_sqlTypeStrings(this))), jgetf_START(TimeData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(AdvertisementCampaignInternalEntity__uget_sqlTypeStrings(this))), jgetf_END(TimeData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(AdvertisementCampaignInternalEntity__uget_sqlTypeStrings(this))), jgetf_TIMECREATED(l_entryData)), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(AdvertisementCampaignInternalEntity__uget_sqlTypeStrings(this))), jgetf_LASTMODIFIED(l_entryData)), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(AdvertisementCampaignInternalEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(AdvertisementCampaignInternalEntity__uget_sqlStrings(this))), jgetf_ID(l_entryData)), jgetf_END(AdvertisementCampaignInternalEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__m_createTable_0%(this%)
    Local l_returnStr%
    l_returnStr = AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_returnStr
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%
    l_values = p_values
    AbSqlBean__m_insert_1__hO(this, l_values)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_52d93abefa3a007d "adCampaignInternal"

