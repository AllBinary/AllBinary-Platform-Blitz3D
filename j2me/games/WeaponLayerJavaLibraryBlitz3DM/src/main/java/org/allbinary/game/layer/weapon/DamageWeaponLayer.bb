; jpackage org.allbinary.game.layer.weapon
; jclass DamageWeaponLayer extends WeaponLayer
Global DamageWeaponLayer__sinit% = 0
Function DamageWeaponLayer__clinit%()
    If (DamageWeaponLayer__sinit <> 0) Then
        Return 0
    EndIf
    DamageWeaponLayer__sinit = 1
    WeaponLayer__clinit()
    Return 0
    Return 0
End Function
Function DamageWeaponLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function DamageWeaponLayer__init_11%(this%, p_name%, p_remoteInfo%, p_movement%, p_animationInterface%, p_destroyedAnimationInterface%, p_rectangle%, p_viewPosition%, p_username%, p_actorSessionId%, p_id%, p_multiPlayerType%)
    Local l_name%, l_remoteInfo%, l_movement%, l_animationInterface%, l_destroyedAnimationInterface%
    Local l_rectangle%, l_viewPosition%, l_username%, l_actorSessionId%, l_id%, l_multiPlayerType%
    l_name = p_name
    l_remoteInfo = p_remoteInfo
    l_movement = p_movement
    l_animationInterface = p_animationInterface
    l_destroyedAnimationInterface = p_destroyedAnimationInterface
    l_rectangle = p_rectangle
    l_viewPosition = p_viewPosition
    l_username = p_username
    l_actorSessionId = p_actorSessionId
    l_id = p_id
    l_multiPlayerType = p_multiPlayerType
    WeaponLayer__init_8(this, l_name, l_remoteInfo, l_multiPlayerType, l_movement, l_animationInterface, l_destroyedAnimationInterface, l_rectangle, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DamageWeaponLayer__initFields(this)
    jm_setCollidableInferface_1__hO__xCollidableDamageWeaponBehavior(this, CollidableDamageWeaponBehavior__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DamageWeaponLayer__new_11%(p_name%, p_remoteInfo%, p_movement%, p_animationInterface%, p_destroyedAnimationInterface%, p_rectangle%, p_viewPosition%, p_username%, p_actorSessionId%, p_id%, p_multiPlayerType%)
    Local this%
    DamageWeaponLayer__clinit()
    this = jnew(jcid_DamageWeaponLayer, jsize_DamageWeaponLayer)
    DamageWeaponLayer__init_11(this, p_name, p_remoteInfo, p_movement, p_animationInterface, p_destroyedAnimationInterface, p_rectangle, p_viewPosition, p_username, p_actorSessionId, p_id, p_multiPlayerType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

