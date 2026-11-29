; jpackage org.allbinary.logic.communication.sql
; jclass AbSqlTableUtil extends Object
; jfield AbSqlTableUtil TABLE_LABEL stringUtil commonStrings commonSeps sqlStrings
Global AbSqlTableUtil__sinit% = 0
Global AbSqlTableUtil__sv_instance% = 0
Function AbSqlTableUtil__sget_instance%()
    AbSqlTableUtil__clinit()
    Return AbSqlTableUtil__sv_instance
    Return 0
End Function
Function AbSqlTableUtil__sset_instance%(v%)
    AbSqlTableUtil__clinit()
    AbSqlTableUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AbSqlTableUtil__clinit%()
    If (AbSqlTableUtil__sinit <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__sinit = 1
    Object__clinit()
    AbSqlTableUtil__sv_instance = AbSqlTableUtil__new_0()
    Return 0
    Return 0
End Function
Function AbSqlTableUtil__initFields%(this%)
    AbSqlTableUtil__uset_TABLE_LABEL(this, jr_str(jls_852d4379b1cf6a37))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_sqlStrings(this, SqlStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlTableUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AbSqlTableUtil__initFields(this)
    Return 0
End Function
Function AbSqlTableUtil__new_0%()
    Local this%
    AbSqlTableUtil__clinit()
    this = jnew(jcid_AbSqlTableUtil, jsize_AbSqlTableUtil)
    AbSqlTableUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbSqlTableUtil__s_getInstance_0%()
    AbSqlTableUtil__clinit()
    Return AbSqlTableUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AbSqlTableUtil__m_backupTable_1__pO%(this%, p_abSqlTable%)
    Local l_abSqlTable%, l_tableName%
    l_abSqlTable = p_abSqlTable
    l_tableName = jm_getTableName_0(l_abSqlTable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_concat(jr_concat(AbSqlTableUtil__uget_TABLE_LABEL(this), l_tableName), jr_str(jls_4cb6f4c108a65e12))
    Return 0
    Return 0
End Function
Function AbSqlTableUtil__m_restoreTable_2__pOO%(this%, p_abSqlTable%, p_portion%)
    Local l_abSqlTable%, l_portion%, l_tableName%, l_stringBuffer%
    l_abSqlTable = p_abSqlTable
    l_portion = p_portion
    l_tableName = jm_getTableName_0(l_abSqlTable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_TABLE_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_tableName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fbf209b1d3758066))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_4cb6f4c108a65e12 " Backup Failed"
; jstr jls_852d4379b1cf6a37 "Table: "
; jstr jls_fbf209b1d3758066 " Restoration Failed"

