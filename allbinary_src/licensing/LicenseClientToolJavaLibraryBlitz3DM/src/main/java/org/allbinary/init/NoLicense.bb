; jpackage org.allbinary.init
; jclass NoLicense extends Object
Global NoLicense__sinit% = 0
Function NoLicense__clinit%()
    If (NoLicense__sinit <> 0) Then
        Return 0
    EndIf
    NoLicense__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NoLicense__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoLicense__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoLicense__initFields(this)
    Return 0
    Return 0
End Function
Function NoLicense__new_0%()
    Local this%
    NoLicense__clinit()
    this = jnew(jcid_NoLicense, jsize_NoLicense)
    NoLicense__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoLicense__s_init_2__pOS%(p_classLoader%, p_pathString%)
    Local l_classLoader%, l_pathString%
    NoLicense__clinit()
    l_classLoader = p_classLoader
    l_pathString = p_pathString
    Globals__s_init_2__hOS(l_classLoader, l_pathString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

