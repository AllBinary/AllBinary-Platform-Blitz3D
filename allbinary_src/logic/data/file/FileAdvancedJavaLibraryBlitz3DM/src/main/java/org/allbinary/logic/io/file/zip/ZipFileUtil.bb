; jpackage org.allbinary.logic.io.file.zip
; jclass ZipFileUtil extends Object
; jfield ZipFileUtil logUtil commonStrings
Global ZipFileUtil__sinit% = 0
Global ZipFileUtil__sv_instance% = 0
Function ZipFileUtil__sget_instance%()
    ZipFileUtil__clinit()
    Return ZipFileUtil__sv_instance
    Return 0
End Function
Function ZipFileUtil__sset_instance%(v%)
    ZipFileUtil__clinit()
    ZipFileUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ZipFileUtil__clinit%()
    If (ZipFileUtil__sinit <> 0) Then
        Return 0
    EndIf
    ZipFileUtil__sinit = 1
    Object__clinit()
    ZipFileUtil__sv_instance = ZipFileUtil__new_0()
    Return 0
    Return 0
End Function
Function ZipFileUtil__initFields%(this%)
    ZipFileUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ZipFileUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ZipFileUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ZipFileUtil__initFields(this)
    Return 0
End Function
Function ZipFileUtil__new_0%()
    Local this%
    ZipFileUtil__clinit()
    this = jnew(jcid_ZipFileUtil, jsize_ZipFileUtil)
    ZipFileUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ZipFileUtil__s_getInstance_0%()
    ZipFileUtil__clinit()
    Return ZipFileUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ZipFileUtil__m_create_2__pSO%(this%, p_outFilename%, p_fileBasicArrayList%)
    Local l_outFilename%, l_fileBasicArrayList%, l_zipFile%, l_outputStream%, l_streamUtil%
    Local l_stringBuffer%, l_byteArray%, l_fileInputStream%, l_size%, l_current%, l_i%, jfirst_N72468%
    Local l_file%, jt_0%, l_e%, jt_1%
    l_outFilename = p_outFilename
    l_fileBasicArrayList = p_fileBasicArrayList
    Repeat
        l_zipFile = AbFile__s_createAbFile_1__hS(l_outFilename)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_exists_0(l_zipFile) <> 0) Then
            jm_delete_0(l_zipFile)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_createNewFile_0(l_zipFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outputStream = ZipOutputStream__new_1(AbFileOutputStream__s_createFromAbFile_1__hO(l_zipFile))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streamUtil = StreamUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_byteArray = jr_newArray(16384)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileInputStream = 0
        l_size = jm_size_0(l_fileBasicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_current = 0
        l_i = 0
        jfirst_N72468 = 1
        Repeat
            If (Not jfirst_N72468) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N72468 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            l_file = jm_get_1__hI(l_fileBasicArrayList, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isDirectory_0(l_file) <> 0) Then
            ElseIf (jm_isFile_0(l_file) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendint_1__hI(l_stringBuffer, l_current)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_171678acebe693a2))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_file))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(ZipFileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_21140cdbfc5adac0))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Repeat
                    l_fileInputStream = AbFileInputStream__s_createFromAbFile_1__hO(l_file)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putNextEntry_1__hO(l_outputStream, ZipEntry__new_1(jm_getPath_0(l_file)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_get_3__hOOA(l_streamUtil, l_fileInputStream, l_outputStream, l_byteArray)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_closeEntry_0(l_outputStream)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_close_1__hO(l_streamUtil, l_fileInputStream)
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
                    jm_putF_3__hSOS(ZipFileUtil__uget_logUtil(this), jr_concat(jr_str(jls_2626925ce57c25e2), jm_getPath_0(l_file)), this, jr_str(jls_21140cdbfc5adac0))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_current = (l_current + 1)
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_close_1__hO(l_streamUtil, l_outputStream)
        If (jexc <> 0) Then
            Exit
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
        jm_put_4__hSOSU(ZipFileUtil__uget_logUtil(this), jgetf_EXCEPTION(ZipFileUtil__uget_commonStrings(this)), this, jr_str(jls_76ea0bebb3c22822), l_e)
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
Function ZipFileUtil__m_unzip_3__pSOS%(this%, p_path%, p_zipFile%, p_fileName%)
    Local l_path%, l_zipFile%, l_fileName%, l_buffer%, l_inputStream%, l_zipEntry%, l_stringBuffer%
    Local l_fileUtil%, l_entryName%, l_entryFile%, l_dataOutputStream%, jsave_N73424%
    l_path = p_path
    l_zipFile = p_zipFile
    l_fileName = p_fileName
    l_buffer = jr_newArray(16384)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputStream = 0
    Repeat
        l_inputStream = ZipInputStream__new_1(AbFileInputStream__s_createFromAbFile_1__hO(l_zipFile))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_zipEntry = 0
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileUtil = FileUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Repeat
            l_zipEntry = jm_getNextEntry_0(l_inputStream)
            If Not ((l_zipEntry) <> 0) Then Exit
            l_entryName = jm_getName_0(l_zipEntry)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isDirectory_0(l_zipEntry) <> 0) Then
            Else
                l_entryFile = AbFile__s_createAbFile_1__hS(jr_concat(l_path, l_entryName))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_33ab2de85bfe19d4))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_entryName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_5d4fca70b39428ff))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendboolean_1__hZ(l_stringBuffer, jm_isFile_0(l_entryFile))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_e5ee35901430ca08))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendboolean_1__hZ(l_stringBuffer, jm_isDirectory_0(l_entryFile))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_263c72bfbf107e8a))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getParent_0(l_entryFile))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(ZipFileUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_0a342b59ecdcede0))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_dataOutputStream = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), l_entryFile)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_write_3__hOOA(l_fileUtil, l_inputStream, l_dataOutputStream, l_buffer)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_closeEntry_0(l_inputStream)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jsave_N73424 = jexc
    jexc = 0
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73424
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0a342b59ecdcede0 "unzip"
; jstr jls_171678acebe693a2 " Creating Zip File Entry: "
; jstr jls_21140cdbfc5adac0 "create()"
; jstr jls_2626925ce57c25e2 "Skipping File (Probably Local): "
; jstr jls_263c72bfbf107e8a " getParent: "
; jstr jls_33ab2de85bfe19d4 "ZipEntry Name: "
; jstr jls_5d4fca70b39428ff " isFile: "
; jstr jls_76ea0bebb3c22822 "create"
; jstr jls_e5ee35901430ca08 " isDirectory: "

