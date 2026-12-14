; jpackage org.allbinary.game.layer.weapon
; jclass WeaponLayer extends MultiPlayerGameLayer implements TickableInterface
; jfield WeaponLayer animationInterface initAnimationInterface destroyedAnimationInterface sourceLayerInterface totalDamage initDamage destroyed scoreableInterface movement weaponProperties multiPlayerType collidableWeaponBehavior
Global WeaponLayer__sinit% = 0
Function WeaponLayer__clinit%()
    If (WeaponLayer__sinit <> 0) Then
        Return 0
    EndIf
    WeaponLayer__sinit = 1
    MultiPlayerGameLayer__clinit()
    Return 0
    Return 0
End Function
Function WeaponLayer__initFields%(this%)
    WeaponLayer__uset_animationInterface(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayer__uset_sourceLayerInterface(this, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayer__uset_destroyed(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayer__uset_scoreableInterface(this, NoScoreable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayer__uset_weaponProperties(this, WeaponProperties__sget_NULL_WEAPON_PROPERTIES())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayer__uset_collidableWeaponBehavior(this, CollidableWeaponBehavior__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__init_8%(this%, p_name%, p_remoteInfo%, p_multiPlayerType%, p_movement%, p_animationInterface%, p_destroyedAnimationInterface%, p_rectangle%, p_viewPosition%)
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
    MultiPlayerGameLayer__init_5(this, l_remoteInfo, jgetf_NONE_ARRAY(BasicGroupFactory__s_getInstance_0()), l_name, l_rectangle, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayer__initFields(this)
    WeaponLayer__uset_initAnimationInterface(this, l_animationInterface)
    jm_setAnimationInterface_1__hO__xAnimation(this, l_animationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayer__uset_destroyedAnimationInterface(this, l_destroyedAnimationInterface)
    WeaponLayer__uset_movement(this, l_movement)
    WeaponLayer__uset_multiPlayerType(this, l_multiPlayerType)
    Return 0
    Return 0
End Function
Function WeaponLayer__new_8%(p_name%, p_remoteInfo%, p_multiPlayerType%, p_movement%, p_animationInterface%, p_destroyedAnimationInterface%, p_rectangle%, p_viewPosition%)
    Local this%
    WeaponLayer__clinit()
    this = jnew(jcid_WeaponLayer, jsize_WeaponLayer)
    WeaponLayer__init_8(this, p_name, p_remoteInfo, p_multiPlayerType, p_movement, p_animationInterface, p_destroyedAnimationInterface, p_rectangle, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WeaponLayer__m_setCollidableInferface_1__pO%(this%, p_collidableInferface%)
    Local l_collidableInferface%
    l_collidableInferface = p_collidableInferface
    MultiPlayerGameLayer__m_setCollidableInferface_1__hO__xCollidableBaseBehavior(this, l_collidableInferface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayer__uset_collidableWeaponBehavior(this, jm_getCollidableInferface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__m_initXYZ_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    WeaponLayer__uset_x(this, l_x)
    WeaponLayer__uset_y(this, l_y)
    WeaponLayer__uset_z(this, l_z)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_init_5__pOIIOO%(this%, p_sourceLayerInterface%, p_angle%, p_otherAngle%, p_weaponProperties%, p_scoreable%)
    Local l_sourceLayerInterface%, l_angle%, l_otherAngle%, l_weaponProperties%, l_scoreable%
    l_sourceLayerInterface = p_sourceLayerInterface
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_weaponProperties = p_weaponProperties
    l_scoreable = p_scoreable
    jm_setWeaponPropertiesP_1__hO__xWeaponProperties(this, l_weaponProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setReadyForExplosion_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAnimationInterface_1__hO(this, jm_getInitAnimationInterfaceP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setOwnerLayerInterface_1__hO__xAllBinaryLayer(this, l_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hO__xAllBinaryLayer(WeaponLayer__uget_collidableWeaponBehavior(this), l_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGroupInterfaces_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_scoreable <> 0) Then
        WeaponLayer__uset_scoreableInterface(this, l_scoreable)
    EndIf
    WeaponLayer__uset_totalDamage(this, 0)
    WeaponLayer__uset_initDamage(this, jm_getDamage_0(l_weaponProperties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDestroyed_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_3__hUII(WeaponLayer__uget_movement(this), jm_getSpeed_0(l_weaponProperties), l_angle, l_otherAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__m_setGroupInterfaces_0%(this%)
    Local l_basicGroupFactory%
    l_basicGroupFactory = BasicGroupFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_aget(jm_getGroupInterface_0(WeaponLayer__uget_sourceLayerInterface(this)), 0) = jgetf_ENEMY(l_basicGroupFactory)) Then
        jm_setGroupInterface_1__hU(this, jgetf_ENEMY_ARRAY(l_basicGroupFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setGroupInterface_1__hU(this, jm_getGroupInterface_0(WeaponLayer__uget_sourceLayerInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, jt_0%, l_indexedAnimationInterface%, l_currentFrame%, l_collidableWeaponBehavior%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jt_0 = (jm_isExhausted_0(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_isDestroyed_0(this) = 0)
    EndIf
    If jt_0 Then
        If (jm_isReadyForExplosion_0(this) <> 0) Then
            l_indexedAnimationInterface = jm_getAnimationInterface_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_currentFrame = jm_getFrame_0(l_indexedAnimationInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_currentFrame < (jm_getAnimationSize_0(l_indexedAnimationInterface) - 1)) Then
                jm_nextFrame_0(l_indexedAnimationInterface)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_setDestroyed_1__hZ(this, 1)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            l_collidableWeaponBehavior = jm_getCollidableInferface_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_isCollided_0(l_collidableWeaponBehavior) <> 0) Then
                jm_setAnimationInterface_1__hO(this, WeaponLayer__uget_destroyedAnimationInterface(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_stop_0(jm_getMovement_0(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_setReadyForExplosion_1__hZ(this, 1)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_setDestroyed_1__hZ(this, 1)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    jm_process_1__hO(WeaponLayer__uget_movement(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayer__uset_totalDamage(this, (WeaponLayer__uget_totalDamage(this) + jm_getDissipation_0(WeaponLayer__uget_weaponProperties(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__m_isDestroyed_0%(this%)
    Return WeaponLayer__uget_destroyed(this)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_damage_2__pII%(this%, p_damage%, p_damageType%)
    Local l_damage%, l_damageType%
    l_damage = p_damage
    l_damageType = p_damageType
    WeaponLayer__uset_totalDamage(this, (WeaponLayer__uget_totalDamage(this) + (l_damage * l_damage)))
    Return 0
    Return 0
End Function
Function WeaponLayer__m_givePoints_1__pI%(this%, p_total%)
    Local l_total%
    l_total = p_total
    jm_addPoints_1__hI(WeaponLayer__uget_scoreableInterface(this), (jm_getCompetitionValue_0(GameConfigurationUtil__s_getInstance_0()) * l_total))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__m_isExhausted_0%(this%)
    Local jt_0%
    jt_0 = (WeaponLayer__uget_totalDamage(this) > jm_getInitDamage_0(this))
    If Not jt_0 Then
        jt_0 = (WeaponLayer__uget_totalDamage(this) < 0)
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getDamage_1__pI%(this%, p_damageType%)
    Local l_damageType%, l_total%
    l_damageType = p_damageType
    If (jm_isExhausted_0(this) = 0) Then
        l_total = (jm_getInitDamage_0(this) - WeaponLayer__uget_totalDamage(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_givePoints_1__hI(this, l_total)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_total
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function WeaponLayer__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    WeaponLayer__uset_destroyed(this, l_destroyed)
    If (jm_isDestroyed_0(this) <> 0) Then
        WeaponLayer__uset_scoreableInterface(this, NoScoreable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(DestroyedLayerProcessor__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getInitDamage_0%(this%)
    Return WeaponLayer__uget_initDamage(this)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_setAnimationInterface_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    WeaponLayer__uset_animationInterface(this, l_animationInterface)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getAnimationInterface_0%(this%)
    Return WeaponLayer__uget_animationInterface(this)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getInitAnimationInterfaceP_0%(this%)
    Return WeaponLayer__uget_initAnimationInterface(this)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_setInitAnimationInterfaceP_1__pO%(this%, p_initAnimationInterface%)
    Local l_initAnimationInterface%
    l_initAnimationInterface = p_initAnimationInterface
    WeaponLayer__uset_initAnimationInterface(this, l_initAnimationInterface)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getDestroyedAnimationInterface_0%(this%)
    Return WeaponLayer__uget_destroyedAnimationInterface(this)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getOwnerLayerInterface_0%(this%)
    Return WeaponLayer__uget_sourceLayerInterface(this)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_setOwnerLayerInterface_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    WeaponLayer__uset_sourceLayerInterface(this, l_sourceLayerInterface)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%
    l_graphics = p_graphics
    l_viewPosition = jm_getViewPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(WeaponLayer__uget_animationInterface(this), l_graphics, (jm_getX_0(l_viewPosition) - jm_getHalfWidth_0(this)), (jm_getY_0(l_viewPosition) - jm_getHalfHeight_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%
    l_graphics = p_graphics
    l_viewPosition = jm_getViewPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(WeaponLayer__uget_animationInterface(this), l_graphics, (jm_getX_0(l_viewPosition) - jm_getHalfWidth_0(this)), (jm_getY_0(l_viewPosition) - jm_getHalfHeight_0(this)), (jm_getZ_0(l_viewPosition) - jm_getHalfDepth_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getMovement_0%(this%)
    Return WeaponLayer__uget_movement(this)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_setMovement_1__pO%(this%, p_movement%)
    Local l_movement%
    l_movement = p_movement
    WeaponLayer__uset_movement(this, l_movement)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getType_0%(this%)
    Return WeaponLayer__s_getStaticType_0()
    Return 0
    Return 0
End Function
Function WeaponLayer__s_getStaticType_0%()
    WeaponLayer__clinit()
    Return 0
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getMultiPlayerType_0%(this%)
    Return WeaponLayer__uget_multiPlayerType(this)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_setWeaponPropertiesP_1__pO%(this%, p_weaponProperties%)
    Local l_weaponProperties%
    l_weaponProperties = p_weaponProperties
    WeaponLayer__uset_weaponProperties(this, l_weaponProperties)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_getWeaponPropertiesP_0%(this%)
    Return WeaponLayer__uget_weaponProperties(this)
    Return 0
    Return 0
End Function
Function WeaponLayer__m_implmentsTickableInterface_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function WeaponLayer__m_set_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    jm_set_1__hO__xGL(WeaponLayer__uget_initAnimationInterface(this), l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

