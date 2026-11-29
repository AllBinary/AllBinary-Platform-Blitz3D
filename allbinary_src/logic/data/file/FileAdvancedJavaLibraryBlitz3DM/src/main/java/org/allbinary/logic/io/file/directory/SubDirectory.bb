; jpackage org.allbinary.logic.io.file.directory
; jclass SubDirectory extends Object
; jfield SubDirectory directory
Global SubDirectory__sinit% = 0
Global SubDirectory__sv_instance% = 0
Function SubDirectory__sget_instance%()
    SubDirectory__clinit()
    Return SubDirectory__sv_instance
    Return 0
End Function
Function SubDirectory__sset_instance%(v%)
    SubDirectory__clinit()
    SubDirectory__sv_instance = v
    Return v
    Return 0
End Function
Function SubDirectory__clinit%()
    If (SubDirectory__sinit <> 0) Then
        Return 0
    EndIf
    SubDirectory__sinit = 1
    Object__clinit()
    SubDirectory__sv_instance = SubDirectory__new_0()
    Return 0
    Return 0
End Function
Function SubDirectory__initFields%(this%)
    SubDirectory__uset_directory(this, Directory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SubDirectory__s_getInstance_0%()
    SubDirectory__clinit()
    Return SubDirectory__sget_instance()
    Return 0
    Return 0
End Function
Function SubDirectory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SubDirectory__initFields(this)
    Return 0
    Return 0
End Function
Function SubDirectory__new_0%()
    Local this%
    SubDirectory__clinit()
    this = jnew(jcid_SubDirectory, jsize_SubDirectory)
    SubDirectory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SubDirectory__m_search_2__pOO%(this%, p_fileFilter%, p_file%)
    Local l_fileFilter%, l_file%
    l_fileFilter = p_fileFilter
    l_file = p_file
    Return jm_search_3__hOOZ(SubDirectory__uget_directory(this), l_fileFilter, l_file, 1)
    Return 0
    Return 0
End Function
Function SubDirectory__m_search_1__pO%(this%, p_file%)
    Local l_file%
    l_file = p_file
    Return jm_search_2__hOZ(SubDirectory__uget_directory(this), l_file, 1)
    Return 0
    Return 0
End Function
Function SubDirectory__m_search_2__pSO%(this%, p_searchValue%, p_file%)
    Local l_searchValue%, l_file%
    l_searchValue = p_searchValue
    l_file = p_file
    Return jm_search_3__hSOZ(SubDirectory__uget_directory(this), l_searchValue, l_file, 1)
    Return 0
    Return 0
End Function
Function SubDirectory__m_search_2__pIO%(this%, p_level%, p_file%)
    Local l_level%, l_file%
    l_level = p_level
    l_file = p_file
    Return jm_search_3__hIOZ(SubDirectory__uget_directory(this), l_level, l_file, 1)
    Return 0
    Return 0
End Function
Function SubDirectory__s_toString_1__pO%(p_files%)
    Local l_files%, l_stringBuffer%, l_NEW_LINE%, l_size%, l_index%, jfirst_N68567%, l_file%
    SubDirectory__clinit()
    l_files = p_files
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_NEW_LINE = jgetf_NEW_LINE(CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_files)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68567 = 1
    Repeat
        If (Not jfirst_N68567) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68567 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_file = jm_get_1__hI(l_files, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getPath_0(l_file))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_NEW_LINE)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function

