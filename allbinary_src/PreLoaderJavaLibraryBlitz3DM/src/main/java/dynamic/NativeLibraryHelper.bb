; jpackage dynamic
; jclass NativeLibraryHelper extends Object
; jfield NativeLibraryHelper library
Global NativeLibraryHelper__sinit% = 0
Function NativeLibraryHelper__clinit%()
    If (NativeLibraryHelper__sinit <> 0) Then
        Return 0
    EndIf
    NativeLibraryHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NativeLibraryHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function NativeLibraryHelper__init_1%(this%, p_library%)
    Local l_library%
    l_library = p_library
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NativeLibraryHelper__initFields(this)
    NativeLibraryHelper__uset_library(this, l_library)
    Return 0
    Return 0
End Function
Function NativeLibraryHelper__new_1%(p_library%)
    Local this%
    NativeLibraryHelper__clinit()
    this = jnew(jcid_NativeLibraryHelper, jsize_NativeLibraryHelper)
    NativeLibraryHelper__init_1(this, p_library)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NativeLibraryHelper__m_load_0%(this%)
    System__s_loadLibrary_1__hS(NativeLibraryHelper__uget_library(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

