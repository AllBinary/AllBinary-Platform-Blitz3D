; jpackage org.allbinary.game.physics.friction
; jclass FrictionData extends Object
Global FrictionData__sinit% = 0
Global FrictionData__sv_FRICTION_DENOMINATOR% = 0
Function FrictionData__sget_FRICTION_DENOMINATOR%()
    FrictionData__clinit()
    Return FrictionData__sv_FRICTION_DENOMINATOR
    Return 0
End Function
Function FrictionData__sset_FRICTION_DENOMINATOR%(v%)
    FrictionData__clinit()
    FrictionData__sv_FRICTION_DENOMINATOR = v
    Return v
    Return 0
End Function
Function FrictionData__clinit%()
    If (FrictionData__sinit <> 0) Then
        Return 0
    EndIf
    FrictionData__sinit = 1
    Object__clinit()
    FrictionData__sv_FRICTION_DENOMINATOR = 100
    Return 0
    Return 0
End Function
Function FrictionData__initFields%(this%)
    Return 0
    Return 0
End Function
Function FrictionData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FrictionData__initFields(this)
    Return 0
    Return 0
End Function
Function FrictionData__new_0%()
    Local this%
    FrictionData__clinit()
    this = jnew(jcid_FrictionData, jsize_FrictionData)
    FrictionData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FrictionData__s_getFrictionDenominator_0%()
    FrictionData__clinit()
    Return FrictionData__sget_FRICTION_DENOMINATOR()
    Return 0
    Return 0
End Function

