; jpackage org.allbinary.data.tables.workflow
; jclass WorkFlowEntity extends AbSqlBean implements WorkFlowEntityInterface
; jfield WorkFlowEntity logUtil abeClientInformation tableName METHOD_GET METHOD_UPDATE
Global WorkFlowEntity__sinit% = 0
Function WorkFlowEntity__clinit%()
    If (WorkFlowEntity__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function WorkFlowEntity__initFields%(this%)
    WorkFlowEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowEntity__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowEntity__uset_tableName(this, jr_str(jls_b5eafe024b44651f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowEntity__uset_METHOD_GET(this, jr_str(jls_712109514c51d857))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowEntity__uset_METHOD_UPDATE(this, jr_str(jls_3ac340832f29c115))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowEntity__init_0%(this%)
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowEntity__initFields(this)
    jm_setTableName_1__hS(this, WorkFlowEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkFlowEntity__new_0%()
    Local this%
    WorkFlowEntity__clinit()
    this = jnew(jcid_WorkFlowEntity, jsize_WorkFlowEntity)
    WorkFlowEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkFlowEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%, jt_0%, l_e%
    l_values = p_values
    Repeat
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(WorkFlowEntity__uget_logUtil(this), jgetf_SUCCESS(WorkFlowEntity__uget_commonStrings(this)), this, WorkFlowEntity__uget_INSERT(this))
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
            jm_put_4__hSOUU(WorkFlowEntity__uget_logUtil(this), jgetf_FAILURE(WorkFlowEntity__uget_commonStrings(this)), this, WorkFlowEntity__uget_INSERT(this), l_e)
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
Function WorkFlowEntity__m_delete_2__pSS%(this%, p_name%, p_storeName%)
    Local l_name%, l_storeName%, l_keysAndValues%, jt_0%, l_e%
    l_name = p_name
    l_storeName = p_storeName
    Repeat
        l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keysAndValues, jgetf_NAME(WorkFlowData__s_getInstance_0()), l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keysAndValues, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_storeName)
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_deleteWhere_1__hO(this, l_keysAndValues)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(WorkFlowEntity__uget_logUtil(this), jgetf_SUCCESS(WorkFlowEntity__uget_commonStrings(this)), this, jgetf_delete(WorkFlowEntity__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(WorkFlowEntity__uget_logUtil(this), jgetf_FAILURE(WorkFlowEntity__uget_commonStrings(this)), this, jgetf_delete(WorkFlowEntity__uget_commonStrings(this)), l_e)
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
Function WorkFlowEntity__m_get_2__pSS%(this%, p_name%, p_storeName%)
    Local l_name%, l_storeName%, l_keysAndValues%, l_hashMap%, jt_0%, l_e%, jt_1%
    l_name = p_name
    l_storeName = p_storeName
    Repeat
        l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keysAndValues, jgetf_NAME(WorkFlowData__s_getInstance_0()), l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keysAndValues, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_storeName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashMap = AbSqlBean__m_getRow_1__hO(this, l_keysAndValues)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getInstance_2__hOO(DbWorkFlowFactory__s_getInstance_0(), WorkFlowEntity__uget_abeClientInformation(this), l_hashMap)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(WorkFlowEntity__uget_logUtil(this), jgetf_FAILURE(WorkFlowEntity__uget_commonStrings(this)), this, WorkFlowEntity__uget_METHOD_GET(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(WorkFlowEntity__uget_logUtil(this), jgetf_FAILURE(WorkFlowEntity__uget_commonStrings(this)), this, WorkFlowEntity__uget_METHOD_GET(this), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jthrow(l_e)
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
Function WorkFlowEntity__m_get_1__pS%(this%, p_storeName%)
    Local l_storeName%, l_workFlowsVector%, l_keysAndValues%, l_hashMapVector%, l_size%, l_i%
    Local jfirst_N75882%, l_workFlowHashMap%, jt_0%, l_e%
    l_storeName = p_storeName
    Repeat
        l_workFlowsVector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keysAndValues, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_storeName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashMapVector = AbSqlBean__m_getRows_1__hO(this, l_keysAndValues)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_hashMapVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = 0
        jfirst_N75882 = 1
        Repeat
            If (Not jfirst_N75882) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N75882 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            l_workFlowHashMap = jm_get_1__hI(l_hashMapVector, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_workFlowHashMap <> 0) Then
                jm_add_1__hU(l_workFlowsVector, jm_getInstance_2__hOO(DbWorkFlowFactory__s_getInstance_0(), WorkFlowEntity__uget_abeClientInformation(this), l_workFlowHashMap))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_workFlowsVector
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
            jm_put_4__hSOSU(WorkFlowEntity__uget_logUtil(this), jgetf_FAILURE(WorkFlowEntity__uget_commonStrings(this)), this, WorkFlowEntity__uget_METHOD_GET(this), l_e)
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
Function WorkFlowEntity__m_update_1__pO%(this%, p_updatedValues%)
    Local l_updatedValues%, l_wherekeysAndValues%, jt_0%, l_e%
    l_updatedValues = p_updatedValues
    Repeat
        l_wherekeysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSO(l_wherekeysAndValues, jgetf_NAME(WorkFlowData__s_getInstance_0()), jm_get_1__hS(l_updatedValues, jgetf_NAME(WorkFlowData__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSO(l_wherekeysAndValues, jgetf_NAME(StoreFrontData__s_getInstance_0()), jm_get_1__hS(l_updatedValues, jgetf_NAME(StoreFrontData__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_updateWhere_2__hOO(this, l_wherekeysAndValues, l_updatedValues)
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
            jm_put_4__hSOSU(WorkFlowEntity__uget_logUtil(this), jgetf_FAILURE(WorkFlowEntity__uget_commonStrings(this)), this, WorkFlowEntity__uget_METHOD_UPDATE(this), l_e)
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
Function WorkFlowEntity__m_createTableStatement_0%(this%)
    Local l_workFlowData%, l_stringBuffer%
    l_workFlowData = WorkFlowData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(WorkFlowEntity__uget_sqlStrings(this))), WorkFlowEntity__uget_tableName(this)), jgetf_START(WorkFlowEntity__uget_sqlStrings(this))), jgetf_NAME(l_workFlowData)), jgetf_MAX_CHAR_COLUMN_NOT_NULL(WorkFlowEntity__uget_sqlTypeStrings(this))), jgetf_NAME(StoreFrontData__s_getInstance_0())), jgetf_MAX_CHAR_COLUMN_NOT_NULL(WorkFlowEntity__uget_sqlTypeStrings(this))), DynamicObjectData__sget_NAME()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(WorkFlowEntity__uget_sqlTypeStrings(this))), jgetf_DATA(l_workFlowData)), jgetf_BLOB_NOT_NULL(WorkFlowEntity__uget_sqlTypeStrings(this))), jgetf_TIMECREATED(EntryData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(WorkFlowEntity__uget_sqlTypeStrings(this))), jgetf_LASTMODIFIED(EntryData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(WorkFlowEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(WorkFlowEntity__uget_sqlStrings(this))), jgetf_NAME(l_workFlowData)), jgetf_END(WorkFlowEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function WorkFlowEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function WorkFlowEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
; jstr jls_3ac340832f29c115 "update"
; jstr jls_712109514c51d857 "get()"
; jstr jls_b5eafe024b44651f "workflows"

