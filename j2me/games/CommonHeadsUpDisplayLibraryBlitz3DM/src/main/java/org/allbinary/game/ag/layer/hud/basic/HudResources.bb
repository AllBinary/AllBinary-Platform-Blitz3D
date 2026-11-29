; jpackage org.allbinary.game.ag.layer.hud.basic
; jclass HudResources extends Object
; jfield HudResources RESOURCE_LIFE RESOURCE_HEALTH
Global HudResources__sinit% = 0
Global HudResources__sv_instance% = 0
Function HudResources__sget_instance%()
    HudResources__clinit()
    Return HudResources__sv_instance
    Return 0
End Function
Function HudResources__sset_instance%(v%)
    HudResources__clinit()
    HudResources__sv_instance = v
    Return v
    Return 0
End Function
Function HudResources__clinit%()
    If (HudResources__sinit <> 0) Then
        Return 0
    EndIf
    HudResources__sinit = 1
    Object__clinit()
    HudResources__sv_instance = HudResources__new_0()
    Return 0
    Return 0
End Function
Function HudResources__initFields%(this%)
    HudResources__uset_RESOURCE_LIFE(this, jr_str(jls_b202e912dd956533))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HudResources__uset_RESOURCE_HEALTH(this, jr_str(jls_03c16add0ab5922e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HudResources__s_getInstance_0%()
    HudResources__clinit()
    Return HudResources__sget_instance()
    Return 0
    Return 0
End Function
Function HudResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HudResources__initFields(this)
    Return 0
    Return 0
End Function
Function HudResources__new_0%()
    Local this%
    HudResources__clinit()
    this = jnew(jcid_HudResources, jsize_HudResources)
    HudResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_03c16add0ab5922e "/hud_health_10_by_10.png"
; jstr jls_b202e912dd956533 "/hud_life_10_by_10.png"

