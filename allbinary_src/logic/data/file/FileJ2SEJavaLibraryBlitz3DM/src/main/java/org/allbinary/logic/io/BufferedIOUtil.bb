; jpackage org.allbinary.logic.io
; jclass BufferedIOUtil extends Object
Global BufferedIOUtil__sinit% = 0
Function BufferedIOUtil__clinit%()
    If (BufferedIOUtil__sinit <> 0) Then
        Return 0
    EndIf
    BufferedIOUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BufferedIOUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function BufferedIOUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BufferedIOUtil__initFields(this)
    Return 0
End Function
Function BufferedIOUtil__new_0%()
    Local this%
    BufferedIOUtil__clinit()
    this = jnew(jcid_BufferedIOUtil, jsize_BufferedIOUtil)
    BufferedIOUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedIOUtil__s_copy_2__pOO%(p_backupFile%, p_backupFileBak%)
    Local l_backupFile%, l_backupFileBak%, l_line%, l_tmpOut%, l_tmpIn%
    BufferedIOUtil__clinit()
    l_backupFile = p_backupFile
    l_backupFileBak = p_backupFileBak
    l_line = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tmpOut = BufferedWriter__new_1(FileWriter__new_1(AbFileNativeUtil__s_get_1__hO__xAbFile(l_backupFileBak)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tmpIn = BufferedReader__new_1(FileReader__new_1(AbFileNativeUtil__s_get_1__hO__xAbFile(l_backupFile)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (jm_ready_0(l_tmpIn) <> 0)
        l_line = jm_readLine_0(l_tmpIn)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_write_3__hSII(l_tmpOut, l_line, 0, jm_length_0(l_line))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_newLine_0(l_tmpOut)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_flush_0(l_tmpOut)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

