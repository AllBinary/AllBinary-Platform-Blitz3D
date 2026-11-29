; jpackage org.allbinary.logic.communication.sql.connection.pool
; jclass SqlConnectionPool extends Object
; jfield SqlConnectionPool logUtil stdUtil connectionHashMap FIRST_NEW_CONNECTION_CREATED FIRST NEW_CONNECTION_FOR CREATED NUMBER_OF_SQL_CONNECTIONS_FOR NUMBER_OF_SQL_CONNECTION_VECTORS IS CONNECTION_ALLREADY_CLOSED METHOD_GET METHOD_ADD
Global SqlConnectionPool__sinit% = 0
Global SqlConnectionPool__sv_instance% = 0
Function SqlConnectionPool__sget_instance%()
    SqlConnectionPool__clinit()
    Return SqlConnectionPool__sv_instance
    Return 0
End Function
Function SqlConnectionPool__sset_instance%(v%)
    SqlConnectionPool__clinit()
    SqlConnectionPool__sv_instance = v
    Return v
    Return 0
End Function
Function SqlConnectionPool__clinit%()
    If (SqlConnectionPool__sinit <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__sinit = 1
    Object__clinit()
    SqlConnectionPool__sv_instance = SqlConnectionPool__new_0()
    Return 0
    Return 0
End Function
Function SqlConnectionPool__initFields%(this%)
    SqlConnectionPool__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_stdUtil(this, StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_connectionHashMap(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_FIRST_NEW_CONNECTION_CREATED(this, jr_str(jls_0d640b48d784c25d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_FIRST(this, jr_str(jls_7b7e4b60a7054ff7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_NEW_CONNECTION_FOR(this, jr_str(jls_3c3a4d59095fda9e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_CREATED(this, jr_str(jls_b7bd2eef849e5c16))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_NUMBER_OF_SQL_CONNECTIONS_FOR(this, jr_str(jls_f3180447e83828b2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_NUMBER_OF_SQL_CONNECTION_VECTORS(this, jr_str(jls_ed1bdfb81da10ce6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_IS(this, jr_str(jls_b188b7159698344a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_CONNECTION_ALLREADY_CLOSED(this, jr_str(jls_f91dca1d65447ceb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_METHOD_GET(this, jr_str(jls_712109514c51d857))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__uset_METHOD_ADD(this, jr_str(jls_8e5a2257d61db965))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SqlConnectionPool__s_getInstance_0%()
    SqlConnectionPool__clinit()
    Return SqlConnectionPool__sget_instance()
    Return 0
    Return 0
End Function
Function SqlConnectionPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlConnectionPool__initFields(this)
    Return 0
    Return 0
End Function
Function SqlConnectionPool__new_0%()
    Local this%
    SqlConnectionPool__clinit()
    this = jnew(jcid_SqlConnectionPool, jsize_SqlConnectionPool)
    SqlConnectionPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SqlConnectionPool__m_get_1__pS%(this%, p_url%)
    Local l_url%, l_connectionVector%, l_stringBuffer%, l_size%, l_i%, jfirst_N74146%, l_sqlConnection%
    l_url = p_url
    If (SqlConnectionPool__uget_connectionHashMap(this) = 0) Then
        SqlConnectionPool__uset_connectionHashMap(this, jm_createHashMap_0(SqlConnectionPool__uget_stdUtil(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGPOOL(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(SqlConnectionPool__uget_logUtil(this), jr_concat(SqlConnectionPool__uget_FIRST_NEW_CONNECTION_CREATED(this), l_url), this, SqlConnectionPool__uget_METHOD_GET(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return DriverManager__s_getConnection_1__hS(l_url)
    Else
        l_connectionVector = jm_get_1__hS(SqlConnectionPool__uget_connectionHashMap(this), l_url)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_connectionVector = 0) Then
            l_connectionVector = BasicArrayListD__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGPOOL(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, SqlConnectionPool__uget_FIRST(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, SqlConnectionPool__uget_NEW_CONNECTION_FOR(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, l_url)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, SqlConnectionPool__uget_CREATED(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(SqlConnectionPool__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, SqlConnectionPool__uget_METHOD_GET(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return DriverManager__s_getConnection_1__hS(l_url)
        ElseIf (jm_size_0(l_connectionVector) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGPOOL(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(SqlConnectionPool__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), SqlConnectionPool__uget_NEW_CONNECTION_FOR(this)), l_url), SqlConnectionPool__uget_CREATED(this))), this, SqlConnectionPool__uget_METHOD_GET(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return DriverManager__s_getConnection_1__hS(l_url)
        Else
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_size = jm_size_0(l_connectionVector)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_i = 0
            jfirst_N74146 = 1
            Repeat
                If (Not jfirst_N74146) Then
                    l_i = (l_i + 1)
                EndIf
                jfirst_N74146 = 0
                If (Not (l_i < l_size)) Then
                    Exit
                EndIf
                l_sqlConnection = jm_get_1__hI(l_connectionVector, l_i)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_isClosed_0(l_sqlConnection) = 0) Then
                    jm_remove_1__hO(l_connectionVector, l_sqlConnection)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_put_2__hSO(SqlConnectionPool__uget_connectionHashMap(this), l_url, l_connectionVector)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGPOOL(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_append_1__hS(l_stringBuffer, SqlConnectionPool__uget_NUMBER_OF_SQL_CONNECTIONS_FOR(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_append_1__hS(l_stringBuffer, l_url)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_append_1__hS(l_stringBuffer, SqlConnectionPool__uget_IS(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_connectionVector))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_putF_3__hSOS(SqlConnectionPool__uget_logUtil(this), jr_concat(SqlConnectionPool__uget_NUMBER_OF_SQL_CONNECTION_VECTORS(this), jr_strOfLong(jm_size_0(SqlConnectionPool__uget_connectionHashMap(this)))), this, SqlConnectionPool__uget_METHOD_GET(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_putF_3__hSOS(SqlConnectionPool__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, SqlConnectionPool__uget_METHOD_GET(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    Return l_sqlConnection
                EndIf
            Forever
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGPOOL(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, SqlConnectionPool__uget_NEW_CONNECTION_FOR(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_url)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, SqlConnectionPool__uget_CREATED(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(SqlConnectionPool__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, SqlConnectionPool__uget_METHOD_GET(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DriverManager__s_getConnection_1__hS(l_url)
    Return 0
    Return 0
End Function
Function SqlConnectionPool__m_add_2__pSO%(this%, p_url%, p_sqlConnection%)
    Local l_url%, l_sqlConnection%, l_connectionVector%, l_stringBuffer%
    l_url = p_url
    l_sqlConnection = p_sqlConnection
    If (jm_isClosed_0(l_sqlConnection) = 0) Then
        l_connectionVector = 0
        If (SqlConnectionPool__uget_connectionHashMap(this) = 0) Then
            SqlConnectionPool__uset_connectionHashMap(this, jm_createHashMap_0(SqlConnectionPool__uget_stdUtil(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_connectionVector = BasicArrayListD__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hO(l_connectionVector, l_sqlConnection)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_connectionVector = jm_get_1__hS(SqlConnectionPool__uget_connectionHashMap(this), l_url)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_connectionVector = 0) Then
                l_connectionVector = BasicArrayListD__new_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jm_add_1__hO(l_connectionVector, l_sqlConnection)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_2__hSO(SqlConnectionPool__uget_connectionHashMap(this), l_url, l_connectionVector)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGPOOL(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, SqlConnectionPool__uget_NUMBER_OF_SQL_CONNECTIONS_FOR(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, l_url)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, SqlConnectionPool__uget_IS(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_connectionVector))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(SqlConnectionPool__uget_logUtil(this), jr_concat(SqlConnectionPool__uget_NUMBER_OF_SQL_CONNECTION_VECTORS(this), jr_strOfLong(jm_size_0(SqlConnectionPool__uget_connectionHashMap(this)))), this, SqlConnectionPool__uget_METHOD_ADD(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(SqlConnectionPool__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, SqlConnectionPool__uget_METHOD_ADD(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGPOOL(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(SqlConnectionPool__uget_logUtil(this), SqlConnectionPool__uget_CONNECTION_ALLREADY_CLOSED(this), this, SqlConnectionPool__uget_METHOD_ADD(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0d640b48d784c25d "First New Connection Created: "
; jstr jls_3c3a4d59095fda9e "New Connection For "
; jstr jls_712109514c51d857 "get()"
; jstr jls_7b7e4b60a7054ff7 "First "
; jstr jls_8e5a2257d61db965 "add()"
; jstr jls_b188b7159698344a " is "
; jstr jls_b7bd2eef849e5c16 " Created"
; jstr jls_ed1bdfb81da10ce6 "Number Of Sql Connection Vectors: "
; jstr jls_f3180447e83828b2 "Number Of Sql Connections for: "
; jstr jls_f91dca1d65447ceb "Connection AllReady Closed"

