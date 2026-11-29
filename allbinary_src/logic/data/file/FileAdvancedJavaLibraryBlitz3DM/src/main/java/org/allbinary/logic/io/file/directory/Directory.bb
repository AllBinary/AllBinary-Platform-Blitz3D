; jpackage org.allbinary.logic.io.file.directory
; jclass Directory extends Object
Global Directory__sinit% = 0
Global Directory__sv_instance% = 0
Function Directory__sget_instance%()
    Directory__clinit()
    Return Directory__sv_instance
    Return 0
End Function
Function Directory__sset_instance%(v%)
    Directory__clinit()
    Directory__sv_instance = v
    Return v
    Return 0
End Function
Function Directory__clinit%()
    If (Directory__sinit <> 0) Then
        Return 0
    EndIf
    Directory__sinit = 1
    Object__clinit()
    Directory__sv_instance = Directory__new_0()
    Return 0
    Return 0
End Function
Function Directory__initFields%(this%)
    Return 0
    Return 0
End Function
Function Directory__s_getInstance_0%()
    Directory__clinit()
    Return Directory__sget_instance()
    Return 0
    Return 0
End Function
Function Directory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Directory__initFields(this)
    Return 0
    Return 0
End Function
Function Directory__new_0%()
    Local this%
    Directory__clinit()
    this = jnew(jcid_Directory, jsize_Directory)
    Directory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Directory__m_create_1__pO%(this%, p_directoryAbPath%)
    Local l_directoryAbPath%
    l_directoryAbPath = p_directoryAbPath
    Return jm_create_1__hS(this, jm_toFileSystemString_0(l_directoryAbPath))
    Return 0
    Return 0
End Function
Function Directory__m_remove_1__pO%(this%, p_existingDirectoryAbPath%)
    Local l_existingDirectoryAbPath%
    l_existingDirectoryAbPath = p_existingDirectoryAbPath
    jm_remove_1__hS(this, jm_toFileSystemString_0(l_existingDirectoryAbPath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Directory__m_create_1__pS%(this%, p_directory%)
    Local l_directory%, l_directoryFile%, jt_0%, l_e%
    l_directory = p_directory
    Repeat
        l_directoryFile = jm_getInstance_1__hS(FileFactory__s_getInstance_0(), l_directory)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDirectory_0(l_directoryFile) = 0) Then
            PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_cbbc956a4c1b1fdc), l_directory), this, jr_str(jls_76ea0bebb3c22822))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_mkdirs_0(l_directoryFile) = 0) Then
                Return 0
            EndIf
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
        PreLogUtil__s_putOE_4__hSOSU(jr_concat(jr_str(jls_63675474adeb0ba0), l_directory), this, jr_str(jls_76ea0bebb3c22822), l_e)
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
Function Directory__m_remove_1__pS%(this%, p_existingDirectory%)
    Local l_existingDirectory%, l_existingDirectoryFile%
    l_existingDirectory = p_existingDirectory
    l_existingDirectoryFile = jm_getInstance_1__hS(FileFactory__s_getInstance_0(), l_existingDirectory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDirectory_0(l_existingDirectoryFile) <> 0) Then
        If (jr_alen(jm_list_0(l_existingDirectoryFile)) > 0) Then
            jthrow(Exception__new_1(jr_concat(jr_concat(jr_str(jls_185bb4e4de97efc1), l_existingDirectory), jr_str(jls_667a467e3a0813d0))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (jm_delete_0(l_existingDirectoryFile) <> 0) Then
            PreLogUtil__s_put_3__hSSS(jr_concat(jr_str(jls_4f020ca05eed92be), l_existingDirectory), jr_str(jls_e73cda510e8bb947), jr_str(jls_0f6969d7052da926))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jthrow(Exception__new_1(jr_concat(jr_str(jls_254b5e7eafa9c241), l_existingDirectory)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Directory__m_search_2__pOO%(this%, p_fileFilter%, p_file%)
    Local l_fileFilter%, l_file%
    l_fileFilter = p_fileFilter
    l_file = p_file
    Return jm_search_3__hOOZ(this, l_fileFilter, l_file, 0)
    Return 0
    Return 0
End Function
Function Directory__m_search_3__pOOZ%(this%, p_fileFilter%, p_file%, p_isRecursiveSearch%)
    Local l_fileFilter%, l_file%, l_isRecursiveSearch%, l_fileList%, l_recursiveFileList%, l_fileArray%
    Local l_files%, l_size%, l_index%, jfirst_N69872%
    l_fileFilter = p_fileFilter
    l_file = p_file
    l_isRecursiveSearch = p_isRecursiveSearch
    l_fileList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_recursiveFileList = 0
    If (jm_isDirectory_0(l_file) <> 0) Then
        l_fileArray = jm_listFilesFileFilter_1__hO(l_file, l_fileFilter)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_fileArray = 0) Then
            Return l_fileList
        EndIf
        l_files = FileWrapperUtil__s_wrapFiles_1__hA(l_fileArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_files = 0) Then
            Return l_fileList
        EndIf
        l_size = jr_alen(l_files)
        l_index = 0
        jfirst_N69872 = 1
        Repeat
            If (Not jfirst_N69872) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N69872 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_add_1__hO(l_fileList, jr_aget(l_files, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_isRecursiveSearch <> 0) Then
                l_recursiveFileList = jm_search_3__hOOZ(this, l_fileFilter, jr_aget(l_files, l_index), l_isRecursiveSearch)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addAllList_1__hO(l_fileList, l_recursiveFileList)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_fileList
    Return 0
    Return 0
End Function
Function Directory__m_search_1__pO%(this%, p_file%)
    Local l_file%
    l_file = p_file
    Return jm_search_2__hOZ(this, l_file, 0)
    Return 0
    Return 0
End Function
Function Directory__m_search_2__pOZ%(this%, p_file%, p_isRecursiveSearch%)
    Local l_file%, l_isRecursiveSearch%, l_fileList%, l_recursiveFileList%, l_fileArray%, l_files%
    Local l_index%, jfirst_N70609%
    l_file = p_file
    l_isRecursiveSearch = p_isRecursiveSearch
    l_fileList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_recursiveFileList = 0
    If (jm_isDirectory_0(l_file) <> 0) Then
        l_fileArray = jm_listFiles_0(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_fileArray = 0) Then
            Return l_fileList
        EndIf
        l_files = FileWrapperUtil__s_wrapFiles_1__hA(l_fileArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_files = 0) Then
            Return l_fileList
        EndIf
        l_index = 0
        jfirst_N70609 = 1
        Repeat
            If (Not jfirst_N70609) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70609 = 0
            If (Not (l_index < jr_alen(l_files))) Then
                Exit
            EndIf
            jm_add_1__hO(l_fileList, jr_aget(l_files, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_isRecursiveSearch <> 0) Then
                l_recursiveFileList = jm_search_2__hOZ(this, jr_aget(l_files, l_index), l_isRecursiveSearch)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addAllList_1__hO(l_fileList, l_recursiveFileList)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_fileList
    Return 0
    Return 0
End Function
Function Directory__m_search_2__pSO%(this%, p_searchValue%, p_file%)
    Local l_searchValue%, l_file%
    l_searchValue = p_searchValue
    l_file = p_file
    Return jm_search_3__hSOZ(this, l_searchValue, l_file, 0)
    Return 0
    Return 0
End Function
Function Directory__m_search_3__pSOZ%(this%, p_searchValue%, p_file%, p_isRecursiveSearch%)
    Local l_searchValue%, l_file%, l_isRecursiveSearch%, l_fileList%, l_recursiveFileList%, l_fileArray%
    Local l_files%, l_index%, jfirst_N71354%
    l_searchValue = p_searchValue
    l_file = p_file
    l_isRecursiveSearch = p_isRecursiveSearch
    l_fileList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_recursiveFileList = 0
    If (jm_isDirectory_0(l_file) <> 0) Then
        l_fileArray = jm_listFiles_0(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_fileArray = 0) Then
            Return l_fileList
        EndIf
        l_files = FileWrapperUtil__s_wrapFiles_1__hA(l_fileArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_files = 0) Then
            Return l_fileList
        EndIf
        l_index = 0
        jfirst_N71354 = 1
        Repeat
            If (Not jfirst_N71354) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71354 = 0
            If (Not (l_index < jr_alen(l_files))) Then
                Exit
            EndIf
            If (jm_indexOf_1__hS(jm_getPath_0(jr_aget(l_files, l_index)), l_searchValue) >= 0) Then
                jm_add_1__hO(l_fileList, jr_aget(l_files, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (l_isRecursiveSearch <> 0) Then
                l_recursiveFileList = jm_search_3__hSOZ(this, l_searchValue, jr_aget(l_files, l_index), l_isRecursiveSearch)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addAllList_1__hO(l_fileList, l_recursiveFileList)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_fileList
    Return 0
    Return 0
End Function
Function Directory__m_search_2__pIO%(this%, p_level%, p_file%)
    Local l_level%, l_file%
    l_level = p_level
    l_file = p_file
    Return jm_search_3__hIOZ(this, l_level, l_file, 0)
    Return 0
    Return 0
End Function
Function Directory__m_search_3__pIOZ%(this%, p_level%, p_file%, p_isRecursiveSearch%)
    Local l_level%, l_file%, l_isRecursiveSearch%, l_fileList%, l_recursiveFileList%, l_fileArray%
    Local l_files%, l_index%, jfirst_N72194%
    l_level = p_level
    l_file = p_file
    l_isRecursiveSearch = p_isRecursiveSearch
    l_fileList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_recursiveFileList = 0
    If (jm_isDirectory_0(l_file) <> 0) Then
        l_fileArray = jm_listFiles_0(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_fileArray = 0) Then
            Return l_fileList
        EndIf
        l_files = FileWrapperUtil__s_wrapFiles_1__hA(l_fileArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_files = 0) Then
            Return l_fileList
        EndIf
        l_index = 0
        jfirst_N72194 = 1
        Repeat
            If (Not jfirst_N72194) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72194 = 0
            If (Not (l_index < jr_alen(l_files))) Then
                Exit
            EndIf
            jm_add_1__hO(l_fileList, jr_aget(l_files, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_level <= 0) Then
                Return l_fileList
            EndIf
            l_recursiveFileList = jm_search_3__hIOZ(this, (l_level - 1), jr_aget(l_files, l_index), l_isRecursiveSearch)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addAllList_1__hO(l_fileList, l_recursiveFileList)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_fileList
    Return 0
    Return 0
End Function
; jstr jls_0f6969d7052da926 "remove"
; jstr jls_185bb4e4de97efc1 "Did not remove category: "
; jstr jls_254b5e7eafa9c241 "Category Directory Is Missing:"
; jstr jls_4f020ca05eed92be "Successfully Removed: "
; jstr jls_63675474adeb0ba0 "Error Creating Directories: "
; jstr jls_667a467e3a0813d0 " because files exist"
; jstr jls_76ea0bebb3c22822 "create"
; jstr jls_cbbc956a4c1b1fdc "Creating Directories: "
; jstr jls_e73cda510e8bb947 "Directory"

