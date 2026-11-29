; jpackage org.allbinary.logic.communication.sql
; jclass SqlStrings extends Object
; jfield SqlStrings CREATE_DATABASE DROP_TABLE CREATE_TABLE START SELECT FROM SELECT_ALL WHERE AND UPDATE SET SELECT_ALL_FROM DELETE LIKE_QUOTE INSERT_INTO VALUES ORDER_BY COUNT ASC DESC PRIMARY_KEY END EQUAL_QUOTE CLOSE_QUOTE EQUAL_QUOTE_NO_SPACE ESCAPE DOUBLE_ESCAPE MORE_THAN_QUOTE LESS_THAN_QUOTE SINGLE_QUOTE_COMMA_SEP ID SQL_STATEMENT_LABEL COLUMN_VALUE CREATE_RETURN FIELD_VALUE
Global SqlStrings__sinit% = 0
Global SqlStrings__sv_instance% = 0
Function SqlStrings__sget_instance%()
    SqlStrings__clinit()
    Return SqlStrings__sv_instance
    Return 0
End Function
Function SqlStrings__sset_instance%(v%)
    SqlStrings__clinit()
    SqlStrings__sv_instance = v
    Return v
    Return 0
End Function
Function SqlStrings__clinit%()
    If (SqlStrings__sinit <> 0) Then
        Return 0
    EndIf
    SqlStrings__sinit = 1
    Object__clinit()
    SqlStrings__sv_instance = SqlStrings__new_0()
    Return 0
    Return 0
End Function
Function SqlStrings__initFields%(this%)
    SqlStrings__uset_CREATE_DATABASE(this, jr_str(jls_8e0e88f434a2eace))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_DROP_TABLE(this, jr_str(jls_2cd515523915b9dc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_CREATE_TABLE(this, jr_str(jls_f587077792fd994a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_START(this, jr_str(jls_bbee82c7d7ba77f5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_SELECT(this, jr_str(jls_0d1a6ba96c1226e9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_FROM(this, jr_str(jls_4d4f8d963f7cfea4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_SELECT_ALL(this, jr_str(jls_c374e48f9b2cf503))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_WHERE(this, jr_str(jls_8aab939c6af1c414))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_AND(this, jr_str(jls_5a25c6b4001b42f3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_UPDATE(this, jr_str(jls_810a7fede5d0c72b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_SET(this, jr_str(jls_e42ec0318ab32a4a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_SELECT_ALL_FROM(this, jr_concat(SqlStrings__uget_SELECT_ALL(this), SqlStrings__uget_FROM(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_DELETE(this, jr_str(jls_32f68a60cef40fae))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_LIKE_QUOTE(this, jr_str(jls_03e333610d2b3bb9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_INSERT_INTO(this, jr_str(jls_7f9f0a1298fd30ab))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_VALUES(this, jr_str(jls_643c905b7f7a4f56))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_ORDER_BY(this, jr_str(jls_b7b6645242521e93))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_COUNT(this, jr_str(jls_046a130a37cea820))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_ASC(this, jr_str(jls_c6e421eaad140c1b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_DESC(this, jr_str(jls_65a6d757dbb571cc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_PRIMARY_KEY(this, jr_str(jls_7ed6a231b886969c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_END(this, jr_str(jls_9afe002a02e3c342))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_EQUAL_QUOTE(this, jr_str(jls_97340aac23c4cce5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_CLOSE_QUOTE(this, jgetf_QUOTE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_EQUAL_QUOTE_NO_SPACE(this, jr_str(jls_15b400f399c6b999))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_ESCAPE(this, jr_str(jls_28d397e87306b863))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_DOUBLE_ESCAPE(this, jr_str(jls_7f8137798425a7fe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_MORE_THAN_QUOTE(this, jr_str(jls_6e1c9b0236735ea7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_LESS_THAN_QUOTE(this, jr_str(jls_8f387092414a7691))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_SINGLE_QUOTE_COMMA_SEP(this, jr_str(jls_433beb9a090abf69))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_ID(this, jr_str(jls_b718adec73e04ce3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_SQL_STATEMENT_LABEL(this, jr_str(jls_37275a2e9a87cd0c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_COLUMN_VALUE(this, jr_str(jls_1bda6a8cd89f15ed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_CREATE_RETURN(this, jr_str(jls_964676a5522d4dc1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SqlStrings__uset_FIELD_VALUE(this, jr_str(jls_9626db02b41d788c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SqlStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SqlStrings__initFields(this)
    Return 0
End Function
Function SqlStrings__new_0%()
    Local this%
    SqlStrings__clinit()
    this = jnew(jcid_SqlStrings, jsize_SqlStrings)
    SqlStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SqlStrings__s_getInstance_0%()
    SqlStrings__clinit()
    Return SqlStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_03e333610d2b3bb9 " LIKE ~0022"
; jstr jls_046a130a37cea820 "COUNT("
; jstr jls_0d1a6ba96c1226e9 "SELECT "
; jstr jls_15b400f399c6b999 "=~0022"
; jstr jls_1bda6a8cd89f15ed "~000AColumn Value: "
; jstr jls_28d397e87306b863 "\"
; jstr jls_2cd515523915b9dc "DROP TABLE "
; jstr jls_32f68a60cef40fae "DELETE"
; jstr jls_37275a2e9a87cd0c "SQL Statement: "
; jstr jls_433beb9a090abf69 "','"
; jstr jls_4d4f8d963f7cfea4 " FROM "
; jstr jls_5a25c6b4001b42f3 " AND "
; jstr jls_643c905b7f7a4f56 " VALUES ('"
; jstr jls_65a6d757dbb571cc "DESC"
; jstr jls_6e1c9b0236735ea7 " > ~0022"
; jstr jls_7ed6a231b886969c "PRIMARY KEY("
; jstr jls_7f8137798425a7fe "\\"
; jstr jls_7f9f0a1298fd30ab "INSERT INTO "
; jstr jls_810a7fede5d0c72b "UPDATE "
; jstr jls_8aab939c6af1c414 " WHERE "
; jstr jls_8e0e88f434a2eace "CREATE DATABASE "
; jstr jls_8f387092414a7691 " < ~0022"
; jstr jls_9626db02b41d788c "~000AField Value: "
; jstr jls_964676a5522d4dc1 " Created Successfully"
; jstr jls_97340aac23c4cce5 " = ~0022"
; jstr jls_9afe002a02e3c342 ") )"
; jstr jls_b718adec73e04ce3 "ID"
; jstr jls_b7b6645242521e93 "ORDER BY"
; jstr jls_bbee82c7d7ba77f5 " ("
; jstr jls_c374e48f9b2cf503 "SELECT *"
; jstr jls_c6e421eaad140c1b "ASC"
; jstr jls_e42ec0318ab32a4a " SET "
; jstr jls_f587077792fd994a "CREATE TABLE "

