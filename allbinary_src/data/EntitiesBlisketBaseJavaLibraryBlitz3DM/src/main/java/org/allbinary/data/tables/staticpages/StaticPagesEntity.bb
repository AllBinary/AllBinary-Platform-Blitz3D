; jpackage org.allbinary.data.tables.staticpages
; jclass StaticPagesEntity extends AbSqlBean implements StaticPagesEntityInterface
; jfield StaticPagesEntity logUtil basicItemData TABLENAME
Global StaticPagesEntity__sinit% = 0
Function StaticPagesEntity__clinit%()
    If (StaticPagesEntity__sinit <> 0) Then
        Return 0
    EndIf
    StaticPagesEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function StaticPagesEntity__initFields%(this%)
    StaticPagesEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesEntity__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesEntity__uset_TABLENAME(this, jr_str(jls_740bba2a4868ea27))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesEntity__init_0%(this%)
    AbSqlBean__init_1(this, StaticPagesDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesEntity__initFields(this)
    jm_setTableName_1__hS(this, StaticPagesEntity__uget_TABLENAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesEntity__new_0%()
    Local this%
    StaticPagesEntity__clinit()
    this = jnew(jcid_StaticPagesEntity, jsize_StaticPagesEntity)
    StaticPagesEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticPagesEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%, jt_0%, l_e%
    l_values = p_values
    Repeat
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(StaticPagesEntity__uget_logUtil(this), jgetf_SUCCESS(StaticPagesEntity__uget_commonStrings(this)), this, StaticPagesEntity__uget_INSERT(this))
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
            jm_put_4__hSOUU(StaticPagesEntity__uget_logUtil(this), jgetf_FAILURE(StaticPagesEntity__uget_commonStrings(this)), this, StaticPagesEntity__uget_INSERT(this), l_e)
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
Function StaticPagesEntity__m_getFile_2__pSS%(this%, p_store%, p_keywords%)
    Local l_store%, l_keywords%, l_whereHashMap%, l_file%
    l_store = p_store
    l_keywords = p_keywords
    l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_whereHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_store)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_whereHashMap, jgetf_KEYWORDS(StaticPagesEntity__uget_basicItemData(this)), l_keywords)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = AbSqlBean__m_getField_2__hOS(this, l_whereHashMap, SearchData__sget_PAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_file
    Return 0
    Return 0
End Function
Function StaticPagesEntity__m_delete_1__pS%(this%, p_keywords%)
    Local l_keywords%
    l_keywords = p_keywords
    AbSqlBean__m_deleteWhere_2__hSS(this, jgetf_KEYWORDS(StaticPagesEntity__uget_basicItemData(this)), l_keywords)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesEntity__m_dropTable_0%(this%)
    Local l_returnStr%
    l_returnStr = AbSqlBean__m_dropTable_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_returnStr
    Return 0
    Return 0
End Function
Function StaticPagesEntity__m_update_1__pO%(this%, p_updatedValues%)
    Local l_updatedValues%
    l_updatedValues = p_updatedValues
    AbSqlBean__m_updateWhere_3__hSOO(this, jgetf_KEYWORDS(StaticPagesEntity__uget_basicItemData(this)), jm_get_1__hS(l_updatedValues, jgetf_KEYWORDS(StaticPagesEntity__uget_basicItemData(this))), l_updatedValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesEntity__m_createTableStatement_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(StaticPagesEntity__uget_sqlStrings(this))), StaticPagesEntity__uget_TABLENAME(this)), jgetf_START(StaticPagesEntity__uget_sqlStrings(this))), jgetf_NAME(StoreFrontData__s_getInstance_0())), jgetf_SIXTY_CHAR_COLUMN_NOT_NULL(StaticPagesEntity__uget_sqlTypeStrings(this))), jgetf_KEYWORDS(StaticPagesEntity__uget_basicItemData(this))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(StaticPagesEntity__uget_sqlTypeStrings(this))), SearchData__sget_PAGE()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(StaticPagesEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(StaticPagesEntity__uget_sqlStrings(this))), jgetf_NAME(StoreFrontData__s_getInstance_0())), jgetf_COMMA_SEP(CommonSeps__s_getInstance_0())), jgetf_KEYWORDS(StaticPagesEntity__uget_basicItemData(this))), jgetf_END(StaticPagesEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function StaticPagesEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
; jstr jls_740bba2a4868ea27 "staticpages"

