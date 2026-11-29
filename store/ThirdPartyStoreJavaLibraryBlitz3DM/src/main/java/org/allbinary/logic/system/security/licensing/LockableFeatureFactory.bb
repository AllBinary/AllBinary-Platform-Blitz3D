; jpackage org.allbinary.logic.system.security.licensing
; jclass LockableFeatureFactory extends Object
; jfield LockableFeatureFactory list
Global LockableFeatureFactory__sinit% = 0
Global LockableFeatureFactory__sv_instance% = 0
Function LockableFeatureFactory__sget_instance%()
    LockableFeatureFactory__clinit()
    Return LockableFeatureFactory__sv_instance
    Return 0
End Function
Function LockableFeatureFactory__sset_instance%(v%)
    LockableFeatureFactory__clinit()
    LockableFeatureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LockableFeatureFactory__clinit%()
    If (LockableFeatureFactory__sinit <> 0) Then
        Return 0
    EndIf
    LockableFeatureFactory__sinit = 1
    Object__clinit()
    LockableFeatureFactory__sv_instance = LockableFeatureFactory__new_0()
    Return 0
    Return 0
End Function
Function LockableFeatureFactory__initFields%(this%)
    LockableFeatureFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LockableFeatureFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LockableFeatureFactory__initFields(this)
    Return 0
End Function
Function LockableFeatureFactory__new_0%()
    Local this%
    LockableFeatureFactory__clinit()
    this = jnew(jcid_LockableFeatureFactory, jsize_LockableFeatureFactory)
    LockableFeatureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LockableFeatureFactory__s_getInstance_0%()
    LockableFeatureFactory__clinit()
    Return LockableFeatureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function LockableFeatureFactory__m_getList_0%(this%)
    Return LockableFeatureFactory__uget_list(this)
    Return 0
    Return 0
End Function

