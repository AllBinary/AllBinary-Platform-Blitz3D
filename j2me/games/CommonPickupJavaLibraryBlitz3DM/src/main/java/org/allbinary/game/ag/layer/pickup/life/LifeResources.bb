; jpackage org.allbinary.game.ag.layer.pickup.life
; jclass LifeResources extends Object
; jfield LifeResources RESOURCE
Global LifeResources__sinit% = 0
Global LifeResources__sv_SINGLETON% = 0
Function LifeResources__sget_SINGLETON%()
    LifeResources__clinit()
    Return LifeResources__sv_SINGLETON
    Return 0
End Function
Function LifeResources__sset_SINGLETON%(v%)
    LifeResources__clinit()
    LifeResources__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function LifeResources__clinit%()
    If (LifeResources__sinit <> 0) Then
        Return 0
    EndIf
    LifeResources__sinit = 1
    Object__clinit()
    LifeResources__sv_SINGLETON = LifeResources__new_0()
    Return 0
    Return 0
End Function
Function LifeResources__initFields%(this%)
    LifeResources__uset_RESOURCE(this, jr_str(jls_af23e8f1894bb16d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LifeResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LifeResources__initFields(this)
    Return 0
    Return 0
End Function
Function LifeResources__new_0%()
    Local this%
    LifeResources__clinit()
    this = jnew(jcid_LifeResources, jsize_LifeResources)
    LifeResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LifeResources__s_getInstance_0%()
    LifeResources__clinit()
    Return LifeResources__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_af23e8f1894bb16d "life_drop_20_by_20.png"

