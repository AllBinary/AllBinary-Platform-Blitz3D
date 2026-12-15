; jpackage org.allbinary.game.part.weapon
; jclass StraightMultiProjectileWeaponPart extends BasicWeaponPart
; jfield StraightMultiProjectileWeaponPart weaponLayerCircularStaticPool total noDecimalTrigTable
Global StraightMultiProjectileWeaponPart__sinit% = 0
Function StraightMultiProjectileWeaponPart__clinit%()
    If (StraightMultiProjectileWeaponPart__sinit <> 0) Then
        Return 0
    EndIf
    StraightMultiProjectileWeaponPart__sinit = 1
    BasicWeaponPart__clinit()
    Return 0
    Return 0
End Function
Function StraightMultiProjectileWeaponPart__initFields%(this%)
    StraightMultiProjectileWeaponPart__uset_noDecimalTrigTable(this, NoDecimalTrigTable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StraightMultiProjectileWeaponPart__s_createStraightMultiProjectileWeaponPart_2__pOO%(p_animationInterface%, p_weaponLayerCircularStaticPool%)
    Local l_animationInterface%, l_weaponLayerCircularStaticPool%
    StraightMultiProjectileWeaponPart__clinit()
    l_animationInterface = p_animationInterface
    l_weaponLayerCircularStaticPool = p_weaponLayerCircularStaticPool
    Return StraightMultiProjectileWeaponPart__new_7(l_animationInterface, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER(), l_weaponLayerCircularStaticPool, 2, WeaponProperties__sget_NULL_WEAPON_PROPERTIES(), NoScoreable__s_getInstance_0(), RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP())
    Return 0
    Return 0
End Function
Function StraightMultiProjectileWeaponPart__init_7%(this%, p_animationInterface%, p_sourceLayerInterface%, p_weaponLayerCircularStaticPool%, p_total%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
    Local l_animationInterface%, l_sourceLayerInterface%, l_weaponLayerCircularStaticPool%, l_total%
    Local l_weaponProperties%, l_scoreableInterface%, l_relativeRelationship%
    l_animationInterface = p_animationInterface
    l_sourceLayerInterface = p_sourceLayerInterface
    l_weaponLayerCircularStaticPool = p_weaponLayerCircularStaticPool
    l_total = p_total
    l_weaponProperties = p_weaponProperties
    l_scoreableInterface = p_scoreableInterface
    l_relativeRelationship = p_relativeRelationship
    BasicWeaponPart__init_5(this, l_animationInterface, l_sourceLayerInterface, l_weaponProperties, l_scoreableInterface, l_relativeRelationship)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StraightMultiProjectileWeaponPart__initFields(this)
    StraightMultiProjectileWeaponPart__uset_total(this, l_total)
    StraightMultiProjectileWeaponPart__uset_weaponLayerCircularStaticPool(this, l_weaponLayerCircularStaticPool)
    Return 0
    Return 0
End Function
Function StraightMultiProjectileWeaponPart__new_7%(p_animationInterface%, p_sourceLayerInterface%, p_weaponLayerCircularStaticPool%, p_total%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
    Local this%
    StraightMultiProjectileWeaponPart__clinit()
    this = jnew(jcid_StraightMultiProjectileWeaponPart, jsize_StraightMultiProjectileWeaponPart)
    StraightMultiProjectileWeaponPart__init_7(this, p_animationInterface, p_sourceLayerInterface, p_weaponLayerCircularStaticPool, p_total, p_weaponProperties, p_scoreableInterface, p_relativeRelationship)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StraightMultiProjectileWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface%(this%, p_allbinaryLayerManager%, p_angle%, p_otherAngle%, p_weaponProperties%, p_scoreableInterface%)
    Local l_allbinaryLayerManager%, l_angle%, l_otherAngle%, l_weaponProperties%, l_scoreableInterface%
    Local l_sourceLayerInterface%, l_reducedWidth%, l_halfWidth%, l_x%, l_y%, l_sine%, l_beamX%
    Local l_cosine%, l_beamY%, l_weaponLayer%, l_increment%, l_next%, l_index%, jfirst_N68965%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_weaponProperties = p_weaponProperties
    l_scoreableInterface = p_scoreableInterface
    l_sourceLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_reducedWidth = (jidiv((jm_getWidth_0(l_sourceLayerInterface) * 8), 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = (jishr(l_reducedWidth, 1))
    l_x = jm_getX_0(StraightMultiProjectileWeaponPart__uget_relativeRelationship(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getY_0(StraightMultiProjectileWeaponPart__uget_relativeRelationship(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sine = 0
    l_beamX = 0
    l_cosine = 0
    l_beamY = 0
    l_weaponLayer = 0
    l_increment = jidiv(l_reducedWidth, ((StraightMultiProjectileWeaponPart__uget_total(this) - 1)))
    l_next = (0 - l_halfWidth)
    l_index = 0
    jfirst_N68965 = 1
    Repeat
        If (Not jfirst_N68965) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68965 = 0
        If (Not (l_index < StraightMultiProjectileWeaponPart__uget_total(this))) Then
            Exit
        EndIf
        l_sine = ((l_next * jm_sin_1__hI(StraightMultiProjectileWeaponPart__uget_noDecimalTrigTable(this), l_angle)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_beamX = (jldiv(l_sine, jgetf_SCALE(StraightMultiProjectileWeaponPart__uget_noDecimalTrigTable(this))))
        l_cosine = ((l_next * jm_cos_1__hI(StraightMultiProjectileWeaponPart__uget_noDecimalTrigTable(this), l_angle)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_beamY = (0 - (jldiv(l_cosine, jgetf_SCALE(StraightMultiProjectileWeaponPart__uget_noDecimalTrigTable(this)))))
        l_weaponLayer = jm_getInstanceWeaponLayer_8__hOIIIIIOO__xAllBinaryLayer_int_int_int_int_int_WeaponProperties_ScoreableInterface(StraightMultiProjectileWeaponPart__uget_weaponLayerCircularStaticPool(this), l_sourceLayerInterface, (l_x + l_beamX), (l_y + l_beamY), 0, l_angle, l_otherAngle, l_weaponProperties, l_scoreableInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hO__xWeaponLayer(l_allbinaryLayerManager, l_weaponLayer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_next = (l_next + l_increment)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

