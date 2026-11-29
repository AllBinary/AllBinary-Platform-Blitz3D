; jpackage org.allbinary.game.rts.technology
; jclass RepairTechnology extends Object implements RTSInterface
; jfield RepairTechnology level maxLevel
Global RepairTechnology__sinit% = 0
Function RepairTechnology__clinit%()
    If (RepairTechnology__sinit <> 0) Then
        Return 0
    EndIf
    RepairTechnology__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RepairTechnology__initFields%(this%)
    Return 0
    Return 0
End Function
Function RepairTechnology__init_1%(this%, p_maxLevel%)
    Local l_maxLevel%
    l_maxLevel = p_maxLevel
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RepairTechnology__initFields(this)
    RepairTechnology__uset_maxLevel(this, l_maxLevel)
    Return 0
    Return 0
End Function
Function RepairTechnology__new_1%(p_maxLevel%)
    Local this%
    RepairTechnology__clinit()
    this = jnew(jcid_RepairTechnology, jsize_RepairTechnology)
    RepairTechnology__init_1(this, p_maxLevel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RepairTechnology__m_isCompleted_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RepairTechnology__m_getPercentComplete_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RepairTechnology__m_getLevel_0%(this%)
    Return RepairTechnology__uget_level(this)
    Return 0
    Return 0
End Function
Function RepairTechnology__m_getMaxLevel_0%(this%)
    Return RepairTechnology__uget_maxLevel(this)
    Return 0
    Return 0
End Function
Function RepairTechnology__m_getCost_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RepairTechnology__m_downgrade_0%(this%)
    Return 0
    Return 0
End Function
Function RepairTechnology__m_getDowngradeCost_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RepairTechnology__m_isDowngradeable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RepairTechnology__m_getUpgradeCost_0%(this%)
    Return (((jm_getLevel_0(this) * jm_getLevel_0(this))) * 1000)
    Return 0
    Return 0
End Function
Function RepairTechnology__m_isUpgradeable_0%(this%)
    If (jm_getLevel_0(this) < jm_getMaxLevel_0(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RepairTechnology__m_upgrade_0%(this%)
    Local l_unitTechnologySingletonFactory%
    RepairTechnology__uset_level(this, (RepairTechnology__uget_level(this) + 1))
    l_unitTechnologySingletonFactory = UnitTechnologySingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRepair_1__hI(l_unitTechnologySingletonFactory, (jm_getRepair_0(l_unitTechnologySingletonFactory) + ((jm_getLevel_0(this) * 10))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RepairTechnology__m_isSelfUpgradeable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

