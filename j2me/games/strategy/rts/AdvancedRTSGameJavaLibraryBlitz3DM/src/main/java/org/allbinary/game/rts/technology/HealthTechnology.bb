; jpackage org.allbinary.game.rts.technology
; jclass HealthTechnology extends Object implements RTSInterface
; jfield HealthTechnology level maxLevel
Global HealthTechnology__sinit% = 0
Function HealthTechnology__clinit%()
    If (HealthTechnology__sinit <> 0) Then
        Return 0
    EndIf
    HealthTechnology__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HealthTechnology__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealthTechnology__init_1%(this%, p_maxLevel%)
    Local l_maxLevel%
    l_maxLevel = p_maxLevel
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthTechnology__initFields(this)
    HealthTechnology__uset_maxLevel(this, l_maxLevel)
    Return 0
    Return 0
End Function
Function HealthTechnology__new_1%(p_maxLevel%)
    Local this%
    HealthTechnology__clinit()
    this = jnew(jcid_HealthTechnology, jsize_HealthTechnology)
    HealthTechnology__init_1(this, p_maxLevel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthTechnology__m_isCompleted_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function HealthTechnology__m_getPercentComplete_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function HealthTechnology__m_getLevel_0%(this%)
    Return HealthTechnology__uget_level(this)
    Return 0
    Return 0
End Function
Function HealthTechnology__m_getMaxLevel_0%(this%)
    Return HealthTechnology__uget_maxLevel(this)
    Return 0
    Return 0
End Function
Function HealthTechnology__m_getCost_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function HealthTechnology__m_downgrade_0%(this%)
    Return 0
    Return 0
End Function
Function HealthTechnology__m_getDowngradeCost_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function HealthTechnology__m_isDowngradeable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function HealthTechnology__m_getUpgradeCost_0%(this%)
    Return (((jm_getLevel_0(this) * jm_getLevel_0(this))) * 1000)
    Return 0
    Return 0
End Function
Function HealthTechnology__m_isUpgradeable_0%(this%)
    If (jm_getLevel_0(this) < jm_getMaxLevel_0(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthTechnology__m_upgrade_0%(this%)
    Local l_unitTechnologySingletonFactory%
    HealthTechnology__uset_level(this, (HealthTechnology__uget_level(this) + 1))
    l_unitTechnologySingletonFactory = UnitTechnologySingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHealth_1__hI(l_unitTechnologySingletonFactory, (jm_getHealth_0(l_unitTechnologySingletonFactory) + ((jm_getLevel_0(this) * 100))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthTechnology__m_isSelfUpgradeable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

