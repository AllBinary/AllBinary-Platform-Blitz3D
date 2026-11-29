; jpackage org.allbinary.game.rts.technology
; jclass DamageTechnology extends Object implements RTSInterface
; jfield DamageTechnology level maxLevel
Global DamageTechnology__sinit% = 0
Function DamageTechnology__clinit%()
    If (DamageTechnology__sinit <> 0) Then
        Return 0
    EndIf
    DamageTechnology__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DamageTechnology__initFields%(this%)
    Return 0
    Return 0
End Function
Function DamageTechnology__init_1%(this%, p_maxLevel%)
    Local l_maxLevel%
    l_maxLevel = p_maxLevel
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DamageTechnology__initFields(this)
    DamageTechnology__uset_maxLevel(this, l_maxLevel)
    Return 0
    Return 0
End Function
Function DamageTechnology__new_1%(p_maxLevel%)
    Local this%
    DamageTechnology__clinit()
    this = jnew(jcid_DamageTechnology, jsize_DamageTechnology)
    DamageTechnology__init_1(this, p_maxLevel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DamageTechnology__m_isCompleted_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DamageTechnology__m_getPercentComplete_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DamageTechnology__m_getLevel_0%(this%)
    Return DamageTechnology__uget_level(this)
    Return 0
    Return 0
End Function
Function DamageTechnology__m_getMaxLevel_0%(this%)
    Return DamageTechnology__uget_maxLevel(this)
    Return 0
    Return 0
End Function
Function DamageTechnology__m_getCost_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DamageTechnology__m_downgrade_0%(this%)
    Return 0
    Return 0
End Function
Function DamageTechnology__m_getDowngradeCost_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DamageTechnology__m_isDowngradeable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DamageTechnology__m_getUpgradeCost_0%(this%)
    Return (((jm_getLevel_0(this) * jm_getLevel_0(this))) * 1000)
    Return 0
    Return 0
End Function
Function DamageTechnology__m_isUpgradeable_0%(this%)
    If (jm_getLevel_0(this) < jm_getMaxLevel_0(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DamageTechnology__m_upgrade_0%(this%)
    Local l_unitTechnologySingletonFactory%
    DamageTechnology__uset_level(this, (DamageTechnology__uget_level(this) + 1))
    l_unitTechnologySingletonFactory = UnitTechnologySingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDamage_1__hI(l_unitTechnologySingletonFactory, (jm_getDamage_0(l_unitTechnologySingletonFactory) + ((jm_getLevel_0(this) * 100))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DamageTechnology__m_isSelfUpgradeable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

