; jpackage org.allbinary.java.runtime.process.git
; jclass GitProcessHelper extends Object
; jfield GitProcessHelper trackedStrings
Global GitProcessHelper__sinit% = 0
Global GitProcessHelper__sv_instance% = 0
Function GitProcessHelper__sget_instance%()
    GitProcessHelper__clinit()
    Return GitProcessHelper__sv_instance
    Return 0
End Function
Function GitProcessHelper__sset_instance%(v%)
    GitProcessHelper__clinit()
    GitProcessHelper__sv_instance = v
    Return v
    Return 0
End Function
Function GitProcessHelper__clinit%()
    If (GitProcessHelper__sinit <> 0) Then
        Return 0
    EndIf
    GitProcessHelper__sinit = 1
    Object__clinit()
    GitProcessHelper__sv_instance = GitProcessHelper__new_0()
    Return 0
    Return 0
End Function
Function GitProcessHelper__initFields%(this%)
    GitProcessHelper__uset_trackedStrings(this, TrackedStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GitProcessHelper__s_getInstance_0%()
    GitProcessHelper__clinit()
    Return GitProcessHelper__sget_instance()
    Return 0
    Return 0
End Function
Function GitProcessHelper__init_0%(this%)
    Local l_logUtil%, l_commonStrings%, l_THIS_IS_SLOW%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GitProcessHelper__initFields(this)
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_THIS_IS_SLOW = jr_str(jls_8355e994a991969e)
    jm_putF_3__hSOS(l_logUtil, l_THIS_IS_SLOW, this, jgetf_CONSTRUCTOR(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GitProcessHelper__new_0%()
    Local this%
    GitProcessHelper__clinit()
    this = jnew(jcid_GitProcessHelper, jsize_GitProcessHelper)
    GitProcessHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GitProcessHelper__m_trackedFiles_2__pSS%(this%, p_rootAsString%, p_pathspec%)
    Local l_rootAsString%, l_pathspec%
    l_rootAsString = p_rootAsString
    l_pathspec = p_pathspec
    Return jm_trackedFiles_3__hSSS(this, l_rootAsString, l_pathspec, jr_str(jls_c13638446be2ff22))
    Return 0
    Return 0
End Function
Function GitProcessHelper__m_trackedFiles_3__pSSS%(this%, p_rootAsString%, p_pathspec%, p_suffix%)
    Local l_rootAsString%, l_pathspec%, l_suffix%, l_process%, l_output%, l_exitCode%, l_files%
    Local l_start%, l_relativePath%, l_index%, jfirst_N78428%
    l_rootAsString = p_rootAsString
    l_pathspec = p_pathspec
    l_suffix = p_suffix
    l_process = jm_start_0(jm_redirectError_1__hU(ProcessBuilder__new_7(jgetf_GIT_COMMAND(GitProcessHelper__uget_trackedStrings(this)), jgetf_CHANGE_DIRECTORY_OPTION(GitProcessHelper__uget_trackedStrings(this)), l_rootAsString, jgetf_LIST_FILES_COMMAND(GitProcessHelper__uget_trackedStrings(this)), jgetf_SEP_BY_NULL_CHAR_INSTEAD_OF_NEW_LINE(GitProcessHelper__uget_trackedStrings(this)), jgetf_PATHSPEC_SEPARATOR(GitProcessHelper__uget_trackedStrings(this)), l_pathspec), jgetf_INHERIT(ProcessBuilder__sget_Redirect())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_output = jm_readAllBytes_0(jm_getInputStream_0(l_process))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_exitCode = jm_waitFor_0(l_process)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_exitCode <> 0) Then
        jthrow(IllegalStateException__new_1(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_566694f9b9ce81eb)), l_rootAsString), jr_str(jls_5378e003011cd129)), l_exitCode))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_files = ArrayList__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_start = 0
    l_relativePath = 0
    l_index = 0
    jfirst_N78428 = 1
    Repeat
        If (Not jfirst_N78428) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78428 = 0
        If (Not (l_index < jr_alen(l_output))) Then
            Exit
        EndIf
        If (jr_aget(l_output, l_index) = 0) Then
            l_relativePath = jr_newString1(l_output)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_endsWith_1__hS(l_relativePath, l_suffix) <> 0) Then
                jm_add_1__hS(l_files, l_relativePath)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_start = (l_index + 1)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_files
    Return 0
    Return 0
End Function
Function GitProcessHelper__m_isTracked_1__pO%(this%, p_file%)
    Local l_file%, l_nativeFile%, l_parentFile%, l_process%, jt_0%, l_e%
    l_file = p_file
    Repeat
        l_nativeFile = AbFileNativeUtil__s_get_1__hO(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_parentFile = jm_getParentFile_0(l_nativeFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_process = jm_start_0(jm_redirectErrorStream_1__hZ(ProcessBuilder__new_7(jgetf_GIT_COMMAND(GitProcessHelper__uget_trackedStrings(this)), jgetf_CHANGE_DIRECTORY_OPTION(GitProcessHelper__uget_trackedStrings(this)), jm_getPath_0(l_parentFile), jgetf_LIST_FILES_COMMAND(GitProcessHelper__uget_trackedStrings(this)), jgetf_ERROR_UNMATCH_OPTION(GitProcessHelper__uget_trackedStrings(this)), jgetf_PATHSPEC_SEPARATOR(GitProcessHelper__uget_trackedStrings(this)), jm_getName_0(l_nativeFile)), 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_readAllBytes_0(jm_getInputStream_0(l_process))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return (jm_waitFor_0(l_process) = 0)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5378e003011cd129 " with exit code "
; jstr jls_566694f9b9ce81eb "git ls-files failed for "
; jstr jls_8355e994a991969e "This is slow consider path exclusion instead"
; jstr jls_c13638446be2ff22 ".java"

