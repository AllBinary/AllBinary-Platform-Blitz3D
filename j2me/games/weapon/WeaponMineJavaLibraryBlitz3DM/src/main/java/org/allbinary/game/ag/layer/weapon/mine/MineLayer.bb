; jpackage org.allbinary.game.ag.layer.weapon.mine
; jclass MineLayer extends SimpleWeaponLayer
; jfield MineLayer viewPositionEventHandler
Global MineLayer__sinit% = 0
Global MineLayer__sv_NAME% = 0
Function MineLayer__sget_NAME%()
    MineLayer__clinit()
    Return MineLayer__sv_NAME
    Return 0
End Function
Function MineLayer__sset_NAME%(v%)
    MineLayer__clinit()
    MineLayer__sv_NAME = v
    Return v
    Return 0
End Function
Function MineLayer__clinit%()
    If (MineLayer__sinit <> 0) Then
        Return 0
    EndIf
    MineLayer__sinit = 1
    SimpleWeaponLayer__clinit()
    MineLayer__sv_NAME = jr_str(jls_2e21838389b6a7dc)
    Return 0
    Return 0
End Function
Function MineLayer__initFields%(this%)
    MineLayer__uset_viewPositionEventHandler(this, ViewPositionEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MineLayer__init_1%(this%, p_viewPosition%)
    Local l_viewPosition%
    l_viewPosition = p_viewPosition
    SimpleWeaponLayer__init_8(this, MineLayer__sget_NAME(), RemoteInfo__sget_REMOTE_INFO(), ($FFFFFFFF), jm_getMovmentInstance_0(NoMovementFactory__s_getInstance_0()), jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE(MineWeaponResources__s_getInstance_0())), 0), SimpleWeaponLayer__s_createDestroyed_0(), Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), 10, 10), l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MineLayer__initFields(this)
    Return 0
    Return 0
End Function
Function MineLayer__new_1%(p_viewPosition%)
    Local this%
    MineLayer__clinit()
    this = jnew(jcid_MineLayer, jsize_MineLayer)
    MineLayer__init_1(this, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MineLayer__m_initXYZ_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jm_setPosition_3__hIII(this, (l_x + 5), (l_y + 5), l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_1__hO__xAllBinaryLayer(MineLayer__uget_viewPositionEventHandler(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(SecondaryPlayerQueueFactory__s_getInstance_0(), DropWeaponSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MineLayer__m_damage_2__pII%(this%, p_damage%, p_damageType%)
    Local l_damage%, l_damageType%
    l_damage = p_damage
    l_damageType = p_damageType
    MineLayer__uset_totalDamage(this, (jm_getInitDamage_0(this) + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MineLayer__m_getDamage_1__pI%(this%, p_damageType%)
    Local l_damageType%
    l_damageType = p_damageType
    SimpleWeaponLayer__m_getDamage_1__hI(this, l_damageType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getInitDamage_0(this)
    Return 0
    Return 0
End Function
Function MineLayer__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    SimpleWeaponLayer__m_setDestroyed_1__hZ(this, l_destroyed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDestroyed_0(this) <> 0) Then
        jm_removeListener_1__hO(MineLayer__uget_viewPositionEventHandler(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2e21838389b6a7dc "MineLayer"

