; jpackage org.allbinary.business.init
; jclass InitInfoEntity extends InitSql
; jfield InitInfoEntity NAME NOTHING tableName tableData NOT_IN_DB METHOD_GET METHOD_IS METHOD_ADD CREATED_SUCCESS FAILED_TO_CREATE
Global InitInfoEntity__sinit% = 0
Function InitInfoEntity__clinit%()
    If (InitInfoEntity__sinit <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__sinit = 1
    InitSql__clinit()
    Return 0
    Return 0
End Function
Function InitInfoEntity__initFields%(this%)
    InitInfoEntity__uset_NAME(this, jr_str(jls_d29ba2bba61589a2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__uset_NOTHING(this, jr_str(jls_8697250efc73639d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__uset_tableName(this, jr_str(jls_24cbed7f296e16a4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__uset_NOT_IN_DB(this, jr_str(jls_366d71770dd37fcb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__uset_METHOD_GET(this, jr_str(jls_712109514c51d857))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__uset_METHOD_IS(this, jr_str(jls_d6b6f300152f6cf4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__uset_METHOD_ADD(this, jr_str(jls_8e5a2257d61db965))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__uset_CREATED_SUCCESS(this, jr_str(jls_964676a5522d4dc1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__uset_FAILED_TO_CREATE(this, jr_str(jls_87e646918f658d8a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfoEntity__init_0%(this%)
    Local l_stringBuffer%
    InitSql__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__initFields(this)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(InitInfoEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InitInfoEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START(InitInfoEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InitInfoEntity__uget_NOTHING(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InitInfoEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTING(InitInfo__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InitInfoEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTHTMLPATH(InitInfo__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InitInfoEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAINPATH(InitInfo__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InitInfoEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRIMARY_KEY(InitInfoEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InitInfoEntity__uget_NOTHING(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_END(InitInfoEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitInfoEntity__uset_tableData(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTable_1__hS(this, InitInfoEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfoEntity__new_0%()
    Local this%
    InitInfoEntity__clinit()
    this = jnew(jcid_InitInfoEntity, jsize_InitInfoEntity)
    InitInfoEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitInfoEntity__m_get_0%(this%)
    Local l_keyAndValue%, l_hashMap%, jt_0%, l_e%
    Repeat
        l_keyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keyAndValue, InitInfoEntity__uget_NOTHING(this), InitInfoEntity__uget_NOTHING(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashMap = InitInfoEntity__u_getRow_1__hO(this, l_keyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_hashMap <> 0) Then
            jm_set_1__hO(InitInfo__s_getInstance_0(), l_hashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 1
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                PreLogUtil__s_put_3__hSSS(InitInfoEntity__uget_NOT_IN_DB(this), InitInfoEntity__uget_NAME(this), InitInfoEntity__uget_METHOD_GET(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(InitInfoEntity__uget_commonStrings(this)), InitInfoEntity__uget_NAME(this), InitInfoEntity__uget_METHOD_GET(this), l_e)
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
Function InitInfoEntity__m_is_0%(this%)
    Local l_keyAndValue%, l_hashMap%, jt_0%, l_e%
    Repeat
        l_keyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keyAndValue, InitInfoEntity__uget_NOTHING(this), InitInfoEntity__uget_NOTHING(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashMap = InitInfoEntity__u_getRow_1__hO(this, l_keyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_hashMap <> 0) Then
            Return 1
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                PreLogUtil__s_put_3__hSSS(InitInfoEntity__uget_NOT_IN_DB(this), InitInfoEntity__uget_NAME(this), InitInfoEntity__uget_METHOD_IS(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(InitInfoEntity__uget_commonStrings(this)), InitInfoEntity__uget_NAME(this), InitInfoEntity__uget_METHOD_IS(this), l_e)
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
Function InitInfoEntity__m_update_0%(this%)
    InitInfoEntity__u_updateWhere_3__hSSU(this, InitInfoEntity__uget_NOTHING(this), InitInfoEntity__uget_NOTHING(this), jm_toHashMap_0(InitInfo__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfoEntity__m_add_0%(this%)
    Local l_values%, jt_0%, l_e%
    Repeat
        l_values = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, InitInfoEntity__uget_NOTHING(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jm_getTesting_0(InitInfo__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jm_getTestHtmlPath_0(InitInfo__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jm_getMainPath_0(InitInfo__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        InitInfoEntity__u_insert_1__hO(this, l_values)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(InitInfoEntity__uget_commonStrings(this)), InitInfoEntity__uget_NAME(this), InitInfoEntity__uget_METHOD_ADD(this), l_e)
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
Function InitInfoEntity__m_createTable_0%(this%)
    Local l_stringBuffer%
    If (InitSql__m_createTable_1__hS(this, InitInfoEntity__uget_tableData(this)) <> 0) Then
        Return jr_concat(InitInfoEntity__uget_tableName(this), InitInfoEntity__uget_CREATED_SUCCESS(this))
    Else
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, InitInfoEntity__uget_FAILED_TO_CREATE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, InitInfoEntity__uget_tableData(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_toString_0(l_stringBuffer)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_24cbed7f296e16a4 "initdata"
; jstr jls_366d71770dd37fcb "Not In DB"
; jstr jls_712109514c51d857 "get()"
; jstr jls_8697250efc73639d "NOTHING"
; jstr jls_87e646918f658d8a "Failed to create "
; jstr jls_8e5a2257d61db965 "add()"
; jstr jls_964676a5522d4dc1 " Created Successfully"
; jstr jls_d29ba2bba61589a2 "InitInfoEntity"
; jstr jls_d6b6f300152f6cf4 "is()"

