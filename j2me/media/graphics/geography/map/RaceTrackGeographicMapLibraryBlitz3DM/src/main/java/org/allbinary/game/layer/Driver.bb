; jpackage org.allbinary.game.layer
; jclass Driver extends Object
; jfield Driver turnSpeed trackPathSelectionSkill aggression
Global Driver__sinit% = 0
Global Driver__sv_NULL_DRIVER% = 0
Function Driver__sget_NULL_DRIVER%()
    Driver__clinit()
    Return Driver__sv_NULL_DRIVER
    Return 0
End Function
Function Driver__sset_NULL_DRIVER%(v%)
    Driver__clinit()
    Driver__sv_NULL_DRIVER = v
    Return v
    Return 0
End Function
Function Driver__clinit%()
    If (Driver__sinit <> 0) Then
        Return 0
    EndIf
    Driver__sinit = 1
    Object__clinit()
    Driver__sv_NULL_DRIVER = Driver__new_3(jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0), Aggression__new_3(jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0)))
    Return 0
    Return 0
End Function
Function Driver__initFields%(this%)
    Driver__uset_turnSpeed(this, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Driver__uset_trackPathSelectionSkill(this, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Driver__init_3%(this%, p_turnSpeed%, p_trackPathSelectionSkill%, p_aggression%)
    Local l_turnSpeed%, l_trackPathSelectionSkill%, l_aggression%
    l_turnSpeed = p_turnSpeed
    l_trackPathSelectionSkill = p_trackPathSelectionSkill
    l_aggression = p_aggression
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Driver__initFields(this)
    jm_setTurnSpeed_1__hO__xInteger(this, l_turnSpeed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTrackPathSelectionSkill_1__hO__xInteger(this, l_trackPathSelectionSkill)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Driver__uset_aggression(this, l_aggression)
    Return 0
    Return 0
End Function
Function Driver__new_3%(p_turnSpeed%, p_trackPathSelectionSkill%, p_aggression%)
    Local this%
    Driver__clinit()
    this = jnew(jcid_Driver, jsize_Driver)
    Driver__init_3(this, p_turnSpeed, p_trackPathSelectionSkill, p_aggression)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Driver__m_getTurnSpeed_0%(this%)
    Return Driver__uget_turnSpeed(this)
    Return 0
    Return 0
End Function
Function Driver__m_setTurnSpeed_1__pO%(this%, p_turnSpeed%)
    Local l_turnSpeed%
    l_turnSpeed = p_turnSpeed
    Driver__uset_turnSpeed(this, l_turnSpeed)
    Return 0
    Return 0
End Function
Function Driver__m_getTrackPathSelectionSkill_0%(this%)
    Return Driver__uget_trackPathSelectionSkill(this)
    Return 0
    Return 0
End Function
Function Driver__m_setTrackPathSelectionSkill_1__pO%(this%, p_trackPathSelectionSkill%)
    Local l_trackPathSelectionSkill%
    l_trackPathSelectionSkill = p_trackPathSelectionSkill
    Driver__uset_trackPathSelectionSkill(this, l_trackPathSelectionSkill)
    Return 0
    Return 0
End Function
Function Driver__m_getAggression_0%(this%)
    Return Driver__uget_aggression(this)
    Return 0
    Return 0
End Function
Function Driver__m_setAggression_1__pO%(this%, p_aggression%)
    Local l_aggression%
    l_aggression = p_aggression
    Driver__uset_aggression(this, l_aggression)
    Return 0
    Return 0
End Function

