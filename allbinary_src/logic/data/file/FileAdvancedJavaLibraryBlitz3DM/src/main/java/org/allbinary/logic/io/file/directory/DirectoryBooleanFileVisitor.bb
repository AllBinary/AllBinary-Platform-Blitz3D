; jpackage org.allbinary.logic.io.file.directory
; jclass DirectoryBooleanFileVisitor extends Object implements VisitorInterface
Global DirectoryBooleanFileVisitor__sinit% = 0
Function DirectoryBooleanFileVisitor__clinit%()
    If (DirectoryBooleanFileVisitor__sinit <> 0) Then
        Return 0
    EndIf
    DirectoryBooleanFileVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DirectoryBooleanFileVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function DirectoryBooleanFileVisitor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectoryBooleanFileVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function DirectoryBooleanFileVisitor__new_0%()
    Local this%
    DirectoryBooleanFileVisitor__clinit()
    this = jnew(jcid_DirectoryBooleanFileVisitor, jsize_DirectoryBooleanFileVisitor)
    DirectoryBooleanFileVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DirectoryBooleanFileVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return jm_visit_1__hO(this, l_anyType)
    Return 0
    Return 0
End Function
Function DirectoryBooleanFileVisitor__m_visit_1__pO%(this%, p_file%)
    Local l_file%
    l_file = p_file
    If (jm_isDirectory_0(l_file) <> 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function

