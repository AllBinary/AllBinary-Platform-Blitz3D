; jpackage org.allbinary.logic.io.file.directory
; jclass DirectoryOrIncludeFileExtensionBooleanFileVisitor extends IncludeFileExtensionsBooleanFileVisitor
; jfield DirectoryOrIncludeFileExtensionBooleanFileVisitor includesString
Global DirectoryOrIncludeFileExtensionBooleanFileVisitor__sinit% = 0
Function DirectoryOrIncludeFileExtensionBooleanFileVisitor__clinit%()
    If (DirectoryOrIncludeFileExtensionBooleanFileVisitor__sinit <> 0) Then
        Return 0
    EndIf
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__sinit = 1
    IncludeFileExtensionsBooleanFileVisitor__clinit()
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionBooleanFileVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_1%(this%, p_filterStringBasicArrayList%)
    Local l_filterStringBasicArrayList%
    l_filterStringBasicArrayList = p_filterStringBasicArrayList
    IncludeFileExtensionsBooleanFileVisitor__init_1(this, l_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__initFields(this)
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__uset_includesString(this, 0)
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_1%(p_filterStringBasicArrayList%)
    Local this%
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__clinit()
    this = jnew(jcid_DirectoryOrIncludeFileExtensionBooleanFileVisitor, jsize_DirectoryOrIncludeFileExtensionBooleanFileVisitor)
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_1(this, p_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_2%(this%, p_filterStringBasicArrayList%, p_includesString%)
    Local l_filterStringBasicArrayList%, l_includesString%
    l_filterStringBasicArrayList = p_filterStringBasicArrayList
    l_includesString = p_includesString
    IncludeFileExtensionsBooleanFileVisitor__init_1(this, l_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__initFields(this)
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__uset_includesString(this, l_includesString)
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionBooleanFileVisitor__new_2%(p_filterStringBasicArrayList%, p_includesString%)
    Local this%
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__clinit()
    this = jnew(jcid_DirectoryOrIncludeFileExtensionBooleanFileVisitor, jsize_DirectoryOrIncludeFileExtensionBooleanFileVisitor)
    DirectoryOrIncludeFileExtensionBooleanFileVisitor__init_2(this, p_filterStringBasicArrayList, p_includesString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionBooleanFileVisitor__m_visit_1__pO%(this%, p_file%)
    Local l_file%, jt_0%
    l_file = p_file
    If (jm_isDirectory_0(l_file) <> 0) Then
        Return 1
    EndIf
    jt_0 = (DirectoryOrIncludeFileExtensionBooleanFileVisitor__uget_includesString(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_indexOf_1__hS(jm_getAbsolutePath_0(l_file), DirectoryOrIncludeFileExtensionBooleanFileVisitor__uget_includesString(this)) >= 0)
    EndIf
    If jt_0 Then
        Return IncludeFileExtensionsBooleanFileVisitor__m_visit_1__hO(this, l_file)
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function

