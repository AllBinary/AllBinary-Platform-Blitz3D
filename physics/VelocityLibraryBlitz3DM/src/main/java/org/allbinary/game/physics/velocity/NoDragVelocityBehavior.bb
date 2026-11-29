; jpackage org.allbinary.game.physics.velocity
; jclass NoDragVelocityBehavior extends VelocityBehaviorBase
Global NoDragVelocityBehavior__sinit% = 0
Global NoDragVelocityBehavior__sv_instance% = 0
Function NoDragVelocityBehavior__sget_instance%()
    NoDragVelocityBehavior__clinit()
    Return NoDragVelocityBehavior__sv_instance
    Return 0
End Function
Function NoDragVelocityBehavior__sset_instance%(v%)
    NoDragVelocityBehavior__clinit()
    NoDragVelocityBehavior__sv_instance = v
    Return v
    Return 0
End Function
Function NoDragVelocityBehavior__clinit%()
    If (NoDragVelocityBehavior__sinit <> 0) Then
        Return 0
    EndIf
    NoDragVelocityBehavior__sinit = 1
    VelocityBehaviorBase__clinit()
    NoDragVelocityBehavior__sv_instance = NoDragVelocityBehavior__new_0()
    Return 0
    Return 0
End Function
Function NoDragVelocityBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoDragVelocityBehavior__init_0%(this%)
    VelocityBehaviorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoDragVelocityBehavior__initFields(this)
    Return 0
End Function
Function NoDragVelocityBehavior__new_0%()
    Local this%
    NoDragVelocityBehavior__clinit()
    this = jnew(jcid_NoDragVelocityBehavior, jsize_NoDragVelocityBehavior)
    NoDragVelocityBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

