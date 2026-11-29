; jpackage org.allbinary.game.layer.pickup
; jclass PickedUpLayerTypeFactory extends Object
; jfield PickedUpLayerTypeFactory NONE BEAM MINE PROJECTILE ENHANCEMENT MORPH PART HEAL LIFE POINTS
Global PickedUpLayerTypeFactory__sinit% = 0
Global PickedUpLayerTypeFactory__sv_instance% = 0
Function PickedUpLayerTypeFactory__sget_instance%()
    PickedUpLayerTypeFactory__clinit()
    Return PickedUpLayerTypeFactory__sv_instance
    Return 0
End Function
Function PickedUpLayerTypeFactory__sset_instance%(v%)
    PickedUpLayerTypeFactory__clinit()
    PickedUpLayerTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PickedUpLayerTypeFactory__clinit%()
    If (PickedUpLayerTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__sinit = 1
    Object__clinit()
    PickedUpLayerTypeFactory__sv_instance = PickedUpLayerTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function PickedUpLayerTypeFactory__initFields%(this%)
    PickedUpLayerTypeFactory__uset_NONE(this, PickedUpLayerType__new_1(jgetf_NULL_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__uset_BEAM(this, PickedUpLayerType__new_1(jr_str(jls_59de9e0e05e51c20)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__uset_MINE(this, PickedUpLayerType__new_1(jr_str(jls_a54829d454e75990)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__uset_PROJECTILE(this, PickedUpLayerType__new_1(jr_str(jls_46dccab75ce65235)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__uset_ENHANCEMENT(this, PickedUpLayerType__new_1(jr_str(jls_0a56f366087444c3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__uset_MORPH(this, PickedUpLayerType__new_1(jr_str(jls_ab58c3d23f25832d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__uset_PART(this, PickedUpLayerType__new_1(jr_str(jls_5bfce74acb2e639b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__uset_HEAL(this, PickedUpLayerType__new_1(jr_str(jls_f357105e6becc307)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__uset_LIFE(this, PickedUpLayerType__new_1(jr_str(jls_dea5251e486aed94)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerTypeFactory__uset_POINTS(this, PickedUpLayerType__new_1(jr_str(jls_75dd5f1160a3f02b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickedUpLayerTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PickedUpLayerTypeFactory__initFields(this)
    Return 0
End Function
Function PickedUpLayerTypeFactory__new_0%()
    Local this%
    PickedUpLayerTypeFactory__clinit()
    this = jnew(jcid_PickedUpLayerTypeFactory, jsize_PickedUpLayerTypeFactory)
    PickedUpLayerTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PickedUpLayerTypeFactory__s_getInstance_0%()
    PickedUpLayerTypeFactory__clinit()
    Return PickedUpLayerTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0a56f366087444c3 "Enhancement"
; jstr jls_46dccab75ce65235 "PROJECTILE"
; jstr jls_59de9e0e05e51c20 "BEAM"
; jstr jls_5bfce74acb2e639b "Part"
; jstr jls_75dd5f1160a3f02b "Points"
; jstr jls_a54829d454e75990 "MINE"
; jstr jls_ab58c3d23f25832d "Morph"
; jstr jls_dea5251e486aed94 "Life"
; jstr jls_f357105e6becc307 "Heal"

