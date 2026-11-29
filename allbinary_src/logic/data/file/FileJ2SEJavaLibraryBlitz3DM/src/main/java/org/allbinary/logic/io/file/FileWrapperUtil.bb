; jpackage org.allbinary.logic.io.file
; jclass FileWrapperUtil extends Object
Global FileWrapperUtil__sinit% = 0
Function FileWrapperUtil__clinit%()
    If (FileWrapperUtil__sinit <> 0) Then
        Return 0
    EndIf
    FileWrapperUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FileWrapperUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileWrapperUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FileWrapperUtil__initFields(this)
    Return 0
End Function
Function FileWrapperUtil__new_0%()
    Local this%
    FileWrapperUtil__clinit()
    this = jnew(jcid_FileWrapperUtil, jsize_FileWrapperUtil)
    FileWrapperUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileWrapperUtil__s_wrapFiles_1__pA%(p_files%)
    Local l_files%, l_abFileArray%, l_index%, jfirst_N67319%, jt_0%, l_e%
    FileWrapperUtil__clinit()
    l_files = p_files
    Repeat
        l_abFileArray = jr_newArray(jr_alen(l_files))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (jr_alen(l_files) - 1)
        jfirst_N67319 = 1
        Repeat
            If (Not jfirst_N67319) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N67319 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            jr_aset(l_abFileArray, l_index, AbFile__new_1(jr_aget(l_files, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_abFileArray
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putSE_4__hSSSU(jr_str(jls_d71f26b93d34e774), jr_str(jls_11e1fe5e91b77aa9), jr_str(jls_0892d2f105a83012), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jr_newArray(0)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileWrapperUtil__s_wrapFile_1__pO%(p_file%)
    Local l_file%, jt_0%, l_e%
    FileWrapperUtil__clinit()
    l_file = p_file
    Repeat
        Return AbFile__new_1(l_file)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putSE_4__hSSSU(jr_str(jls_ad331f045da8e23d), jr_str(jls_11e1fe5e91b77aa9), jr_str(jls_051083eba19773ae), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AbFile__sget_NULL_FILE()
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_051083eba19773ae "wrapFile"
; jstr jls_0892d2f105a83012 "wrapFiles"
; jstr jls_11e1fe5e91b77aa9 "FileWrapperUtil"
; jstr jls_ad331f045da8e23d "Exception Wrapping File"
; jstr jls_d71f26b93d34e774 "Exception Wrapping Files"

