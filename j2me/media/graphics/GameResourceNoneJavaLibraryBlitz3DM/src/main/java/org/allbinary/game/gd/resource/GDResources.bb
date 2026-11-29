; jpackage org.allbinary.game.gd.resource
; jclass GDResources extends Object
; jfield GDResources resourceStringArray currentLayoutRequiredTotal
Global GDResources__sinit% = 0
Global GDResources__sv_instance% = 0
Function GDResources__sget_instance%()
    GDResources__clinit()
    Return GDResources__sv_instance
    Return 0
End Function
Function GDResources__sset_instance%(v%)
    GDResources__clinit()
    GDResources__sv_instance = v
    Return v
    Return 0
End Function
Function GDResources__clinit%()
    If (GDResources__sinit <> 0) Then
        Return 0
    EndIf
    GDResources__sinit = 1
    Object__clinit()
    GDResources__sv_instance = GDResources__new_0()
    Return 0
    Return 0
End Function
Function GDResources__initFields%(this%)
    GDResources__uset_resourceStringArray(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GDResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GDResources__initFields(this)
    Return 0
End Function
Function GDResources__new_0%()
    Local this%
    GDResources__clinit()
    this = jnew(jcid_GDResources, jsize_GDResources)
    GDResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GDResources__s_getInstance_0%()
    GDResources__clinit()
    Return GDResources__sget_instance()
    Return 0
    Return 0
End Function

