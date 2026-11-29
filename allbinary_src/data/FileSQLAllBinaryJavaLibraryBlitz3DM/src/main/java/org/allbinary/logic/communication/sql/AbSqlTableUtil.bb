; jpackage org.allbinary.logic.communication.sql
; jclass AbSqlTableUtil extends Object
; jfield AbSqlTableUtil logUtil EXTENSION END SAVING_BACKUP_PATH FILE_LABEL METHOD_RESTORE_TABLE METHOD_BACKUP_TABLE METHOD_BACKUP_FILE METHOD_GET_OUTPUT_STREAM TABLE_CREATION_SUCCESS DROPPED_SUCCESS SAVING APPENDING TABLE_LABEL BACKUP_SUCCESS ERROR_CREATING TOTAL_LABEL SECTION_LABEL DASH PORTION_RESTORED specialCharArray NEW_LINE stringUtil commonStrings commonSeps sqlStrings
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
    Local jt_0%, jt_1%
    AbSqlTableUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_EXTENSION(this, jr_str(jls_7230819c8e078d64))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_END(this, jr_str(jls_6d4107f8d6628dfe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_SAVING_BACKUP_PATH(this, jr_str(jls_871c59344d1b7bb6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_FILE_LABEL(this, jr_str(jls_beed8eead8aad0eb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_METHOD_RESTORE_TABLE(this, jr_str(jls_8905f3346ee861de))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_METHOD_BACKUP_TABLE(this, jr_str(jls_11d559e5000f0322))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_METHOD_BACKUP_FILE(this, jr_str(jls_37895b85c3f6e35a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_METHOD_GET_OUTPUT_STREAM(this, jr_str(jls_6045617a421c4db6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_TABLE_CREATION_SUCCESS(this, jr_str(jls_71c6d4c41a5d84ce))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_DROPPED_SUCCESS(this, jr_str(jls_b413acaf36a80c4a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_SAVING(this, jr_str(jls_d352e8ff2d7b9764))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_APPENDING(this, jr_str(jls_05f08c56a43734d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_TABLE_LABEL(this, jr_str(jls_852d4379b1cf6a37))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_BACKUP_SUCCESS(this, jr_str(jls_1defea7cf59c25a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_ERROR_CREATING(this, jr_str(jls_ed3e7d1a40e5ba05))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_TOTAL_LABEL(this, jr_str(jls_8ca335ed0a0b0851))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_SECTION_LABEL(this, jr_str(jls_bbefcb604b33ca95))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_DASH(this, jr_str(jls_f574aa2039805a9c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_PORTION_RESTORED(this, jr_str(jls_729342ed4eb3720c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(3)
    jr_aput(jt_0, 0, 10)
    jr_aput(jt_0, 1, 12)
    jr_aput(jt_0, 2, 13)
    AbSqlTableUtil__uset_specialCharArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTableUtil__uset_NEW_LINE(this, jr_str(jls_1d78758685e5e2f4))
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
Function AbSqlTableUtil__m_getOutputStream_2__pSS%(this%, p_backupPath%, p_tableName%)
    Local l_backupPath%, l_tableName%, l_fileName%, l_backupFilePath%, l_backupFile%, l_outputStream%
    Local jt_0%, l_e%
    l_backupPath = p_backupPath
    l_tableName = p_tableName
    Repeat
        l_fileName = jr_concat(l_tableName, AbSqlTableUtil__uget_EXTENSION(this))
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlTableUtil__uget_logUtil(this), jr_concat(AbSqlTableUtil__uget_SAVING(this), l_tableName), this, AbSqlTableUtil__uget_METHOD_GET_OUTPUT_STREAM(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_backupFilePath = AbPath__new_2(l_backupPath, l_fileName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_backupFile = AbFile__s_createAbFile_1__hO(l_backupFilePath)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_exists_0(l_backupFile) <> 0) Then
            jm_backupFile_3__hOSS(this, l_backupFilePath, l_backupPath, l_tableName)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_0(l_backupFile)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_createNewFile_0(l_backupFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outputStream = AbFileOutputStream__new_1(l_backupFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_outputStream
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlTableUtil__uget_logUtil(this), jr_str(jls_80c34030ae3a5c3c), this, AbSqlTableUtil__uget_METHOD_GET_OUTPUT_STREAM(this), l_e)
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
Function AbSqlTableUtil__m_backupFile_3__pOSS%(this%, p_path%, p_backupPath%, p_tableName%)
    Local l_path%, l_backupPath%, l_tableName%, l_calendar%, l_timeLong%, l_time%, l_stringBuffer%
    Local l_fileName%, l_backupAbPath%, l_backupFileBak%, jt_0%, l_e%
    l_path = p_path
    l_backupPath = p_backupPath
    l_tableName = p_tableName
    Repeat
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_timeLong = Long__new_1(jm_getTimeInMillis_0(l_calendar))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_time = jm_toString_0(l_timeLong)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileName = jr_concat(l_tableName, AbSqlTableUtil__uget_EXTENSION(this))
        jm_append_1__hS(l_stringBuffer, l_backupPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_backupAbPath = AbPath__new_1(jm_toString_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_SAVING_BACKUP_PATH(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toFileSystemString_0(l_backupAbPath))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_FILE_LABEL(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_fileName)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(AbSqlTableUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, AbSqlTableUtil__uget_METHOD_BACKUP_FILE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Directory__s_create_1__hO(l_backupAbPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_backupFileBak = AbFile__s_createAbFile_1__hS(jm_toFileSystemString_0(l_backupAbPath))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_createNewFile_0(l_backupFileBak)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_copy_2__hOO(FileUtil__s_getInstance_0(), l_path, l_backupAbPath)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlTableUtil__uget_logUtil(this), jgetf_EXCEPTION(AbSqlTableUtil__uget_commonStrings(this)), this, AbSqlTableUtil__uget_METHOD_BACKUP_FILE(this), l_e)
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
Function AbSqlTableUtil__m_convertNewLines_1__pS%(this%, p_value%)
    Local l_value%, l_stringBuffer%, l_index%, l_lastIndex%, l_nextLine%
    l_value = p_value
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    l_lastIndex = 0
    While (l_index < jm_length_0(l_value))
        l_index = String__m_indexOfChar_2(l_value, jr_aget(AbSqlTableUtil__uget_specialCharArray(this), 0), l_lastIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index <> ($FFFFFFFF)) Then
            l_nextLine = jm_substring_2__hII(l_value, l_lastIndex, (l_index - 1))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_nextLine)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_NEW_LINE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_lastIndex = (l_index + 1)
        Else
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_lastIndex < jm_length_0(l_value)) Then
        jm_append_1__hS(l_stringBuffer, jm_substring_2__hII(l_value, l_lastIndex, jm_length_0(l_value)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function AbSqlTableUtil__m_backupTable_1__pO%(this%, p_abSqlTable%)
    Local l_abSqlTable%, l_tableName%, l_count%, l_sqlStatement%, l_path%, l_rset%, l_rsmd%
    Local l_colNum%, l_QUERY_START%, l_stringBuffer%, l_outputStream%, l_i%, jfirst_N78376%
    Local l_value%, l_sqlStatementLine%, jt_0%, l_e%
    l_abSqlTable = p_abSqlTable
    l_tableName = jm_getTableName_0(l_abSqlTable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_count = 0
        l_sqlStatement = jr_concat(jgetf_SELECT_ALL_FROM(AbSqlTableUtil__uget_sqlStrings(this)), l_tableName)
        l_path = jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_BACKUP_PATH(PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (Directory__s_create_1__hO(AbPath__new_1(l_path)) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AbSqlTableUtil__uget_logUtil(this), jr_concat(AbSqlTableUtil__uget_ERROR_CREATING(this), l_path), this, AbSqlTableUtil__uget_METHOD_BACKUP_TABLE(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        l_rset = jm_executeSQLStatement_1__hS(l_abSqlTable, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rsmd = jm_getMetaData_0(l_rset)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_colNum = jm_getColumnCount_0(l_rsmd)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_QUERY_START = jm_toString_0(jm_append_1__hU(jm_append_1__hS(jm_append_1__hS(StringBuilder__new_0(), jgetf_INSERT_INTO(AbSqlTableUtil__uget_sqlStrings(this))), l_tableName), jgetf_VALUES(AbSqlTableUtil__uget_sqlStrings(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outputStream = jm_getOutputStream_2__hSS(this, l_path, l_tableName)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_next_0(l_rset) <> 0)
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_QUERY_START)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_i = 1
            jfirst_N78376 = 1
            Repeat
                If (Not jfirst_N78376) Then
                    l_i = (l_i + 1)
                EndIf
                jfirst_N78376 = 0
                If (Not (l_i < l_colNum)) Then
                    Exit
                EndIf
                l_value = jm_getString_1__hI(l_rset, l_i)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1(l_stringBuffer, jr_strOf(jm_convertNewLines_1__hS(this, l_value)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_SINGLE_QUOTE_COMMA_SEP(AbSqlTableUtil__uget_sqlStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_getString_1__hI(l_rset, l_colNum))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_END(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_sqlStatementLine = jm_toString_0(l_stringBuffer)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AbSqlTableUtil__uget_logUtil(this), jr_concat(AbSqlTableUtil__uget_APPENDING(this), l_sqlStatementLine), this, AbSqlTableUtil__uget_METHOD_BACKUP_TABLE(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_write_1__hU(l_outputStream, jm_getBytes_0(l_sqlStatementLine))
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_close_1__hO(StreamUtil__s_getInstance_0(), l_outputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jr_concat(jr_concat(AbSqlTableUtil__uget_TABLE_LABEL(this), l_tableName), AbSqlTableUtil__uget_BACKUP_SUCCESS(this))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlTableUtil__uget_logUtil(this), jr_str(jls_4df083182069bb88), this, AbSqlTableUtil__uget_METHOD_BACKUP_TABLE(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(jr_concat(AbSqlTableUtil__uget_TABLE_LABEL(this), l_tableName), jr_str(jls_4cb6f4c108a65e12))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlTableUtil__m_restoreTable_2__pOO%(this%, p_abSqlTable%, p_portion%)
    Local l_abSqlTable%, l_portion%, l_tableName%, l_path%, l_current%, l_backupFile%, l_bufferedLineReader%
    Local l_size%, l_section%, l_start%, l_end%, l_stringBuffer%, l_line%, jt_0%, jt_1%, l_e%
    l_abSqlTable = p_abSqlTable
    l_portion = p_portion
    l_tableName = jm_getTableName_0(l_abSqlTable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_path = jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_BACKUP_PATH(PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_current = jm_intValue_0(jm_getCurrent_0(l_portion))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_current = 0) Then
            If (Directory__s_create_1__hO(AbPath__new_1(l_path)) <> 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(AbSqlTableUtil__uget_logUtil(this), jr_concat(AbSqlTableUtil__uget_ERROR_CREATING(this), l_path), this, AbSqlTableUtil__uget_METHOD_RESTORE_TABLE(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        EndIf
        l_backupFile = AbFile__s_createAbFile_2__hSS(l_path, jr_concat(l_tableName, AbSqlTableUtil__uget_EXTENSION(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedLineReader = BufferedLineReader__new_1(l_backupFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_getSize_0(l_bufferedLineReader)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_section = (jldiv(l_size, jm_intValue_0(jm_getTotal_0(l_portion))) + 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_start = (l_section * l_current)
        l_end = (l_start + l_section)
        If (l_end > l_size) Then
            l_end = l_size
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_TOTAL_LABEL(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1(l_stringBuffer, jr_strOfLong(l_size))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_SECTION_LABEL(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1(l_stringBuffer, jr_strOfLong(l_start))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_DASH(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1(l_stringBuffer, jr_strOfLong(l_end))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlTableUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, AbSqlTableUtil__uget_METHOD_RESTORE_TABLE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_readUpToLines_1__hL(l_bufferedLineReader, l_start)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_line = jgetf_EMPTY_STRING(AbSqlTableUtil__uget_stringUtil(this))
        Repeat
            jt_0 = (jm_getCurrent_0(l_bufferedLineReader) < l_end)
            If jt_0 Then
                jt_0 = (jm_ready_0(l_bufferedLineReader) <> 0)
            EndIf
            If Not jt_0 Then Exit
            l_line = jm_readLine_0(l_bufferedLineReader)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_length_0(l_line) > 1) Then
                jm_executeSQLStatement_1__hS(l_abSqlTable, l_line)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(AbSqlTableUtil__uget_commonSeps(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_TABLE_LABEL(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_tableName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, AbSqlTableUtil__uget_PORTION_RESTORED(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlTableUtil__uget_logUtil(this), jr_str(jls_da68dbefbcc2d71d), this, AbSqlTableUtil__uget_METHOD_RESTORE_TABLE(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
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
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_05f08c56a43734d3 "Appending: "
; jstr jls_11d559e5000f0322 "backupTable()"
; jstr jls_1d78758685e5e2f4 "\n"
; jstr jls_1defea7cf59c25a9 " Backup Success"
; jstr jls_37895b85c3f6e35a "backupFile()"
; jstr jls_4cb6f4c108a65e12 " Backup Failed"
; jstr jls_4df083182069bb88 "Backup Table Failed~000ASQL Statement"
; jstr jls_6045617a421c4db6 "getOutputStream()"
; jstr jls_6d4107f8d6628dfe "')~000A"
; jstr jls_71c6d4c41a5d84ce "Table Creation Successful: "
; jstr jls_7230819c8e078d64 ".adb"
; jstr jls_729342ed4eb3720c " Portion Restored"
; jstr jls_80c34030ae3a5c3c "Create File"
; jstr jls_852d4379b1cf6a37 "Table: "
; jstr jls_871c59344d1b7bb6 "Saving Backup: Path: "
; jstr jls_8905f3346ee861de "restoreTable()"
; jstr jls_8ca335ed0a0b0851 " Total: "
; jstr jls_b413acaf36a80c4a " Dropped Successfully"
; jstr jls_bbefcb604b33ca95 " Section: "
; jstr jls_beed8eead8aad0eb " File: "
; jstr jls_d352e8ff2d7b9764 "Saving: "
; jstr jls_da68dbefbcc2d71d "Restore Table Failed~000ASQL Statement"
; jstr jls_ed3e7d1a40e5ba05 "Error Creating: "
; jstr jls_f574aa2039805a9c " - "
; jstr jls_fbf209b1d3758066 " Restoration Failed"

