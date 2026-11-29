; jpackage org.apache.commons.fileupload
; jclass FileItemUtil extends Object
; jfield FileItemUtil logUtil DEFAULT_CHARSET
Global FileItemUtil__sinit% = 0
Global FileItemUtil__sv_instance% = 0
Function FileItemUtil__sget_instance%()
    FileItemUtil__clinit()
    Return FileItemUtil__sv_instance
    Return 0
End Function
Function FileItemUtil__sset_instance%(v%)
    FileItemUtil__clinit()
    FileItemUtil__sv_instance = v
    Return v
    Return 0
End Function
Function FileItemUtil__clinit%()
    If (FileItemUtil__sinit <> 0) Then
        Return 0
    EndIf
    FileItemUtil__sinit = 1
    Object__clinit()
    FileItemUtil__sv_instance = FileItemUtil__new_0()
    Return 0
    Return 0
End Function
Function FileItemUtil__initFields%(this%)
    FileItemUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileItemUtil__uset_DEFAULT_CHARSET(this, jr_str(jls_0e4bb4efc30ec129))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileItemUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FileItemUtil__initFields(this)
    Return 0
End Function
Function FileItemUtil__new_0%()
    Local this%
    FileItemUtil__clinit()
    this = jnew(jcid_FileItemUtil, jsize_FileItemUtil)
    FileItemUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileItemUtil__s_getInstance_0%()
    FileItemUtil__clinit()
    Return FileItemUtil__sget_instance()
    Return 0
    Return 0
End Function
Function FileItemUtil__m_getString_1__pA%(this%, p_byteArray%)
    Local l_byteArray%
    l_byteArray = p_byteArray
    Return jr_newString1(l_byteArray)
    Return 0
    Return 0
End Function
Function FileItemUtil__m_getString_1__pO%(this%, p_fileItem%)
    Local l_fileItem%
    l_fileItem = p_fileItem
    Return jr_newString1(jm_getBytes_1__hO(this, l_fileItem))
    Return 0
    Return 0
End Function
Function FileItemUtil__m_getBytes_1__pO%(this%, p_fileItem%)
    Local l_fileItem%, l_streamUtil%, l_inputStream%, l_outputStream%, l_stringBuffer%, jsave_N70239%
    l_fileItem = p_fileItem
    l_streamUtil = StreamUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputStream = 0
    l_outputStream = 0
    Repeat
        l_inputStream = jm_openStream_0(l_fileItem)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFormField_0(l_fileItem) <> 0) Then
            jm_putF_3__hSOS(FileItemUtil__uget_logUtil(this), jr_concat(jr_str(jls_c06ad053df665562), jr_strOf(jm_getFieldName_0(l_fileItem))), this, jr_str(jls_073d3eabcd3870d3))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c0262f4b429cbbb4))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_getFieldName_0(l_fileItem))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c2ed064c440b1641))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getName_0(l_fileItem))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(FileItemUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_073d3eabcd3870d3))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_outputStream = jm_get_3__hOOA(l_streamUtil, l_inputStream, l_outputStream, jr_newArray(16384))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toByteArray_0(l_outputStream)
        Exit
    Forever
    jsave_N70239 = jexc
    jexc = 0
    jm_close_1__hO(l_streamUtil, l_outputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_1__hO(l_streamUtil, l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N70239
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileItemUtil__m_write_2__pOO%(this%, p_fileItem%, p_file%)
    Local l_fileItem%, l_file%
    l_fileItem = p_fileItem
    l_file = p_file
    jm_write_1__hU(l_fileItem, AbFileNativeUtil__s_get_1__hO(l_file))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_073d3eabcd3870d3 "write()"
; jstr jls_0e4bb4efc30ec129 "ISO-8859-1"
; jstr jls_c0262f4b429cbbb4 "Uploaded File FieldName: "
; jstr jls_c06ad053df665562 "FileItemStream FieldName: "
; jstr jls_c2ed064c440b1641 " name = "

