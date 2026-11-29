; jpackage org.allbinary.data.tree.dom
; jclass FileTableMapping extends Object implements TableMappingInterface
; jfield FileTableMapping file
Global FileTableMapping__sinit% = 0
Function FileTableMapping__clinit%()
    If (FileTableMapping__sinit <> 0) Then
        Return 0
    EndIf
    FileTableMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FileTableMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileTableMapping__init_1%(this%, p_file%)
    Local l_file%
    l_file = p_file
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileTableMapping__initFields(this)
    FileTableMapping__uset_file(this, l_file)
    Return 0
    Return 0
End Function
Function FileTableMapping__new_1%(p_file%)
    Local this%
    FileTableMapping__clinit()
    this = jnew(jcid_FileTableMapping, jsize_FileTableMapping)
    FileTableMapping__init_1(this, p_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileTableMapping__m_getKey_0%(this%)
    Return jm_getPath_0(FileTableMapping__uget_file(this))
    Return 0
    Return 0
End Function
Function FileTableMapping__m_toVector_0%(this%)
    Local l_filePropertyVector%
    l_filePropertyVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_filePropertyVector, jm_getAbsolutePath_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_filePropertyVector, jm_getCanonicalPath_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_filePropertyVector, jm_getName_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_filePropertyVector, jm_getParent_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_filePropertyVector, jm_getPath_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_filePropertyVector
    Return 0
    Return 0
End Function
Function FileTableMapping__m_toHashMap_0%(this%)
    Local l_filePropertyHashMap%, l_pathData%, l_pathUtil%, l_rootFileName%, l_fileData%
    l_filePropertyHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathData = AbPathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathUtil = PathUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rootFileName = jm_getNameFromPath_1__hS(l_pathData, jm_getWithoutExtension_1__hS(l_pathUtil, jm_getPath_0(FileTableMapping__uget_file(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileData = FileData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_ROOT_NAME(l_fileData), l_rootFileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_ISFILE(l_fileData), jm_toString_0(Boolean__s_valueOf_1__hZ(jm_isFile_0(FileTableMapping__uget_file(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_ISDIRECTORY(l_fileData), jm_toString_0(Boolean__s_valueOf_1__hZ(jm_isDirectory_0(FileTableMapping__uget_file(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_ISHIDDEN(l_fileData), jm_toString_0(Boolean__s_valueOf_1__hZ(jm_isHidden_0(FileTableMapping__uget_file(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_ISABSOLUTE(l_fileData), jm_toString_0(Boolean__s_valueOf_1__hZ(jm_isAbsolute_0(FileTableMapping__uget_file(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_ABSOLUTE_PATH(l_fileData), jm_getAbsolutePath_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_CANONICAL_PATH(l_fileData), jm_getCanonicalPath_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_NAME(l_fileData), jm_getName_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_PARENT(l_fileData), jm_getParent_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_filePropertyHashMap, jgetf_PATH(l_fileData), jm_getPath_0(FileTableMapping__uget_file(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_filePropertyHashMap
    Return 0
    Return 0
End Function

