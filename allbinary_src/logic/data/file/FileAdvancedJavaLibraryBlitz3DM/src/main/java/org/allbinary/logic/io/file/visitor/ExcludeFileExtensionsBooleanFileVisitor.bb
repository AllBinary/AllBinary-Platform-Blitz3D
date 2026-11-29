; jpackage org.allbinary.logic.io.file.visitor
; jclass ExcludeFileExtensionsBooleanFileVisitor extends BooleanFileVisitor
Global ExcludeFileExtensionsBooleanFileVisitor__sinit% = 0
Function ExcludeFileExtensionsBooleanFileVisitor__clinit%()
    If (ExcludeFileExtensionsBooleanFileVisitor__sinit <> 0) Then
        Return 0
    EndIf
    ExcludeFileExtensionsBooleanFileVisitor__sinit = 1
    BooleanFileVisitor__clinit()
    Return 0
    Return 0
End Function
Function ExcludeFileExtensionsBooleanFileVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ExcludeFileExtensionsBooleanFileVisitor__init_1%(this%, p_filterStringBasicArrayList%)
    Local l_filterStringBasicArrayList%
    l_filterStringBasicArrayList = p_filterStringBasicArrayList
    BooleanFileVisitor__init_1(this, l_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExcludeFileExtensionsBooleanFileVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function ExcludeFileExtensionsBooleanFileVisitor__new_1%(p_filterStringBasicArrayList%)
    Local this%
    ExcludeFileExtensionsBooleanFileVisitor__clinit()
    this = jnew(jcid_ExcludeFileExtensionsBooleanFileVisitor, jsize_ExcludeFileExtensionsBooleanFileVisitor)
    ExcludeFileExtensionsBooleanFileVisitor__init_1(this, p_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ExcludeFileExtensionsBooleanFileVisitor__m_visit_1__pO%(this%, p_file%)
    Local l_file%
    l_file = p_file
    If (jm_size_0(jm_getFilterStringBasicArrayList_0(this)) = 0) Then
        Return 1
    EndIf
    Return BooleanFileVisitor__m_visit_1__hO(this, l_file)
    Return 0
    Return 0
End Function
Function ExcludeFileExtensionsBooleanFileVisitor__m_visit_2__pOS%(this%, p_file%, p_fileNameString%)
    Local l_file%, l_fileNameString%, l_fileNameAndExtension%, l_startIndex%, l_fileName%
    l_file = p_file
    l_fileNameString = p_fileNameString
    l_fileNameAndExtension = jm_getPath_0(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_length_0(l_fileNameAndExtension) > jm_length_0(l_fileNameString)) Then
        l_startIndex = (jm_length_0(l_fileNameAndExtension) - jm_length_0(l_fileNameString))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_fileName = jm_substring_1__hI(l_fileNameAndExtension, l_startIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_compareTo_1__hS(l_fileName, l_fileNameString) = 0) Then
            Return 0
        EndIf
    EndIf
    Return 1
    Return 0
    Return 0
End Function

