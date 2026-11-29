; jpackage org.allbinary.logic.system.security.licensing
; jclass LockableFeature extends Object
; jfield LockableFeature name
Global LockableFeature__sinit% = 0
Function LockableFeature__clinit%()
    If (LockableFeature__sinit <> 0) Then
        Return 0
    EndIf
    LockableFeature__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LockableFeature__initFields%(this%)
    Return 0
    Return 0
End Function
Function LockableFeature__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LockableFeature__initFields(this)
    LockableFeature__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function LockableFeature__new_1%(p_name%)
    Local this%
    LockableFeature__clinit()
    this = jnew(jcid_LockableFeature, jsize_LockableFeature)
    LockableFeature__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LockableFeature__m_getName_0%(this%)
    Return LockableFeature__uget_name(this)
    Return 0
    Return 0
End Function

