; jpackage org.allbinary.game.ag.layer.pickup.health
; jclass HealthResources extends Object
; jfield HealthResources RESOURCE
Global HealthResources__sinit% = 0
Global HealthResources__sv_SINGLETON% = 0
Function HealthResources__sget_SINGLETON%()
    HealthResources__clinit()
    Return HealthResources__sv_SINGLETON
    Return 0
End Function
Function HealthResources__sset_SINGLETON%(v%)
    HealthResources__clinit()
    HealthResources__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function HealthResources__clinit%()
    If (HealthResources__sinit <> 0) Then
        Return 0
    EndIf
    HealthResources__sinit = 1
    Object__clinit()
    HealthResources__sv_SINGLETON = HealthResources__new_0()
    Return 0
    Return 0
End Function
Function HealthResources__initFields%(this%)
    HealthResources__uset_RESOURCE(this, jr_str(jls_ac1c956954a46d1b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthResources__initFields(this)
    Return 0
    Return 0
End Function
Function HealthResources__new_0%()
    Local this%
    HealthResources__clinit()
    this = jnew(jcid_HealthResources, jsize_HealthResources)
    HealthResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthResources__s_getInstance_0%()
    HealthResources__clinit()
    Return HealthResources__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_ac1c956954a46d1b "health_drop_20_by_20.png"

