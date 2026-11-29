; jpackage org.allbinary
; jclass ThreedResources extends Object
Global ThreedResources__sinit% = 0
Global ThreedResources__sv_threedResources% = 0
Function ThreedResources__sget_threedResources%()
    ThreedResources__clinit()
    Return ThreedResources__sv_threedResources
    Return 0
End Function
Function ThreedResources__sset_threedResources%(v%)
    ThreedResources__clinit()
    ThreedResources__sv_threedResources = v
    Return v
    Return 0
End Function
Function ThreedResources__clinit%()
    If (ThreedResources__sinit <> 0) Then
        Return 0
    EndIf
    ThreedResources__sinit = 1
    Object__clinit()
    ThreedResources__sv_threedResources = ThreedResources__new_0()
    Return 0
    Return 0
End Function
Function ThreedResources__initFields%(this%)
    Return 0
    Return 0
End Function
Function ThreedResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThreedResources__initFields(this)
    Return 0
End Function
Function ThreedResources__new_0%()
    Local this%
    ThreedResources__clinit()
    this = jnew(jcid_ThreedResources, jsize_ThreedResources)
    ThreedResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThreedResources__s_getThreedResources_0%()
    ThreedResources__clinit()
    Return ThreedResources__sget_threedResources()
    Return 0
    Return 0
End Function
Function ThreedResources__m_add_0%(this%)
    Return 0
    Return 0
End Function

