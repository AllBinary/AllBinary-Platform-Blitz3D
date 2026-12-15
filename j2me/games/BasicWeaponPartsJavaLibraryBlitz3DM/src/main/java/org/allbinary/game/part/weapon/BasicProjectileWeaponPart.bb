; jpackage org.allbinary.game.part.weapon
; jclass BasicProjectileWeaponPart extends BasicWeaponPart
; jfield BasicProjectileWeaponPart weaponLayerCircularStaticPool
Global BasicProjectileWeaponPart__sinit% = 0
Function BasicProjectileWeaponPart__clinit%()
    If (BasicProjectileWeaponPart__sinit <> 0) Then
        Return 0
    EndIf
    BasicProjectileWeaponPart__sinit = 1
    BasicWeaponPart__clinit()
    Return 0
    Return 0
End Function
Function BasicProjectileWeaponPart__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicProjectileWeaponPart__s_createBasicProjectileWeaponPart_2__pOO%(p_animationInterface%, p_weaponLayerCircularStaticPool%)
    Local l_animationInterface%, l_weaponLayerCircularStaticPool%
    BasicProjectileWeaponPart__clinit()
    l_animationInterface = p_animationInterface
    l_weaponLayerCircularStaticPool = p_weaponLayerCircularStaticPool
    Return BasicProjectileWeaponPart__new_6(l_animationInterface, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER(), l_weaponLayerCircularStaticPool, WeaponProperties__sget_NULL_WEAPON_PROPERTIES(), NoScoreable__s_getInstance_0(), RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP())
    Return 0
    Return 0
End Function
Function BasicProjectileWeaponPart__init_6%(this%, p_animationInterface%, p_sourceLayerInterface%, p_weaponLayerCircularStaticPool%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
    Local l_animationInterface%, l_sourceLayerInterface%, l_weaponLayerCircularStaticPool%, l_weaponProperties%
    Local l_scoreableInterface%, l_relativeRelationship%
    l_animationInterface = p_animationInterface
    l_sourceLayerInterface = p_sourceLayerInterface
    l_weaponLayerCircularStaticPool = p_weaponLayerCircularStaticPool
    l_weaponProperties = p_weaponProperties
    l_scoreableInterface = p_scoreableInterface
    l_relativeRelationship = p_relativeRelationship
    BasicWeaponPart__init_5(this, l_animationInterface, l_sourceLayerInterface, l_weaponProperties, l_scoreableInterface, l_relativeRelationship)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicProjectileWeaponPart__initFields(this)
    BasicProjectileWeaponPart__uset_weaponLayerCircularStaticPool(this, l_weaponLayerCircularStaticPool)
    Return 0
    Return 0
End Function
Function BasicProjectileWeaponPart__new_6%(p_animationInterface%, p_sourceLayerInterface%, p_weaponLayerCircularStaticPool%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
    Local this%
    BasicProjectileWeaponPart__clinit()
    this = jnew(jcid_BasicProjectileWeaponPart, jsize_BasicProjectileWeaponPart)
    BasicProjectileWeaponPart__init_6(this, p_animationInterface, p_sourceLayerInterface, p_weaponLayerCircularStaticPool, p_weaponProperties, p_scoreableInterface, p_relativeRelationship)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicProjectileWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface%(this%, p_allbinaryLayerManager%, p_angle%, p_otherAngle%, p_weaponProperties%, p_scoreableInterface%)
    Local l_allbinaryLayerManager%, l_angle%, l_otherAngle%, l_weaponProperties%, l_scoreableInterface%
    Local l_weaponLayer%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_weaponProperties = p_weaponProperties
    l_scoreableInterface = p_scoreableInterface
    l_weaponLayer = jm_getInstanceWeaponLayer_8__hUIIIIIOO(BasicProjectileWeaponPart__uget_weaponLayerCircularStaticPool(this), jm_getOwnerLayerInterface_0(this), jm_getX_0(BasicProjectileWeaponPart__uget_relativeRelationship(this)), jm_getY_0(BasicProjectileWeaponPart__uget_relativeRelationship(this)), jm_getZ_0(BasicProjectileWeaponPart__uget_relativeRelationship(this)), l_angle, l_otherAngle, l_weaponProperties, l_scoreableInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hO__xWeaponLayer(l_allbinaryLayerManager, l_weaponLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

