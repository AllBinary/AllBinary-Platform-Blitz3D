; jpackage org.allbinary.game.ag.layer.hud.basic.notification
; jclass NoGameGameNotificationHud extends GameNotificationHud
Global NoGameGameNotificationHud__sinit% = 0
Function NoGameGameNotificationHud__clinit%()
    If (NoGameGameNotificationHud__sinit <> 0) Then
        Return 0
    EndIf
    NoGameGameNotificationHud__sinit = 1
    GameNotificationHud__clinit()
    Return 0
    Return 0
End Function
Function NoGameGameNotificationHud__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoGameGameNotificationHud__init_0%(this%)
    GameNotificationHud__init_4(this, jgetf_TOPCENTER(BasicHudFactory__s_getInstance_0()), jgetf_HORIZONTAL(BasicHudFactory__s_getInstance_0()), 2, jgetf_RED(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoGameGameNotificationHud__initFields(this)
    NoGameGameNotificationHud__uset_updateMaxWidth(this, 40)
    NoGameGameNotificationHud__uset_updateMaxHeight(this, 14)
    Return 0
    Return 0
End Function
Function NoGameGameNotificationHud__new_0%()
    Local this%
    NoGameGameNotificationHud__clinit()
    this = jnew(jcid_NoGameGameNotificationHud, jsize_NoGameGameNotificationHud)
    NoGameGameNotificationHud__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

