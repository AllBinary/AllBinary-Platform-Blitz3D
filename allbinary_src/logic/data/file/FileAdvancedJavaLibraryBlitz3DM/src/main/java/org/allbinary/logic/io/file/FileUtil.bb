; jpackage org.allbinary.logic.io.file
; jclass FileUtil extends Object
; jfield FileUtil logUtil directory logConfigTypeFactory commonStrings streamUtil WRITE_LABEL DATA_LABEL WRITE_METHOD
Global FileUtil__sinit% = 0
Global FileUtil__sv_instance% = 0
Function FileUtil__sget_instance%()
    FileUtil__clinit()
    Return FileUtil__sv_instance
    Return 0
End Function
Function FileUtil__sset_instance%(v%)
    FileUtil__clinit()
    FileUtil__sv_instance = v
    Return v
    Return 0
End Function
Function FileUtil__clinit%()
    If (FileUtil__sinit <> 0) Then
        Return 0
    EndIf
    FileUtil__sinit = 1
    Object__clinit()
    FileUtil__sv_instance = FileUtil__new_0()
    Return 0
    Return 0
End Function
Function FileUtil__initFields%(this%)
    FileUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil__uset_directory(this, Directory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil__uset_logConfigTypeFactory(this, LogConfigTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil__uset_streamUtil(this, StreamUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil__uset_WRITE_LABEL(this, jr_str(jls_041bef9ae7f76533))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil__uset_DATA_LABEL(this, jr_str(jls_f34d67b7a2806e09))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil__uset_WRITE_METHOD(this, jr_str(jls_efb2a684e4afb7d5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__s_getInstance_0%()
    FileUtil__clinit()
    Return FileUtil__sget_instance()
    Return 0
    Return 0
End Function
Function FileUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUtil__initFields(this)
    Return 0
    Return 0
End Function
Function FileUtil__new_0%()
    Local this%
    FileUtil__clinit()
    this = jnew(jcid_FileUtil, jsize_FileUtil)
    FileUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileUtil__m_write_2__pOO%(this%, p_inputStream%, p_file%)
    Local l_inputStream%, l_file%, l_dataOutputStream%
    l_inputStream = p_inputStream
    l_file = p_file
    l_dataOutputStream = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_2__hOO(this, l_inputStream, l_dataOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_write_2__pOO%(this%, p_inputStream%, p_dataOutputStream%)
    Local l_inputStream%, l_dataOutputStream%, jsave_N73292%
    l_inputStream = p_inputStream
    l_dataOutputStream = p_dataOutputStream
    Repeat
        l_dataOutputStream = jm_get_3__hOOA(StreamUtil__s_getInstance_0(), l_inputStream, l_dataOutputStream, jr_newArray(16384))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(l_dataOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jsave_N73292 = jexc
    jexc = 0
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_dataOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73292
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_write_3__pOOA%(this%, p_inputStream%, p_dataOutputStream%, p_buffer%)
    Local l_inputStream%, l_dataOutputStream%, l_buffer%, jsave_N73533%
    l_inputStream = p_inputStream
    l_dataOutputStream = p_dataOutputStream
    l_buffer = p_buffer
    Repeat
        l_dataOutputStream = jm_get_3__hOOA(StreamUtil__s_getInstance_0(), l_inputStream, l_dataOutputStream, l_buffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(l_dataOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jsave_N73533 = jexc
    jexc = 0
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_dataOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73533
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_copy_2__pOO%(this%, p_dataInputStream%, p_dataOutputStream%)
    Local l_dataInputStream%, l_dataOutputStream%, jsave_N73781%
    l_dataInputStream = p_dataInputStream
    l_dataOutputStream = p_dataOutputStream
    Repeat
        l_dataOutputStream = jm_get_3__hOOA(StreamUtil__s_getInstance_0(), l_dataInputStream, l_dataOutputStream, jr_newArray(16384))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(l_dataOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jsave_N73781 = jexc
    jexc = 0
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_dataOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_dataInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73781
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_fixPath_4__pOOOS%(this%, p_file%, p_path%, p_realPath%, p_cloud%)
    Local l_file%, l_path%, l_realPath%, l_cloud%, l_beginIndex%, l_endIndex%, l_fixedPathString%
    Local l_fixedPath%, l_string%, l_outPath%
    l_file = p_file
    l_path = p_path
    l_realPath = p_realPath
    l_cloud = p_cloud
    l_beginIndex = (jm_indexOf_1__hS(jm_getPath_0(l_file), l_cloud) + jm_length_0(l_cloud))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_endIndex = jm_indexOf_1__hS(jm_getPath_0(l_file), jm_getName_0(l_file))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fixedPathString = jr_concat(jm_toFileSystemString_0(l_realPath), jm_substring_2__hII(jm_getPath_0(l_file), l_beginIndex, l_endIndex))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fixedPath = AbPath__new_2(l_fixedPathString, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_create_1__hO(FileUtil__uget_directory(this), l_fixedPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_string = jm_toFileSystemString_0(l_fixedPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
        jm_putF_3__hSOS(FileUtil__uget_logUtil(this), l_string, this, jr_str(jls_9578dd1fbefaa80c))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_outPath = AbPath__new_2(l_string, jm_getName_0(l_file))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_outPath
    Return 0
    Return 0
End Function
Function FileUtil__m_copyToCloud_4__pOOOS%(this%, p_file%, p_path%, p_realPath%, p_cloud%)
    Local l_file%, l_path%, l_realPath%, l_cloud%
    l_file = p_file
    l_path = p_path
    l_realPath = p_realPath
    l_cloud = p_cloud
    jm_copyToCloud_6__hOOOSZZ(this, l_file, l_path, l_realPath, l_cloud, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_copyToCloud_6__pOOOSZZ%(this%, p_file%, p_path%, p_realPath%, p_cloud%, p_overwriteNewer%, p_overwriteAll%)
    Local l_file%, l_path%, l_realPath%, l_cloud%, l_overwriteNewer%, l_overwriteAll%, l_outPath%
    Local l_outFile%, l_stringBuffer%, l_dataOutputStream%, l_fileInputStream%, jt_0%, l_e%
    l_file = p_file
    l_path = p_path
    l_realPath = p_realPath
    l_cloud = p_cloud
    l_overwriteNewer = p_overwriteNewer
    l_overwriteAll = p_overwriteAll
    Repeat
        l_outPath = jm_fixPath_4__hOOOS(this, l_file, l_path, l_realPath, l_cloud)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outFile = AbFile__s_createAbFileFromAbPath_1__hO(l_outPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_copyPrepare_4__hOOZZ(this, l_file, l_outFile, l_overwriteNewer, l_overwriteAll) = 0) Then
            Return 0
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_078c20a6880d52bc))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_outFile))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_58084e89fa35bc39))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_file))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_5bdfeab44952b71e))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_93c05aa35c7f47fd))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        l_dataOutputStream = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), l_outFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileInputStream = AbFileLocalInputStream__new_1(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_copy_2__hOO(this, l_fileInputStream, l_dataOutputStream)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILEERROR(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_84b0df7731f5685a))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_file))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bdfeab44952b71e))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_93c05aa35c7f47fd), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_copyToCloud_2__pOO%(this%, p_file%, p_outFile%)
    Local l_file%, l_outFile%
    l_file = p_file
    l_outFile = p_outFile
    jm_copyToCloud_4__hOOZZ(this, l_file, l_outFile, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_copyToCloud_4__pOOZZ%(this%, p_file%, p_outFile%, p_overwriteNewer%, p_overwriteAll%)
    Local l_file%, l_outFile%, l_overwriteNewer%, l_overwriteAll%, l_stringBuffer%, l_dataOutputStream%
    Local l_fileInputStream%, jt_0%, l_e%
    l_file = p_file
    l_outFile = p_outFile
    l_overwriteNewer = p_overwriteNewer
    l_overwriteAll = p_overwriteAll
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_copyPrepare_4__hOOZZ(this, l_file, l_outFile, l_overwriteNewer, l_overwriteAll) = 0) Then
            Return 0
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_078c20a6880d52bc))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_outFile))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_58084e89fa35bc39))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_file))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_5bdfeab44952b71e))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_93c05aa35c7f47fd))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        l_dataOutputStream = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), l_outFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileInputStream = AbFileLocalInputStream__new_1(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_copy_2__hOO(this, l_fileInputStream, l_dataOutputStream)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILEERROR(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_84b0df7731f5685a))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_file))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bdfeab44952b71e))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_93c05aa35c7f47fd), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_copyPrepare_4__pOOZZ%(this%, p_fromFile%, p_toFile%, p_overwriteNewer%, p_overwriteAll%)
    Local l_fromFile%, l_toFile%, l_overwriteNewer%, l_overwriteAll%, l_stringBuffer%
    l_fromFile = p_fromFile
    l_toFile = p_toFile
    l_overwriteNewer = p_overwriteNewer
    l_overwriteAll = p_overwriteAll
    If (jm_exists_0(l_toFile) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_overwriteAll <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_dd9b6b4e7cfbe010))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_toFile))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_f9807a249af1626f))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jm_delete_0(l_toFile)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_createNewFile_0(l_toFile)
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf ((jm_lastModified_0(l_toFile) < jm_lastModified_0(l_fromFile)) And (l_overwriteNewer <> 0)) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c6b4b3e23c9f686c))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendlong_1__hL(l_stringBuffer, (jm_lastModified_0(l_fromFile) - jm_lastModified_0(l_toFile)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_cdc53815834916e3))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_bb9377a58cf477f5))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_toFile))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_f9807a249af1626f))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jm_delete_0(l_toFile)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_createNewFile_0(l_toFile)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_fa673d59fd5dca02))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                If (l_overwriteNewer <> 0) Then
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_87f133dee51bf53d))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                Else
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_c5b51c30de503935))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_COLON_SEP(CommonLabels__s_getInstance_0()))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_toFile))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_f9807a249af1626f))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    Else
        jm_createNewFile_0(l_toFile)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function FileUtil__m_copyFile_2__pOO%(this%, p_fromFile%, p_toFile%)
    Local l_fromFile%, l_toFile%
    l_fromFile = p_fromFile
    l_toFile = p_toFile
    jm_copyFile_4__hOOZZ(this, l_fromFile, l_toFile, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_copyFile_4__pOOZZ%(this%, p_fromFile%, p_toFile%, p_overwriteNewer%, p_overwriteAll%)
    Local l_fromFile%, l_toFile%, l_overwriteNewer%, l_overwriteAll%, l_stringBuffer%, l_dataOutputStream%
    Local l_fileInputStream%, jt_0%, l_e%
    l_fromFile = p_fromFile
    l_toFile = p_toFile
    l_overwriteNewer = p_overwriteNewer
    l_overwriteAll = p_overwriteAll
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_3233e425330905f6))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendlong_1__hI(l_stringBuffer, jm_length_0(l_fromFile))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_b4fccd1fce182de3))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_fromFile))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_toFile))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_f9807a249af1626f))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_copyPrepare_4__hOOZZ(this, l_fromFile, l_toFile, l_overwriteNewer, l_overwriteAll) = 0) Then
            Return 0
        EndIf
        l_dataOutputStream = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), l_toFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileInputStream = AbFileInputStream__s_createFromAbFile_1__hO(l_fromFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_copy_2__hOO(this, l_fileInputStream, l_dataOutputStream)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILEERROR(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c8bbb65b7462b77c))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_fromFile))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_toFile))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_f9807a249af1626f), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__s_getNewDirectory_1__pO%(p_fromFile%)
    Local l_fromFile%, l_newDirectory%, l_separatorChar%, l_lastIndex%
    FileUtil__clinit()
    l_fromFile = p_fromFile
    l_newDirectory = jm_getPath_0(l_fromFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_separatorChar = jgetf_PATH_START(FilePathData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isType_1__hS(AbIOSystem__s_getInstance_0(), jr_str(jls_37feedb97fdfb733)) <> 0) Then
        l_separatorChar = jgetf_SEPARATOR(AbPathData__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_lastIndex = jm_lastIndexOf_1__hS(l_newDirectory, l_separatorChar)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_lastIndex >= jm_length_0(l_newDirectory)) Then
        l_newDirectory = jm_substring_2__hII(l_newDirectory, 0, (jm_length_0(l_newDirectory) - 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_lastIndex = jm_lastIndexOf_1__hS(l_newDirectory, l_separatorChar)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_substring_2__hII(l_newDirectory, l_lastIndex, jm_length_0(l_newDirectory))
    Return 0
    Return 0
End Function
Function FileUtil__m_copyDirectoryPortion_6__pOOZZII%(this%, p_fromDirectoryAbPath%, p_toDirectoryAbPath%, p_overwriteNewer%, p_overwriteAll%, p_current%, p_total%)
    Local l_fromDirectoryAbPath%, l_toDirectoryAbPath%, l_overwriteNewer%, l_overwriteAll%, l_current%
    Local l_total%, l_file%, l_fileList%, l_size%, l_stringBuffer%, l_portion%, l_start%, l_end%
    Local l_nextFile%, l_index%, jfirst_N80906%, l_path%, l_beginIndex%, l_newPath%, l_toFile%
    l_fromDirectoryAbPath = p_fromDirectoryAbPath
    l_toDirectoryAbPath = p_toDirectoryAbPath
    l_overwriteNewer = p_overwriteNewer
    l_overwriteAll = p_overwriteAll
    l_current = p_current
    l_total = p_total
    l_file = AbFile__s_createAbFileFromAbPath_1__hO(l_fromDirectoryAbPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDirectory_0(l_file) = 0) Then
        jthrow(Exception__new_1(jr_concat(jr_str(jls_a936f7e68c93b145), jm_getPath_0(l_file))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_fileList = jm_search_2__hOZ(FileUtil__uget_directory(this), l_file, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_fileList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2edd541db8cdb84a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_file))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8ca335ed0a0b0851))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_portion = (jidiv(l_size, l_total) + 1)
    l_start = (l_portion * l_current)
    l_end = (l_start + l_portion)
    If (l_end > l_size) Then
        l_end = l_size
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_bbefcb604b33ca95))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_start)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f574aa2039805a9c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_end)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
        jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_87191f219ec6d7b3))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_nextFile = 0
    l_index = l_start
    jfirst_N80906 = 1
    Repeat
        If (Not jfirst_N80906) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N80906 = 0
        If (Not (l_index < l_end)) Then
            Exit
        EndIf
        l_nextFile = jm_get_1__hI(l_fileList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDirectory_0(l_nextFile) <> 0) Then
        Else
            l_path = jm_getPath_0(AbPath__new_2(jm_getPath_0(l_nextFile), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_beginIndex = jm_length_0(jm_getPath_0(l_fromDirectoryAbPath))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_indexOf_1__hS(l_path, URLGLOBALS__s_getWebappPath_0()) < 0) Then
                l_beginIndex = (l_beginIndex - jm_length_0(jm_getPath_0(AbPath__new_2(URLGLOBALS__s_getWebappPath_0(), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_newPath = jr_concat(jm_toFileSystemString_0(l_toDirectoryAbPath), jm_substring_1__hI(l_path, l_beginIndex))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_toFile = AbFile__s_createAbFileFromAbPath_1__hO(AbPath__new_2(l_newPath, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_copyFile_4__hOOZZ(this, l_nextFile, l_toFile, l_overwriteNewer, l_overwriteAll)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_copyDirectory_2__pOO%(this%, p_fromFile%, p_to%)
    Local l_fromFile%, l_to%, l_stringBuffer%, l_newDirectory%, l_newDirectoryAbPath%, l_fileArray%
    Local l_size%, l_file%, l_index%, jfirst_N82824%, jt_0%, l_e%
    l_fromFile = p_fromFile
    l_to = p_to
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_88f1cf6229b3266c))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_fromFile))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_to))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_6a0d0a4750759a57))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_newDirectory = FileUtil__s_getNewDirectory_1__hO(l_fromFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newDirectoryAbPath = AbPath__new_2(jr_concat(jr_concat(jm_getPath_0(l_to), jgetf_SEPARATOR(AbPathData__s_getInstance_0())), l_newDirectory), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_create_1__hO(FileUtil__uget_directory(this), l_newDirectoryAbPath) = 0) Then
            jthrow(Exception__new_1(jr_concat(jr_str(jls_6363814d784bc652), jr_strOf(l_newDirectoryAbPath))))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_fileArray = FileWrapperUtil__s_wrapFiles_1__hU(jm_listFiles_0(l_fromFile))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_fileArray)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_3233e425330905f6))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, l_size)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_71441094ecfdb346))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_fromFile))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_to))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_6a0d0a4750759a57))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_file = 0
        l_index = 0
        jfirst_N82824 = 1
        Repeat
            If (Not jfirst_N82824) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N82824 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_file = jr_aget(l_fileArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isFile_0(l_file) <> 0) Then
                jm_copyFile_2__hOU(this, l_file, AbFile__s_createAbFilePathAndName_2__hSS(jm_toString_0(l_newDirectoryAbPath), jm_getName_0(l_file)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_isDirectory_0(l_file) <> 0) Then
                jm_copyDirectory_2__hOU(this, l_file, AbFile__s_createAbFileFromAbPath_1__hO(l_newDirectoryAbPath))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_str(jls_5826bc3268c49705)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILEERROR(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f83df69e1dbd1712))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_fromFile))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_to))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), jr_str(jls_6a0d0a4750759a57), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_copy_2__pOO%(this%, p_fromAbPath%, p_to%)
    Local l_fromAbPath%, l_to%, l_COPY%, l_stringBuffer%, l_fromLocationFile%, l_toLocationFile%
    Local l_file%, jt_0%, l_fileArray%, l_index%, jfirst_N84714%, l_aFile%, jt_1%, l_e%
    l_fromAbPath = p_fromAbPath
    l_to = p_to
    l_COPY = jr_str(jls_12cba3ee81cf4a79)
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_789db3a40b9bd4ea))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_fromAbPath))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_to))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), l_COPY)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_fromAbPath = 0) Then
            jthrow(Exception__new_1(jr_str(jls_5153c560905549a2)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_to = 0) Then
            jthrow(Exception__new_1(jr_str(jls_04a7c4f74d882e46)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_fromLocationFile = AbFile__s_createAbFileFromAbPath_1__hO(l_fromAbPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_toLocationFile = AbFile__s_createAbFileFromAbPath_1__hO(l_to)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFile_0(l_fromLocationFile) <> 0) Then
            If (jm_isDirectory_0(l_toLocationFile) <> 0) Then
                l_file = AbFile__s_createAbFileWithChild_2__hOS(l_toLocationFile, jm_getName_0(l_fromLocationFile))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_copyFile_2__hOO(this, l_fromLocationFile, l_file)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                    l_stringBuffer = StringMaker__new_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_0bfb854112c4af5b))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_fromLocationFile))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_2f2dcc8d6aeba326))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_fromLocationFile))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_toLocationFile))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), l_COPY)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Else
                jm_copyFile_2__hOO(this, l_fromLocationFile, l_toLocationFile)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                    l_stringBuffer = StringMaker__new_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_29b75a0d93c2e054))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_2f2dcc8d6aeba326))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_fromLocationFile))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_toLocationFile))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), l_COPY)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        Else
            jt_0 = (jm_isDirectory_0(l_fromLocationFile) <> 0)
            If jt_0 Then
                jt_0 = (jm_isDirectory_0(l_toLocationFile) <> 0)
            EndIf
            If jt_0 Then
                If (jm_charAt_1__hI(jm_toFileSystemString_0(l_fromAbPath), (jm_length_0(jm_toFileSystemString_0(l_fromAbPath)) - 1)) = File__sget_separatorChar()) Then
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                        jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jr_str(jls_775ec8f000e14a68), FileUtil__s_getInstance_0(), l_COPY)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    l_fileArray = FileWrapperUtil__s_wrapFiles_1__hU(jm_listFiles_0(l_fromLocationFile))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_index = 0
                    jfirst_N84714 = 1
                    Repeat
                        If (Not jfirst_N84714) Then
                            l_index = (l_index + 1)
                        EndIf
                        jfirst_N84714 = 0
                        If (Not (l_index < jr_alen(l_fileArray))) Then
                            Exit
                        EndIf
                        l_file = jr_aget(l_fileArray, l_index)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_isFile_0(l_file) <> 0) Then
                            l_aFile = AbFile__s_createAbFileWithChild_2__hOS(l_toLocationFile, jm_getName_0(l_file))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_copyFile_2__hOO(this, l_file, l_aFile)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        ElseIf (jm_isDirectory_0(l_file) <> 0) Then
                            jm_copyDirectory_2__hOO(this, l_file, l_toLocationFile)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        Else
                            jthrow(Exception__new_1(jr_str(jls_5826bc3268c49705)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                    Forever
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                        jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jr_str(jls_3f09f1cb67b0b67a), FileUtil__s_getInstance_0(), l_COPY)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                Else
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                        jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jr_str(jls_8523226ddf02cbec), FileUtil__s_getInstance_0(), l_COPY)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    jm_copyDirectory_2__hOO(this, l_fromLocationFile, l_toLocationFile)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILE(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
                        jm_putF_3__hSOS(FileUtil__uget_logUtil(this), jr_str(jls_5b189e562ed7fd81), FileUtil__s_getInstance_0(), l_COPY)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FILEERROR(FileUtil__uget_logConfigTypeFactory(this))) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_760cadf00840cb06))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_fromAbPath))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5bae7780a31bb89f))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_to))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(FileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), FileUtil__s_getInstance_0(), l_COPY, l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_shouldSkip_2__pOA%(this%, p_file%, p_skipFiles%)
    Local l_file%, l_skipFiles%, l_size%, l_skipFile%, l_index%, jfirst_N86563%
    l_file = p_file
    l_skipFiles = p_skipFiles
    l_size = jr_alen(l_skipFiles)
    l_skipFile = 0
    l_index = 0
    jfirst_N86563 = 1
    Repeat
        If (Not jfirst_N86563) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N86563 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_skipFile = jr_aget(l_skipFiles, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getPath_0(l_file), l_skipFile) = 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function FileUtil__m_write_2__pSS%(this%, p_filePath%, p_string%)
    Local l_filePath%, l_string%, l_dataOutputStream%, l_fileInputStreamFactory%, l_fileOutputStream%
    Local jsave_N86975%
    l_filePath = p_filePath
    l_string = p_string
    l_dataOutputStream = 0
    Repeat
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), FileUtil__uget_WRITE_LABEL(this)), l_filePath), FileUtil__uget_DATA_LABEL(this)), l_string)), this, FileUtil__uget_WRITE_METHOD(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileInputStreamFactory = FileStreamFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileOutputStream = jm_getFileOutputStreamInstance_2__hSS(l_fileInputStreamFactory, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), l_filePath)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dataOutputStream = AbDataOutputStream__new_1(l_fileOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_write_3__hUII(l_dataOutputStream, jm_getBytes_0(l_string), 0, jm_length_0(l_string))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(l_dataOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jsave_N86975 = jexc
    jexc = 0
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_dataOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N86975
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUtil__m_loadFileAsList_3__pOIA%(this%, p_file%, p_max%, p_byteArray1%)
    Local l_file%, l_max%, l_byteArray1%
    l_file = p_file
    l_max = p_max
    l_byteArray1 = p_byteArray1
    Return jm_loadFileAsList_3__hOIA(FileUtil2__s_getInstance_0(), l_file, l_max, l_byteArray1)
    Return 0
    Return 0
End Function
; jstr jls_041bef9ae7f76533 "Write file: "
; jstr jls_04a7c4f74d882e46 "Cannot Copy To A Null Location"
; jstr jls_078c20a6880d52bc "Out File: "
; jstr jls_0bfb854112c4af5b "Copied file="
; jstr jls_12cba3ee81cf4a79 "copy"
; jstr jls_29b75a0d93c2e054 "Copied file with new name "
; jstr jls_2edd541db8cdb84a "Searched: "
; jstr jls_2f2dcc8d6aeba326 " from: "
; jstr jls_3233e425330905f6 "Copying "
; jstr jls_37feedb97fdfb733 "com.vobject.appengine.java.io"
; jstr jls_3f09f1cb67b0b67a "Copied subdirectories"
; jstr jls_5153c560905549a2 "Cannot Copy From A Null Location"
; jstr jls_58084e89fa35bc39 " In File: "
; jstr jls_5826bc3268c49705 "File Copy Error"
; jstr jls_5b189e562ed7fd81 "Copied directory"
; jstr jls_5bae7780a31bb89f " to: "
; jstr jls_5bdfeab44952b71e " to cloud."
; jstr jls_6363814d784bc652 "Failed to create directory: "
; jstr jls_6a0d0a4750759a57 "copyDirectory"
; jstr jls_71441094ecfdb346 " files from: "
; jstr jls_760cadf00840cb06 "Error Copying fromAbPath: "
; jstr jls_775ec8f000e14a68 "Copying subdirectories"
; jstr jls_789db3a40b9bd4ea "Copying AbPaths from: "
; jstr jls_84b0df7731f5685a "Error Copying File File: "
; jstr jls_8523226ddf02cbec "Copyinhg directory"
; jstr jls_87191f219ec6d7b3 "copySomeFilesToDirectory()"
; jstr jls_87f133dee51bf53d " And Is Not Older"
; jstr jls_88f1cf6229b3266c "Copying Directory from: "
; jstr jls_8ca335ed0a0b0851 " Total: "
; jstr jls_93c05aa35c7f47fd "copyToCloud"
; jstr jls_9578dd1fbefaa80c "fixPath"
; jstr jls_a936f7e68c93b145 "Not a directory: "
; jstr jls_b4fccd1fce182de3 " bytes from File: "
; jstr jls_bb9377a58cf477f5 "Copying File: "
; jstr jls_bbefcb604b33ca95 " Section: "
; jstr jls_c5b51c30de503935 " And Not A In Overwrite Mode"
; jstr jls_c6b4b3e23c9f686c "Newer by: "
; jstr jls_c8bbb65b7462b77c "Error Copying File fromFile: "
; jstr jls_cdc53815834916e3 "ms "
; jstr jls_dd9b6b4e7cfbe010 "Overwriting File: "
; jstr jls_efb2a684e4afb7d5 "write"
; jstr jls_f34d67b7a2806e09 " data: "
; jstr jls_f574aa2039805a9c " - "
; jstr jls_f83df69e1dbd1712 "Error Copying Directory fromFile: "
; jstr jls_f9807a249af1626f "copyFile"
; jstr jls_fa673d59fd5dca02 "File Already Exists"

