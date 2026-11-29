; jpackage org.allbinary.logic.io.file
; jclass FileListFetcher extends Object
; jfield FileListFetcher subDirectory
Global FileListFetcher__sinit% = 0
Global FileListFetcher__sv_instance% = 0
Function FileListFetcher__sget_instance%()
    FileListFetcher__clinit()
    Return FileListFetcher__sv_instance
    Return 0
End Function
Function FileListFetcher__sset_instance%(v%)
    FileListFetcher__clinit()
    FileListFetcher__sv_instance = v
    Return v
    Return 0
End Function
Function FileListFetcher__clinit%()
    If (FileListFetcher__sinit <> 0) Then
        Return 0
    EndIf
    FileListFetcher__sinit = 1
    Object__clinit()
    FileListFetcher__sv_instance = FileListFetcher__new_0()
    Return 0
    Return 0
End Function
Function FileListFetcher__initFields%(this%)
    FileListFetcher__uset_subDirectory(this, SubDirectory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileListFetcher__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FileListFetcher__initFields(this)
    Return 0
End Function
Function FileListFetcher__new_0%()
    Local this%
    FileListFetcher__clinit()
    this = jnew(jcid_FileListFetcher, jsize_FileListFetcher)
    FileListFetcher__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileListFetcher__s_getInstance_0%()
    FileListFetcher__clinit()
    Return FileListFetcher__sget_instance()
    Return 0
    Return 0
End Function
Function FileListFetcher__m_getFiles_1__pS%(this%, p_path%)
    Local l_path%, l_files%, jt_0%, l_e%
    l_path = p_path
    Repeat
        l_files = jm_search_1__hU(FileListFetcher__uget_subDirectory(this), AbFile__s_createAbFile_1__hS(l_path))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_files
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_printStackTrace_0(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_println(jr_concat(jr_concat(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)), jr_str(jls_5b1e4daad440fe62)), jm_getMessage_0(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function FileListFetcher__m_getFiles_2__pSA%(this%, p_path%, p_includeExtensions%)
    Local l_path%, l_includeExtensions%, l_includeExtensionBasicArrayList%, l_size%, l_index%
    Local jfirst_N69323%, l_visitorFileFilter%, l_files%, jt_0%, l_e%
    l_path = p_path
    l_includeExtensions = p_includeExtensions
    Repeat
        l_includeExtensionBasicArrayList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_includeExtensions)
        l_index = 0
        jfirst_N69323 = 1
        Repeat
            If (Not jfirst_N69323) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N69323 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_add_1__hS(l_includeExtensionBasicArrayList, jr_aget(l_includeExtensions, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_visitorFileFilter = VisitorFileFilter__new_1(DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_1(l_includeExtensionBasicArrayList))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_files = jm_search_2__hOU(FileListFetcher__uget_subDirectory(this), l_visitorFileFilter, AbFile__s_createAbFile_1__hS(l_path))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_files
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_printStackTrace_0(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_println(jr_concat(jr_concat(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)), jr_str(jls_5b1e4daad440fe62)), jm_getMessage_0(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function FileListFetcher__m_getFiles_2__pSS%(this%, p_path%, p_includeExtension%)
    Local l_path%, l_includeExtension%, l_includeExtensionBasicArrayList%, l_visitorFileFilter%
    Local l_files%, jt_0%, l_e%
    l_path = p_path
    l_includeExtension = p_includeExtension
    Repeat
        l_includeExtensionBasicArrayList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_includeExtensionBasicArrayList, l_includeExtension)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_visitorFileFilter = VisitorFileFilter__new_1(DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_1(l_includeExtensionBasicArrayList))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_files = jm_search_2__hOU(FileListFetcher__uget_subDirectory(this), l_visitorFileFilter, AbFile__s_createAbFile_1__hS(l_path))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_files
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_printStackTrace_0(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_println(jr_concat(jr_concat(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)), jr_str(jls_5b1e4daad440fe62)), jm_getMessage_0(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function FileListFetcher__m_getFiles_3__pSSS%(this%, p_path%, p_pathIncludes%, p_includeExtension%)
    Local l_path%, l_pathIncludes%, l_includeExtension%, l_includeExtensionBasicArrayList%, l_visitorFileFilter%
    Local l_files%, jt_0%, l_e%
    l_path = p_path
    l_pathIncludes = p_pathIncludes
    l_includeExtension = p_includeExtension
    Repeat
        l_includeExtensionBasicArrayList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_includeExtensionBasicArrayList, l_includeExtension)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_visitorFileFilter = VisitorFileFilter__new_1(DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_2(l_includeExtensionBasicArrayList, l_pathIncludes))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_files = jm_search_2__hOU(FileListFetcher__uget_subDirectory(this), l_visitorFileFilter, AbFile__s_createAbFile_1__hS(l_path))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_files
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_printStackTrace_0(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_println(jr_concat(jr_concat(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)), jr_str(jls_5b1e4daad440fe62)), jm_getMessage_0(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function FileListFetcher__m_getTrackedFiles_2__pSA%(this%, p_path%, p_includeExtensions%)
    Local l_path%, l_includeExtensions%, l_includeExtensionBasicArrayList%, l_size%, l_index%
    Local jfirst_N70932%, l_visitorFileFilter%, l_files%, jt_0%, l_e%
    l_path = p_path
    l_includeExtensions = p_includeExtensions
    Repeat
        l_includeExtensionBasicArrayList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_includeExtensions)
        l_index = 0
        jfirst_N70932 = 1
        Repeat
            If (Not jfirst_N70932) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70932 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_add_1__hS(l_includeExtensionBasicArrayList, jr_aget(l_includeExtensions, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_visitorFileFilter = VisitorFileFilter__new_1(DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_1(l_includeExtensionBasicArrayList))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_files = jm_search_2__hOU(FileListFetcher__uget_subDirectory(this), l_visitorFileFilter, AbFile__s_createAbFile_1__hS(l_path))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_files
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_printStackTrace_0(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_println(jr_concat(jr_concat(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)), jr_str(jls_5b1e4daad440fe62)), jm_getMessage_0(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function FileListFetcher__m_getTrackedFiles_2__pSS%(this%, p_path%, p_includeExtension%)
    Local l_path%, l_includeExtension%, l_includeExtensionBasicArrayList%, l_visitorFileFilter%
    Local l_files%, jt_0%, l_e%
    l_path = p_path
    l_includeExtension = p_includeExtension
    Repeat
        l_includeExtensionBasicArrayList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_includeExtensionBasicArrayList, l_includeExtension)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_visitorFileFilter = VisitorFileFilter__new_1(DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_1(l_includeExtensionBasicArrayList))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_files = jm_search_2__hOU(FileListFetcher__uget_subDirectory(this), l_visitorFileFilter, AbFile__s_createAbFile_1__hS(l_path))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_files
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_printStackTrace_0(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_println(jr_concat(jr_concat(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)), jr_str(jls_5b1e4daad440fe62)), jm_getMessage_0(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function FileListFetcher__m_getDirectories_1__pS%(this%, p_path%)
    Local l_path%, l_visitorFileFilter%, l_files%, jt_0%, l_e%
    l_path = p_path
    Repeat
        l_visitorFileFilter = VisitorFileFilter__new_1(DirectoryBooleanFileVisitor__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_files = jm_search_2__hOU(FileListFetcher__uget_subDirectory(this), l_visitorFileFilter, AbFile__s_createAbFile_1__hS(l_path))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_files
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_printStackTrace_0(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_println(jr_concat(jr_concat(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)), jr_str(jls_5b1e4daad440fe62)), jm_getMessage_0(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_5b1e4daad440fe62 "~000AMsg: "
; jstr jls_f97d2eb0a6698789 "Error: "

