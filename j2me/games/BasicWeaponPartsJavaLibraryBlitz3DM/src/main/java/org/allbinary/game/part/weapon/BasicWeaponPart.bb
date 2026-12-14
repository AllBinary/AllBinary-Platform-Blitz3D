; jpackage org.allbinary.game.part.weapon
; jclass BasicWeaponPart extends Object implements PartInterface SalvoInterface
; jfield BasicWeaponPart animationInterface ownerLayerInterface weaponProperties scoreableInterface relativeRelationship
Global BasicWeaponPart__sinit% = 0
Global BasicWeaponPart__sv_NULL_BASIC_WEAPON_PART% = 0
Function BasicWeaponPart__sget_NULL_BASIC_WEAPON_PART%()
    BasicWeaponPart__clinit()
    Return BasicWeaponPart__sv_NULL_BASIC_WEAPON_PART
    Return 0
End Function
Function BasicWeaponPart__sset_NULL_BASIC_WEAPON_PART%(v%)
    BasicWeaponPart__clinit()
    BasicWeaponPart__sv_NULL_BASIC_WEAPON_PART = v
    Return v
    Return 0
End Function
Function BasicWeaponPart__clinit%()
    If (BasicWeaponPart__sinit <> 0) Then
        Return 0
    EndIf
    BasicWeaponPart__sinit = 1
    Object__clinit()
    BasicWeaponPart__sv_NULL_BASIC_WEAPON_PART = BasicWeaponPart__s_createBasicWeaponPart_1__hU(jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    Return 0
    Return 0
End Function
Function BasicWeaponPart__initFields%(this%)
    BasicWeaponPart__uset_animationInterface(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeaponPart__uset_ownerLayerInterface(this, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeaponPart__uset_weaponProperties(this, WeaponProperties__sget_NULL_WEAPON_PROPERTIES())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeaponPart__uset_scoreableInterface(this, NoScoreable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeaponPart__uset_relativeRelationship(this, RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeaponPart__s_createBasicWeaponPart_1__pO%(p_animationInterface%)
    Local l_animationInterface%
    BasicWeaponPart__clinit()
    l_animationInterface = p_animationInterface
    Return BasicWeaponPart__new_5(l_animationInterface, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER(), WeaponProperties__sget_NULL_WEAPON_PROPERTIES(), NoScoreable__s_getInstance_0(), RelativeRelationship__sget_NULL_RELATIVE_RELATIONSHIP())
    Return 0
    Return 0
End Function
Function BasicWeaponPart__init_5%(this%, p_animationInterface%, p_sourceLayerInterface%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
    Local l_animationInterface%, l_sourceLayerInterface%, l_weaponProperties%, l_scoreableInterface%
    Local l_relativeRelationship%
    l_animationInterface = p_animationInterface
    l_sourceLayerInterface = p_sourceLayerInterface
    l_weaponProperties = p_weaponProperties
    l_scoreableInterface = p_scoreableInterface
    l_relativeRelationship = p_relativeRelationship
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeaponPart__initFields(this)
    jm_init_4__hOOOO__xAllBinaryLayer_WeaponProperties_ScoreableInterface_RelativeRelationship(this, l_sourceLayerInterface, l_weaponProperties, l_scoreableInterface, l_relativeRelationship)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAnimationInterface_1__hO__xAnimation(this, l_animationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeaponPart__new_5%(p_animationInterface%, p_sourceLayerInterface%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
    Local this%
    BasicWeaponPart__clinit()
    this = jnew(jcid_BasicWeaponPart, jsize_BasicWeaponPart)
    BasicWeaponPart__init_5(this, p_animationInterface, p_sourceLayerInterface, p_weaponProperties, p_scoreableInterface, p_relativeRelationship)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicWeaponPart__m_init_4__pOOOO%(this%, p_sourceLayerInterface%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
    Local l_sourceLayerInterface%, l_weaponProperties%, l_scoreableInterface%, l_relativeRelationship%
    l_sourceLayerInterface = p_sourceLayerInterface
    l_weaponProperties = p_weaponProperties
    l_scoreableInterface = p_scoreableInterface
    l_relativeRelationship = p_relativeRelationship
    jm_setOwnerLayerInterface_1__hO__xAllBinaryLayer(this, l_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWeaponProperties_1__hO__xWeaponProperties(this, l_weaponProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeaponPart__uset_scoreableInterface(this, l_scoreableInterface)
    BasicWeaponPart__uset_relativeRelationship(this, l_relativeRelationship)
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_process_3__pOII%(this%, p_allbinaryLayerManager%, p_angle%, p_otherAngle%)
    Local l_allbinaryLayerManager%, l_angle%, l_otherAngle%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    jm_processScore_5__hOIIOO(this, l_allbinaryLayerManager, l_angle, l_otherAngle, jm_getWeaponProperties_0(this), BasicWeaponPart__uget_scoreableInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_processScore_5__pOIIOO%(this%, p_allbinaryLayerManager%, p_angle%, p_otherAngle%, p_weaponProperties%, p_scoreableInterface%)
    Local l_allbinaryLayerManager%, l_angle%, l_otherAngle%, l_weaponProperties%, l_scoreableInterface%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_weaponProperties = p_weaponProperties
    l_scoreableInterface = p_scoreableInterface
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_getOwnerLayerInterface_0%(this%)
    Return BasicWeaponPart__uget_ownerLayerInterface(this)
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_setOwnerLayerInterface_1__pO%(this%, p_ownerLayerInterface%)
    Local l_ownerLayerInterface%
    l_ownerLayerInterface = p_ownerLayerInterface
    BasicWeaponPart__uset_ownerLayerInterface(this, l_ownerLayerInterface)
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_getAnimationInterface_0%(this%)
    Return BasicWeaponPart__uget_animationInterface(this)
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_setAnimationInterface_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    BasicWeaponPart__uset_animationInterface(this, l_animationInterface)
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%, l_viewX%, l_viewY%
    l_graphics = p_graphics
    l_viewPosition = jm_getViewPosition_0(jm_getOwnerLayerInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewX = jm_getX_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewY = jm_getY_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(BasicWeaponPart__uget_animationInterface(this), l_graphics, l_viewX, l_viewY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_getWeaponProperties_0%(this%)
    Return BasicWeaponPart__uget_weaponProperties(this)
    Return 0
    Return 0
End Function
Function BasicWeaponPart__m_setWeaponProperties_1__pO%(this%, p_weaponProperties%)
    Local l_weaponProperties%
    l_weaponProperties = p_weaponProperties
    BasicWeaponPart__uset_weaponProperties(this, l_weaponProperties)
    Return 0
    Return 0
End Function

