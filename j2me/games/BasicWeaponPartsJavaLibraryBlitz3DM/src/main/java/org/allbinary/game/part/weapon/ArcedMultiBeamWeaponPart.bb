; jpackage org.allbinary.game.part.weapon
; jclass ArcedMultiBeamWeaponPart extends BasicWeaponPart
; jfield ArcedMultiBeamWeaponPart weaponLayerCircularStaticPool total TOTAL_ANGLE
Global ArcedMultiBeamWeaponPart__sinit% = 0
Function ArcedMultiBeamWeaponPart__clinit%()
    If (ArcedMultiBeamWeaponPart__sinit <> 0) Then
        Return 0
    EndIf
    ArcedMultiBeamWeaponPart__sinit = 1
    BasicWeaponPart__clinit()
    Return 0
    Return 0
End Function
Function ArcedMultiBeamWeaponPart__initFields%(this%)
    ArcedMultiBeamWeaponPart__uset_TOTAL_ANGLE(this, jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ArcedMultiBeamWeaponPart__init_7%(this%, p_animationInterface%, p_sourceLayerInterface%, p_weaponLayerCircularStaticPool%, p_total%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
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
    ArcedMultiBeamWeaponPart__initFields(this)
    ArcedMultiBeamWeaponPart__uset_total(this, l_total)
    ArcedMultiBeamWeaponPart__uset_weaponLayerCircularStaticPool(this, l_weaponLayerCircularStaticPool)
    Return 0
    Return 0
End Function
Function ArcedMultiBeamWeaponPart__new_7%(p_animationInterface%, p_sourceLayerInterface%, p_weaponLayerCircularStaticPool%, p_total%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
    Local this%
    ArcedMultiBeamWeaponPart__clinit()
    this = jnew(jcid_ArcedMultiBeamWeaponPart, jsize_ArcedMultiBeamWeaponPart)
    ArcedMultiBeamWeaponPart__init_7(this, p_animationInterface, p_sourceLayerInterface, p_weaponLayerCircularStaticPool, p_total, p_weaponProperties, p_scoreableInterface, p_relativeRelationship)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ArcedMultiBeamWeaponPart__m_processScore_5__pOIIOO__xAllBinaryLayerManager_short_short_WeaponProperties_ScoreableInterface%(this%, p_allbinaryLayerManager%, p_angle%, p_otherAngle%, p_weaponProperties%, p_scoreableInterface%)
    Local l_allbinaryLayerManager%, l_angle%, l_otherAngle%, l_weaponProperties%, l_scoreableInterface%
    Local l_increment%, l_minAngle%, l_next%, l_weaponLayer%, l_index%, jfirst_N68501%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_weaponProperties = p_weaponProperties
    l_scoreableInterface = p_scoreableInterface
    l_increment = jr_i16((jidiv(((ArcedMultiBeamWeaponPart__uget_total(this) - 1)), ArcedMultiBeamWeaponPart__uget_TOTAL_ANGLE(this))))
    l_minAngle = jr_i16(((l_angle - (jishr(((l_increment * ArcedMultiBeamWeaponPart__uget_total(this))), 1)))))
    l_next = 0
    l_weaponLayer = 0
    l_index = 0
    jfirst_N68501 = 1
    Repeat
        If (Not jfirst_N68501) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68501 = 0
        If (Not (l_index < ArcedMultiBeamWeaponPart__uget_total(this))) Then
            Exit
        EndIf
        l_weaponLayer = jm_getInstanceWeaponLayer_8__hUIIIIIOO(ArcedMultiBeamWeaponPart__uget_weaponLayerCircularStaticPool(this), jm_getOwnerLayerInterface_0(this), jm_getX_0(ArcedMultiBeamWeaponPart__uget_relativeRelationship(this)), jm_getY_0(ArcedMultiBeamWeaponPart__uget_relativeRelationship(this)), 0, ((l_minAngle + l_increment)), l_otherAngle, l_weaponProperties, l_scoreableInterface)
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

