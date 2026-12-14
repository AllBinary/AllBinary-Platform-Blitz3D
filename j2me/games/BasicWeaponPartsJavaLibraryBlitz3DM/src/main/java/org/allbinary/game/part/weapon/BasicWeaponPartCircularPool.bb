; jpackage org.allbinary.game.part.weapon
; jclass BasicWeaponPartCircularPool extends Object
; jfield BasicWeaponPartCircularPool basicWeaponPart
Global BasicWeaponPartCircularPool__sinit% = 0
Global BasicWeaponPartCircularPool__sv_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL% = 0
Function BasicWeaponPartCircularPool__sget_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL%()
    BasicWeaponPartCircularPool__clinit()
    Return BasicWeaponPartCircularPool__sv_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL
    Return 0
End Function
Function BasicWeaponPartCircularPool__sset_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL%(v%)
    BasicWeaponPartCircularPool__clinit()
    BasicWeaponPartCircularPool__sv_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL = v
    Return v
    Return 0
End Function
Function BasicWeaponPartCircularPool__clinit%()
    If (BasicWeaponPartCircularPool__sinit <> 0) Then
        Return 0
    EndIf
    BasicWeaponPartCircularPool__sinit = 1
    Object__clinit()
    BasicWeaponPartCircularPool__sv_NULL_BASIC_WEAPON_PART_CIRCULAR_POOL = BasicWeaponPartCircularPool__new_0()
    Return 0
    Return 0
End Function
Function BasicWeaponPartCircularPool__initFields%(this%)
    BasicWeaponPartCircularPool__uset_basicWeaponPart(this, BasicWeaponPart__sget_NULL_BASIC_WEAPON_PART())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeaponPartCircularPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicWeaponPartCircularPool__initFields(this)
    Return 0
End Function
Function BasicWeaponPartCircularPool__new_0%()
    Local this%
    BasicWeaponPartCircularPool__clinit()
    this = jnew(jcid_BasicWeaponPartCircularPool, jsize_BasicWeaponPartCircularPool)
    BasicWeaponPartCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicWeaponPartCircularPool__m_init_1__pO%(this%, p_basicWeaponPartFactoryInterface%)
    Local l_basicWeaponPartFactoryInterface%
    l_basicWeaponPartFactoryInterface = p_basicWeaponPartFactoryInterface
    BasicWeaponPartCircularPool__uset_basicWeaponPart(this, jm_getInstance_0(l_basicWeaponPartFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeaponPartCircularPool__m_getInstance_4__pOOOO%(this%, p_sourceLayerInterface%, p_weaponProperties%, p_scoreableInterface%, p_relativeRelationship%)
    Local l_sourceLayerInterface%, l_weaponProperties%, l_scoreableInterface%, l_relativeRelationship%
    l_sourceLayerInterface = p_sourceLayerInterface
    l_weaponProperties = p_weaponProperties
    l_scoreableInterface = p_scoreableInterface
    l_relativeRelationship = p_relativeRelationship
    jm_init_4__hOOOO__xAllBinaryLayer_WeaponProperties_ScoreableInterface_RelativeRelationship(BasicWeaponPartCircularPool__uget_basicWeaponPart(this), l_sourceLayerInterface, l_weaponProperties, l_scoreableInterface, l_relativeRelationship)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicWeaponPartCircularPool__uget_basicWeaponPart(this)
    Return 0
    Return 0
End Function

