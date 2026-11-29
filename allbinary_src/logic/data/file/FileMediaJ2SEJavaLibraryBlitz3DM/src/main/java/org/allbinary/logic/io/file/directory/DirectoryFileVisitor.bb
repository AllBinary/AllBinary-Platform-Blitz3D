; jpackage org.allbinary.logic.io.file.directory
; jclass DirectoryFileVisitor extends Object implements VisitorInterface FileFilter
Global DirectoryFileVisitor__sinit% = 0
Function DirectoryFileVisitor__clinit%()
    If (DirectoryFileVisitor__sinit <> 0) Then
        Return 0
    EndIf
    DirectoryFileVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DirectoryFileVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function DirectoryFileVisitor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectoryFileVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function DirectoryFileVisitor__new_0%()
    Local this%
    DirectoryFileVisitor__clinit()
    this = jnew(jcid_DirectoryFileVisitor, jsize_DirectoryFileVisitor)
    DirectoryFileVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DirectoryFileVisitor__m_accept_1__pO%(this%, p_arg0%)
    Local l_arg0%
    l_arg0 = p_arg0
    Return jm_booleanValue_0((jm_visit_1__hO(this, l_arg0)))
    Return 0
    Return 0
End Function
Function DirectoryFileVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_file%, l_index%, l_aFile%
    l_anyType = p_anyType
    l_file = l_anyType
    l_index = 1
    l_aFile = jm_getParentFile_0(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_aFile = jm_getParentFile_0(l_aFile)
        If Not ((l_aFile) <> 0) Then Exit
        l_index = (l_index + 1)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((jm_isDirectory_0(l_file) <> 0) And (l_index < 5)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function

