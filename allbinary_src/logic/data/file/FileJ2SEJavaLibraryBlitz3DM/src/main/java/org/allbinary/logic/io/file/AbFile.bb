; jpackage org.allbinary.logic.io.file
; jclass AbFile extends Object implements AbFileInterface
; jfield AbFile file
Global AbFile__sinit% = 0
Global AbFile__sv_NULL_FILE% = 0
Function AbFile__sget_NULL_FILE%()
    AbFile__clinit()
    Return AbFile__sv_NULL_FILE
    Return 0
End Function
Function AbFile__sset_NULL_FILE%(v%)
    AbFile__clinit()
    AbFile__sv_NULL_FILE = v
    Return v
    Return 0
End Function
Function AbFile__clinit%()
    If (AbFile__sinit <> 0) Then
        Return 0
    EndIf
    AbFile__sinit = 1
    Object__clinit()
    AbFile__sv_NULL_FILE = AbFile__s_createAbFileFromRawPath_1__hS(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function AbFile__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbFile__s_createAbFileWithChild_2__pOS%(p_file%, p_childPathName%)
    Local l_file%, l_childPathName%
    AbFile__clinit()
    l_file = p_file
    l_childPathName = p_childPathName
    Return AbFile__new_1(File__new_2(jm_getFile_0(l_file), l_childPathName))
    Return 0
    Return 0
End Function
Function AbFile__s_createAbFile_1__pS%(p_filePath%)
    Local l_filePath%
    AbFile__clinit()
    l_filePath = p_filePath
    Return AbFile__new_1(File__new_1(jm_toFileSystemString_0(AbPath__new_2(l_filePath, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))))
    Return 0
    Return 0
End Function
Function AbFile__s_createAbFilePathAndName_2__pSS%(p_filePath%, p_fileName%)
    Local l_filePath%, l_fileName%
    AbFile__clinit()
    l_filePath = p_filePath
    l_fileName = p_fileName
    Return AbFile__new_1(File__new_2(jm_toFileSystemString_0(AbPath__new_2(l_filePath, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))), l_fileName))
    Return 0
    Return 0
End Function
Function AbFile__s_createAbFileFromAbPath_1__pO%(p_abPath%)
    Local l_abPath%
    AbFile__clinit()
    l_abPath = p_abPath
    Return AbFile__new_1(File__new_1(jm_toFileSystemString_0(l_abPath)))
    Return 0
    Return 0
End Function
Function AbFile__s_createAbFileFromRawPath_1__pS%(p_filePath%)
    Local l_filePath%
    AbFile__clinit()
    l_filePath = p_filePath
    Return AbFile__new_1(File__new_1(l_filePath))
    Return 0
    Return 0
End Function
Function AbFile__init_1%(this%, p_file%)
    Local l_file%
    l_file = p_file
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFile__initFields(this)
    AbFile__uset_file(this, l_file)
    Return 0
    Return 0
End Function
Function AbFile__new_1%(p_file%)
    Local this%
    AbFile__clinit()
    this = jnew(jcid_AbFile, jsize_AbFile)
    AbFile__init_1(this, p_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbFile__m_getFile_0%(this%)
    Return AbFile__uget_file(this)
    Return 0
    Return 0
End Function
Function AbFile__m_getName_0%(this%)
    Return jm_getName_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getParent_0%(this%)
    Return jm_getParent_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getParentFile_0%(this%)
    Return jm_getParentFile_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getPath_0%(this%)
    Return jm_getPath_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_isAbsolute_0%(this%)
    Return jm_isAbsolute_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getAbsolutePath_0%(this%)
    Return jm_getAbsolutePath_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getAbsoluteFile_0%(this%)
    Return jm_getAbsoluteFile_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getCanonicalPath_0%(this%)
    Return jm_getCanonicalPath_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getCanonicalFile_0%(this%)
    Return jm_getCanonicalFile_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_toURI_0%(this%)
    Return jm_toURI_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_canRead_0%(this%)
    Return jm_canRead_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_canWrite_0%(this%)
    Return jm_canWrite_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_exists_0%(this%)
    Return jm_exists_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_isDirectory_0%(this%)
    Return jm_isDirectory_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_isFile_0%(this%)
    Return jm_isFile_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_isHidden_0%(this%)
    Return jm_isHidden_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_lastModified_0%(this%)
    Return jm_lastModified_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_length_0%(this%)
    Return jm_length_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_createNewFile_0%(this%)
    Return jm_createNewFile_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_delete_0%(this%)
    Return jm_delete_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_deleteOnExit_0%(this%)
    jm_deleteOnExit_0(AbFile__uget_file(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbFile__m_list_0%(this%)
    Return jm_list_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_listWithFilter_1__pO%(this%, p_filter%)
    Local l_filter%
    l_filter = p_filter
    Return jm_list_1__hO__xFilenameFilter(AbFile__uget_file(this), l_filter)
    Return 0
    Return 0
End Function
Function AbFile__m_listFiles_0%(this%)
    Return jm_listFiles_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_listFilesFileNameFilter_1__pO%(this%, p_filter%)
    Local l_filter%
    l_filter = p_filter
    Return jm_listFiles_1__hO__xFilenameFilter(AbFile__uget_file(this), l_filter)
    Return 0
    Return 0
End Function
Function AbFile__m_listFilesFileFilter_1__pO%(this%, p_filter%)
    Local l_filter%
    l_filter = p_filter
    Return jm_listFiles_1__hO__xFileFilter(AbFile__uget_file(this), l_filter)
    Return 0
    Return 0
End Function
Function AbFile__m_mkdir_0%(this%)
    Return jm_mkdir_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_mkdirs_0%(this%)
    Return jm_mkdirs_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_renameTo_1__pO%(this%, p_dest%)
    Local l_dest%
    l_dest = p_dest
    Return jm_renameTo_1__hO(AbFile__uget_file(this), jm_getFile_0(l_dest))
    Return 0
    Return 0
End Function
Function AbFile__m_setLastModified_1__pL%(this%, p_time%)
    Local l_time%
    l_time = p_time
    Return jm_setLastModified_1__hL(AbFile__uget_file(this), l_time)
    Return 0
    Return 0
End Function
Function AbFile__m_setReadOnly_0%(this%)
    Return jm_setReadOnly_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_setWritable_2__pZZ%(this%, p_writable%, p_ownerOnly%)
    Local l_writable%, l_ownerOnly%
    l_writable = p_writable
    l_ownerOnly = p_ownerOnly
    Return jm_setExecutable_2__hZZ(AbFile__uget_file(this), l_writable, l_ownerOnly)
    Return 0
    Return 0
End Function
Function AbFile__m_setWritable_1__pZ%(this%, p_writable%)
    Local l_writable%
    l_writable = p_writable
    Return jm_setWritable_1__hZ(AbFile__uget_file(this), l_writable)
    Return 0
    Return 0
End Function
Function AbFile__m_setReadable_2__pZZ%(this%, p_readable%, p_ownerOnly%)
    Local l_readable%, l_ownerOnly%
    l_readable = p_readable
    l_ownerOnly = p_ownerOnly
    Return jm_setReadable_2__hZZ(AbFile__uget_file(this), l_readable, l_ownerOnly)
    Return 0
    Return 0
End Function
Function AbFile__m_setReadable_1__pZ%(this%, p_readable%)
    Local l_readable%
    l_readable = p_readable
    Return jm_setReadable_1__hZ(AbFile__uget_file(this), l_readable)
    Return 0
    Return 0
End Function
Function AbFile__m_setExecutable_2__pZZ%(this%, p_executable%, p_ownerOnly%)
    Local l_executable%, l_ownerOnly%
    l_executable = p_executable
    l_ownerOnly = p_ownerOnly
    Return jm_setExecutable_2__hZZ(AbFile__uget_file(this), l_executable, l_ownerOnly)
    Return 0
    Return 0
End Function
Function AbFile__m_setExecutable_1__pZ%(this%, p_executable%)
    Local l_executable%
    l_executable = p_executable
    Return jm_setExecutable_1__hZ(AbFile__uget_file(this), l_executable)
    Return 0
    Return 0
End Function
Function AbFile__m_canExecute_0%(this%)
    Return jm_canExecute_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getTotalSpace_0%(this%)
    Return jm_getTotalSpace_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getFreeSpace_0%(this%)
    Return jm_getFreeSpace_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_getUsableSpace_0%(this%)
    Return jm_getUsableSpace_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_compareTo_1__pO%(this%, p_pathname%)
    Local l_pathname%
    l_pathname = p_pathname
    Return jm_compareTo_1__hO__xFile(AbFile__uget_file(this), l_pathname)
    Return 0
    Return 0
End Function
Function AbFile__m_equals_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return jm_equalsNotstring_2__hOO(TsUtil__s_getInstance_0(), AbFile__uget_file(this), l_obj)
    Return 0
    Return 0
End Function
Function AbFile__m_hashCode_0%(this%)
    Return jm_hashCode_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function
Function AbFile__m_toString_0%(this%)
    Return jm_toString_0(AbFile__uget_file(this))
    Return 0
    Return 0
End Function

