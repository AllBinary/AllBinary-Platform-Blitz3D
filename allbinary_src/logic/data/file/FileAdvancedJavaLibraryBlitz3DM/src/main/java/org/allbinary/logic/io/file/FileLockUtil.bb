; jpackage org.allbinary.logic.io.file
; jclass FileLockUtil extends Object
; jfield FileLockUtil logUtil
Global FileLockUtil__sinit% = 0
Global FileLockUtil__sv_instance% = 0
Function FileLockUtil__sget_instance%()
    FileLockUtil__clinit()
    Return FileLockUtil__sv_instance
    Return 0
End Function
Function FileLockUtil__sset_instance%(v%)
    FileLockUtil__clinit()
    FileLockUtil__sv_instance = v
    Return v
    Return 0
End Function
Function FileLockUtil__clinit%()
    If (FileLockUtil__sinit <> 0) Then
        Return 0
    EndIf
    FileLockUtil__sinit = 1
    Object__clinit()
    FileLockUtil__sv_instance = FileLockUtil__new_0()
    Return 0
    Return 0
End Function
Function FileLockUtil__initFields%(this%)
    FileLockUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileLockUtil__s_getInstance_0%()
    FileLockUtil__clinit()
    Return FileLockUtil__sget_instance()
    Return 0
    Return 0
End Function
Function FileLockUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileLockUtil__initFields(this)
    Return 0
    Return 0
End Function
Function FileLockUtil__new_0%()
    Local this%
    FileLockUtil__clinit()
    this = jnew(jcid_FileLockUtil, jsize_FileLockUtil)
    FileLockUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileLockUtil__m_getAll_2__pOZ%(this%, p_vector%, p_isReturnOnFailure%)
    Local l_vector%, l_isReturnOnFailure%, l_fileLockVector%, l_size%, l_index%, jfirst_N69532%
    Local l_file%, l_fileLock%
    l_vector = p_vector
    l_isReturnOnFailure = p_isReturnOnFailure
    l_fileLockVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69532 = 1
    Repeat
        If (Not jfirst_N69532) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69532 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_file = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileLock = jm_getLock_1__hO(this, l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_fileLock <> 0) Then
            jm_putF_3__hSOS(FileLockUtil__uget_logUtil(this), jr_concat(jr_str(jls_90bd36fb0a6f49c5), jm_getAbsolutePath_0(l_file)), this, jr_str(jls_785a743912487a9b))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(l_fileLockVector, l_fileLock)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_isReturnOnFailure <> 0) Then
            jm_putF_3__hSOS(FileLockUtil__uget_logUtil(this), jr_concat(jr_str(jls_16e82a177568cacf), jr_strOfLong(jm_size_0(l_fileLockVector))), this, jr_str(jls_785a743912487a9b))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_fileLockVector
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(FileLockUtil__uget_logUtil(this), jr_concat(jr_str(jls_16e82a177568cacf), jr_strOfLong(jm_size_0(l_fileLockVector))), this, jr_str(jls_785a743912487a9b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_fileLockVector
    Return 0
    Return 0
End Function
Function FileLockUtil__m_getAllPossible_1__pO%(this%, p_vector%)
    Local l_vector%
    l_vector = p_vector
    Return jm_getAll_2__hOZ(this, l_vector, 0)
    Return 0
    Return 0
End Function
Function FileLockUtil__m_getAllOrNone_1__pO%(this%, p_vector%)
    Local l_vector%, l_fileLockVector%
    l_vector = p_vector
    l_fileLockVector = jm_getAll_2__hOZ(this, l_vector, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_vector) <> jm_size_0(l_fileLockVector)) Then
        Return BasicArrayListD__new_0()
    Else
        Return l_fileLockVector
    EndIf
    Return 0
    Return 0
End Function
Function FileLockUtil__m_getLock_1__pO%(this%, p_file%)
    Local l_file%, jt_0%, l_e%, jsave_N70358%
    l_file = p_file
    Repeat
        Return jm_getLock_1__hU(this, AbFileOutputStream__s_createFromAbFileAppend_2__hOZ(l_file, 1))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(FileLockUtil__uget_logUtil(this), jr_str(jls_ed3c7203fe7a8eb2), this, jr_str(jls_878709c3889d33dc), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    jsave_N70358 = jexc
    jexc = 0
    If (jexc = 0) Then
        jexc = jsave_N70358
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileLockUtil__m_getLock_1__pO%(this%, p_fileOutputStream%)
    Local l_fileOutputStream%, l_fileLock%, jt_0%, l_e%, jsave_N70565%
    l_fileOutputStream = p_fileOutputStream
    Repeat
        l_fileLock = jm_getLock_1__hU(this, jm_getChannel_0(l_fileOutputStream))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_fileLock
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(FileLockUtil__uget_logUtil(this), jr_str(jls_ed3c7203fe7a8eb2), this, jr_str(jls_878709c3889d33dc), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    jsave_N70565 = jexc
    jexc = 0
    jm_putF_3__hSOS(FileLockUtil__uget_logUtil(this), jr_str(jls_d87a5ee7ecd73f4b), this, jr_str(jls_878709c3889d33dc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_fileOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N70565
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileLockUtil__m_getLock_1__pO%(this%, p_fileChannel%)
    Local l_fileChannel%, l_fileLock%, jt_0%, l_e%, jsave_N70872%
    l_fileChannel = p_fileChannel
    Repeat
        l_fileLock = jm_tryLock_0(l_fileChannel)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_fileLock
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(FileLockUtil__uget_logUtil(this), jr_str(jls_ed3c7203fe7a8eb2), this, jr_str(jls_878709c3889d33dc), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    jsave_N70872 = jexc
    jexc = 0
    jm_putF_3__hSOS(FileLockUtil__uget_logUtil(this), jr_str(jls_96ccddd403faa93a), this, jr_str(jls_878709c3889d33dc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_0(l_fileChannel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N70872
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_16e82a177568cacf "Total Locks Obtained: "
; jstr jls_785a743912487a9b "getAll"
; jstr jls_878709c3889d33dc "getLock"
; jstr jls_90bd36fb0a6f49c5 "File Lock Obtained: "
; jstr jls_96ccddd403faa93a "Finally - Closing FileChannel"
; jstr jls_d87a5ee7ecd73f4b "Finally - Closing FileOutputStream"
; jstr jls_ed3c7203fe7a8eb2 "Exception returns null"

