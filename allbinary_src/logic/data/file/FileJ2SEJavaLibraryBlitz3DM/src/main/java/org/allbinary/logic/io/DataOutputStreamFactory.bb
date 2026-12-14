; jpackage org.allbinary.logic.io
; jclass DataOutputStreamFactory extends Object
Global DataOutputStreamFactory__sinit% = 0
Global DataOutputStreamFactory__sv_instance% = 0
Function DataOutputStreamFactory__sget_instance%()
    DataOutputStreamFactory__clinit()
    Return DataOutputStreamFactory__sv_instance
    Return 0
End Function
Function DataOutputStreamFactory__sset_instance%(v%)
    DataOutputStreamFactory__clinit()
    DataOutputStreamFactory__sv_instance = v
    Return v
    Return 0
End Function
Function DataOutputStreamFactory__clinit%()
    If (DataOutputStreamFactory__sinit <> 0) Then
        Return 0
    EndIf
    DataOutputStreamFactory__sinit = 1
    Object__clinit()
    DataOutputStreamFactory__sv_instance = DataOutputStreamFactory__new_0()
    Return 0
    Return 0
End Function
Function DataOutputStreamFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function DataOutputStreamFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DataOutputStreamFactory__initFields(this)
    Return 0
End Function
Function DataOutputStreamFactory__new_0%()
    Local this%
    DataOutputStreamFactory__clinit()
    this = jnew(jcid_DataOutputStreamFactory, jsize_DataOutputStreamFactory)
    DataOutputStreamFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DataOutputStreamFactory__s_getInstance_0%()
    DataOutputStreamFactory__clinit()
    Return DataOutputStreamFactory__sget_instance()
    Return 0
    Return 0
End Function
Function DataOutputStreamFactory__m_getInstanceForAbFile_1__pO%(this%, p_file%)
    Local l_file%, l_idFileOutputStream%, l_idOutData%
    l_file = p_file
    l_idFileOutputStream = AbFileOutputStream__s_createFromAbFile_1__hO__xAbFile(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_idOutData = AbDataOutputStream__new_1(l_idFileOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_idOutData
    Return 0
    Return 0
End Function
Function DataOutputStreamFactory__m_getInstance_2__pSS%(this%, p_filePath%, p_fileName%)
    Local l_filePath%, l_fileName%, l_fileStreamFactory%, l_fileOutputStream%, l_idOutData%
    l_filePath = p_filePath
    l_fileName = p_fileName
    l_fileStreamFactory = FileStreamFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileOutputStream = jm_getFileOutputStreamInstance_2__hSS(l_fileStreamFactory, l_filePath, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_idOutData = AbDataOutputStream__new_1(l_fileOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_idOutData
    Return 0
    Return 0
End Function

