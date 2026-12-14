; jpackage org.allbinary.game.layer.weapon
; jclass SimpleWeaponLayer extends WeaponLayer
Global SimpleWeaponLayer__sinit% = 0
Function SimpleWeaponLayer__clinit%()
    If (SimpleWeaponLayer__sinit <> 0) Then
        Return 0
    EndIf
    SimpleWeaponLayer__sinit = 1
    WeaponLayer__clinit()
    Return 0
    Return 0
End Function
Function SimpleWeaponLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimpleWeaponLayer__s_createDestroyed_0%()
    SimpleWeaponLayer__clinit()
    Return jm_getInstanceAnimation_1__hU(jm_getProcedural_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_THIRD_EXPLOSION_RESOURCE(ExplosionResources__s_getInstance_0())), jm_getInstance_1__hI(NullIndexedAnimationFactory__s_getFactoryInstance_0(), 0))
    Return 0
    Return 0
End Function
Function SimpleWeaponLayer__init_8%(this%, p_name%, p_remoteInfo%, p_multiPlayerType%, p_movement%, p_animationInterface%, p_destroyedAnimationInterface%, p_rectangle%, p_viewPosition%)
    Local l_name%, l_remoteInfo%, l_multiPlayerType%, l_movement%, l_animationInterface%, l_destroyedAnimationInterface%
    Local l_rectangle%, l_viewPosition%
    l_name = p_name
    l_remoteInfo = p_remoteInfo
    l_multiPlayerType = p_multiPlayerType
    l_movement = p_movement
    l_animationInterface = p_animationInterface
    l_destroyedAnimationInterface = p_destroyedAnimationInterface
    l_rectangle = p_rectangle
    l_viewPosition = p_viewPosition
    WeaponLayer__init_8(this, l_name, l_remoteInfo, l_multiPlayerType, l_movement, l_animationInterface, l_destroyedAnimationInterface, l_rectangle, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleWeaponLayer__initFields(this)
    jm_setCollidableInferface_1__hO__xCollidableWeaponBehavior(this, CollidableWeaponBehavior__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleWeaponLayer__new_8%(p_name%, p_remoteInfo%, p_multiPlayerType%, p_movement%, p_animationInterface%, p_destroyedAnimationInterface%, p_rectangle%, p_viewPosition%)
    Local this%
    SimpleWeaponLayer__clinit()
    this = jnew(jcid_SimpleWeaponLayer, jsize_SimpleWeaponLayer)
    SimpleWeaponLayer__init_8(this, p_name, p_remoteInfo, p_multiPlayerType, p_movement, p_animationInterface, p_destroyedAnimationInterface, p_rectangle, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

