; jpackage org.allbinary.logic.io.file.filter
; jclass BasicFileFilterUtil extends Object
Global BasicFileFilterUtil__sinit% = 0
Function BasicFileFilterUtil__clinit%()
    If (BasicFileFilterUtil__sinit <> 0) Then
        Return 0
    EndIf
    BasicFileFilterUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicFileFilterUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicFileFilterUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicFileFilterUtil__initFields(this)
    Return 0
    Return 0
End Function
Function BasicFileFilterUtil__new_0%()
    Local this%
    BasicFileFilterUtil__clinit()
    this = jnew(jcid_BasicFileFilterUtil, jsize_BasicFileFilterUtil)
    BasicFileFilterUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicFileFilterUtil__s_getInstance_1__pS%(p_extension%)
    Local l_extension%, l_vector%, l_includeFileExtensionsBooleanFileVisitor%
    BasicFileFilterUtil__clinit()
    l_extension = p_extension
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, l_extension)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_includeFileExtensionsBooleanFileVisitor = IncludeFileExtensionsBooleanFileVisitor__new_1(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return VisitorFileFilter__new_1(l_includeFileExtensionsBooleanFileVisitor)
    Return 0
    Return 0
End Function

