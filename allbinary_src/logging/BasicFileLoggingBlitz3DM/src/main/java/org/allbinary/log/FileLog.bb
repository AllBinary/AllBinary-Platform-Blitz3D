; jpackage org.allbinary.log
; jclass FileLog extends Object
Global FileLog__sinit% = 0
Global FileLog__sv_stringUtil% = 0
Function FileLog__sget_stringUtil%()
    FileLog__clinit()
    Return FileLog__sv_stringUtil
    Return 0
End Function
Function FileLog__sset_stringUtil%(v%)
    FileLog__clinit()
    FileLog__sv_stringUtil = v
    Return v
    Return 0
End Function
Global FileLog__sv_logLength% = 0
Function FileLog__sget_logLength%()
    FileLog__clinit()
    Return FileLog__sv_logLength
    Return 0
End Function
Function FileLog__sset_logLength%(v%)
    FileLog__clinit()
    FileLog__sv_logLength = v
    Return v
    Return 0
End Function
Global FileLog__sv_logPath% = 0
Function FileLog__sget_logPath%()
    FileLog__clinit()
    Return FileLog__sv_logPath
    Return 0
End Function
Function FileLog__sset_logPath%(v%)
    FileLog__clinit()
    FileLog__sv_logPath = v
    Return v
    Return 0
End Function
Global FileLog__sv_extension% = 0
Function FileLog__sget_extension%()
    FileLog__clinit()
    Return FileLog__sv_extension
    Return 0
End Function
Function FileLog__sset_extension%(v%)
    FileLog__clinit()
    FileLog__sv_extension = v
    Return v
    Return 0
End Function
Global FileLog__sv_fileName% = 0
Function FileLog__sget_fileName%()
    FileLog__clinit()
    Return FileLog__sv_fileName
    Return 0
End Function
Function FileLog__sset_fileName%(v%)
    FileLog__clinit()
    FileLog__sv_fileName = v
    Return v
    Return 0
End Function
Global FileLog__sv_backupFileName% = 0
Function FileLog__sget_backupFileName%()
    FileLog__clinit()
    Return FileLog__sv_backupFileName
    Return 0
End Function
Function FileLog__sset_backupFileName%(v%)
    FileLog__clinit()
    FileLog__sv_backupFileName = v
    Return v
    Return 0
End Function
Global FileLog__sv_ORG_ALLBINARY% = 0
Function FileLog__sget_ORG_ALLBINARY%()
    FileLog__clinit()
    Return FileLog__sv_ORG_ALLBINARY
    Return 0
End Function
Function FileLog__sset_ORG_ALLBINARY%(v%)
    FileLog__clinit()
    FileLog__sv_ORG_ALLBINARY = v
    Return v
    Return 0
End Function
Global FileLog__sv_firstTime% = 0
Function FileLog__sget_firstTime%()
    FileLog__clinit()
    Return FileLog__sv_firstTime
    Return 0
End Function
Function FileLog__sset_firstTime%(v%)
    FileLog__clinit()
    FileLog__sv_firstTime = v
    Return v
    Return 0
End Function
Global FileLog__sv_logFile% = 0
Function FileLog__sget_logFile%()
    FileLog__clinit()
    Return FileLog__sv_logFile
    Return 0
End Function
Function FileLog__sset_logFile%(v%)
    FileLog__clinit()
    FileLog__sv_logFile = v
    Return v
    Return 0
End Function
Global FileLog__sv_logFileBak% = 0
Function FileLog__sget_logFileBak%()
    FileLog__clinit()
    Return FileLog__sv_logFileBak
    Return 0
End Function
Function FileLog__sset_logFileBak%(v%)
    FileLog__clinit()
    FileLog__sv_logFileBak = v
    Return v
    Return 0
End Function
Global FileLog__sv_fileOut% = 0
Function FileLog__sget_fileOut%()
    FileLog__clinit()
    Return FileLog__sv_fileOut
    Return 0
End Function
Function FileLog__sset_fileOut%(v%)
    FileLog__clinit()
    FileLog__sv_fileOut = v
    Return v
    Return 0
End Function
Global FileLog__sv_backupIndex% = 0
Function FileLog__sget_backupIndex%()
    FileLog__clinit()
    Return FileLog__sv_backupIndex
    Return 0
End Function
Function FileLog__sset_backupIndex%(v%)
    FileLog__clinit()
    FileLog__sv_backupIndex = v
    Return v
    Return 0
End Function
Function FileLog__clinit%()
    If (FileLog__sinit <> 0) Then
        Return 0
    EndIf
    FileLog__sinit = 1
    Object__clinit()
    FileLog__sv_stringUtil = StringUtil__s_getInstance_0()
    FileLog__sv_logLength = 33000000
    FileLog__sv_logPath = jr_str(jls_d545e5ab23dd25bb)
    FileLog__sv_extension = jr_newString1(jr_str(jls_e34d514f7db5c8aa))
    FileLog__sv_fileName = jr_newString1(jr_concat(jr_str(jls_9a0cb4dcf7dd087e), FileLog__sget_extension()))
    FileLog__sv_backupFileName = jm_concat_1__hS(FileLog__sget_fileName(), jr_str(jls_5030a024be59c18a))
    FileLog__sv_ORG_ALLBINARY = jr_str(jls_953f02d82372b911)
    FileLog__sv_firstTime = 1
    FileLog__sv_logFile = File__new_2(FileLog__sget_logPath(), FileLog__sget_fileName())
    Return 0
    Return 0
End Function
Function FileLog__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileLog__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileLog__initFields(this)
    Return 0
    Return 0
End Function
Function FileLog__new_0%()
    Local this%
    FileLog__clinit()
    this = jnew(jcid_FileLog, jsize_FileLog)
    FileLog__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileLog__s_createLogFile_0%()
    Local l_raFile%, l_canWrite%, jt_0%, l_e%
    FileLog__clinit()
    Repeat
        FileLog__sset_logFile(File__new_2(FileLog__uget_logPath(0), FileLog__uget_fileName(0)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (FileLog__sget_firstTime() = 0) Then
            FileLog__sset_fileOut(BufferedWriter__new_1(FileWriter__new_1(FileLog__uget_logFile(0))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            FileLog__sset_firstTime(0)
            l_raFile = RandomAccessFile__new_2(FileLog__uget_logFile(0), jr_str(jls_038c0dc8a958ffea))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_seek_1__hI(l_raFile, jm_length_0(l_raFile))
            If (jexc <> 0) Then
                Exit
            EndIf
            FileLog__sset_fileOut(BufferedWriter__new_1(FileWriter__new_1(jm_getFD_0(l_raFile))))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_canWrite = jm_canWrite_0(FileLog__sget_logFile())
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_canWrite
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jr_println(jr_concat(jr_str(jls_e55c060bf72576c1), jr_strOf(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileLog__s_createLogFileBackup_0%()
    Local l_stringMaker%, l_line%, l_tmpOut%, l_tmpIn%, jt_0%, l_e%
    FileLog__clinit()
    Repeat
        l_stringMaker = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        FileLog__sset_logFileBak(File__new_2(FileLog__uget_logPath(0), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(l_stringMaker, FileLog__uget_backupFileName(0)), jgetf_PERIOD(CommonSeps__s_getInstance_0())), FileLog__uget_backupIndex(0)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_isFile_0(FileLog__sget_logFileBak()) <> 0)
            FileLog__sset_backupIndex((FileLog__sget_backupIndex() + 1))
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Exit
            EndIf
            FileLog__sset_logFileBak(File__new_2(FileLog__uget_logPath(0), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(l_stringMaker, FileLog__uget_backupFileName(0)), jgetf_PERIOD(CommonSeps__s_getInstance_0())), FileLog__uget_backupIndex(0)))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        l_line = jr_str(jls_d41d8cd98f00b204)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_tmpOut = BufferedWriter__new_1(FileWriter__new_1(FileLog__uget_logFileBak(0)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_tmpIn = BufferedReader__new_1(FileReader__new_1(FileLog__uget_logFile(0)))
        If (jexc <> 0) Then
            Exit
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
            Exit
        EndIf
        jm_flush_0(l_tmpOut)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_close_0(l_tmpOut)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_close_0(l_tmpIn)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_0(FileLog__sget_logFile())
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
        jr_println(jr_concat(jr_str(jls_2a91d5628fdca9d1), jr_strOf(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileLog__s_put_3__pSOS%(p_specialMessage%, p_anyType%, p_functionName%)
    Local l_specialMessage%, l_anyType%, l_functionName%
    FileLog__clinit()
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    Return FileLog__s_put_4__hSOSN(l_specialMessage, l_anyType, l_functionName, 0)
    Return 0
    Return 0
End Function
Function FileLog__s_put_4__pSOSO%(p_specialMessage%, p_anyType%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_anyType%, l_functionName%, l_exception%, l_length%, jt_0%, l_className%
    Local l_message%, jt_1%, l_e%
    FileLog__clinit()
    l_specialMessage = p_specialMessage
    l_anyType = p_anyType
    l_functionName = p_functionName
    l_exception = p_exception
    Repeat
        If (FileLog__sget_firstTime() = 1) Then
            FileLog__s_createLogFileBackup_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            If (FileLog__s_createLogFile_0() = 0) Then
                Return jr_newString1(jr_str(jls_a35302b787752d6f))
            EndIf
        EndIf
        l_length = jm_length_0(FileLog__sget_logFile())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_length > FileLog__sget_logLength()) Then
            jt_0 = ((FileLog__s_createLogFileBackup_0()) = 0)
            If Not jt_0 Then
                jt_0 = (FileLog__s_createLogFile_0() = 0)
            EndIf
            If jt_0 Then
                Return jr_newString1(jr_str(jls_75a00af466bc6685))
            EndIf
        EndIf
        l_className = jr_newString1(jgetf_NULL_STRING(FileLog__uget_stringUtil(0)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_functionName = 0) Then
            l_functionName = jr_newString1(jgetf_NULL_STRING(FileLog__sget_stringUtil()))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_specialMessage = 0) Then
            l_specialMessage = jr_newString1(jgetf_NULL_STRING(FileLog__sget_stringUtil()))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jr_classNameOf(l_anyType) <> 0) Then
            l_className = jr_newString1(jr_classNameOf(l_anyType))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_message = jm_get_4__hSSSO(LogFormatUtil__s_getInstance_0(), l_className, l_functionName, l_specialMessage, l_exception)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_write_3__hSII(FileLog__sget_fileOut(), l_message, 0, jm_length_0(l_message))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_newLine_0(FileLog__sget_fileOut())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(FileLog__sget_fileOut())
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jr_newString1(jr_concat(FileLog__sget_ORG_ALLBINARY(), l_message))
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        Return jr_newString1(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileLog__s_put_3__pSSS%(p_specialMessage%, p_className%, p_functionName%)
    Local l_specialMessage%, l_className%, l_functionName%
    FileLog__clinit()
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    Return FileLog__s_put_4__hSSSN(l_specialMessage, l_className, l_functionName, 0)
    Return 0
    Return 0
End Function
Function FileLog__s_put_4__pSSSO%(p_specialMessage%, p_className%, p_functionName%, p_exception%)
    Local l_specialMessage%, l_className%, l_functionName%, l_exception%, l_length%, jt_0%, l_message%
    Local jt_1%, l_e%
    FileLog__clinit()
    l_specialMessage = p_specialMessage
    l_className = p_className
    l_functionName = p_functionName
    l_exception = p_exception
    Repeat
        If (FileLog__sget_firstTime() = 1) Then
            FileLog__s_createLogFileBackup_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            If (FileLog__s_createLogFile_0() = 0) Then
                Return jr_newString1(jr_str(jls_a35302b787752d6f))
            EndIf
        EndIf
        l_length = jm_length_0(FileLog__sget_logFile())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_length > FileLog__sget_logLength()) Then
            jt_0 = ((FileLog__s_createLogFileBackup_0()) = 0)
            If Not jt_0 Then
                jt_0 = (FileLog__s_createLogFile_0() = 0)
            EndIf
            If jt_0 Then
                Return jr_newString1(jr_str(jls_75a00af466bc6685))
            EndIf
        EndIf
        If (l_functionName = 0) Then
            l_functionName = jr_newString1(jgetf_NULL_STRING(FileLog__sget_stringUtil()))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_specialMessage = 0) Then
            l_specialMessage = jr_newString1(jgetf_NULL_STRING(FileLog__sget_stringUtil()))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_message = jm_get_4__hSSSO(LogFormatUtil__s_getInstance_0(), l_className, l_functionName, l_specialMessage, l_exception)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_write_3__hSII(FileLog__sget_fileOut(), l_message, 0, jm_length_0(l_message))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_newLine_0(FileLog__sget_fileOut())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_flush_0(FileLog__sget_fileOut())
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jr_newString1(jr_concat(FileLog__sget_ORG_ALLBINARY(), l_message))
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        Return jr_newString1(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileLog__s_getFilePath_0%()
    FileLog__clinit()
    Return jr_concat(FileLog__sget_logPath(), FileLog__sget_fileName())
    Return 0
    Return 0
End Function
; jstr jls_038c0dc8a958ffea "rw"
; jstr jls_2a91d5628fdca9d1 "Error Creating Backup: "
; jstr jls_5030a024be59c18a ".bak"
; jstr jls_75a00af466bc6685 "Couldn't Create a Backup file"
; jstr jls_953f02d82372b911 "org.allbinary: "
; jstr jls_9a0cb4dcf7dd087e "log."
; jstr jls_a35302b787752d6f "Log File Creation Error"
; jstr jls_d41d8cd98f00b204 ""
; jstr jls_d545e5ab23dd25bb "g:\log\"
; jstr jls_e34d514f7db5c8aa "dat"
; jstr jls_e55c060bf72576c1 "Error Creating Log: "
; jstr jls_f97d2eb0a6698789 "Error: "

