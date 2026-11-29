; jpackage org.allbinary.logic.system.loader
; jclass NativeLibraryClassLoader extends ClassLoader
; jfield NativeLibraryClassLoader message
Global NativeLibraryClassLoader__sinit% = 0
Function NativeLibraryClassLoader__clinit%()
    If (NativeLibraryClassLoader__sinit <> 0) Then
        Return 0
    EndIf
    NativeLibraryClassLoader__sinit = 1
    ClassLoader__clinit()
    Return 0
    Return 0
End Function
Function NativeLibraryClassLoader__initFields%(this%)
    NativeLibraryClassLoader__uset_message(this, jr_str(jls_108f4437e3ae4320))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NativeLibraryClassLoader__init_1%(this%, p_parent%)
    Local l_parent%
    l_parent = p_parent
    ClassLoader__init_1(this, l_parent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NativeLibraryClassLoader__initFields(this)
    Return 0
    Return 0
End Function
Function NativeLibraryClassLoader__new_1%(p_parent%)
    Local this%
    NativeLibraryClassLoader__clinit()
    this = jnew(jcid_NativeLibraryClassLoader, jsize_NativeLibraryClassLoader)
    NativeLibraryClassLoader__init_1(this, p_parent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_108f4437e3ae4320 "This Class Loader Does Not Load Classes - Only For Loading and Unloading of Native Libraries"

