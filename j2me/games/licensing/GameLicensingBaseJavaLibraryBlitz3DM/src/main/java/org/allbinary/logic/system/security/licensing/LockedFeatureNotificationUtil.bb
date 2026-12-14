; jpackage org.allbinary.logic.system.security.licensing
; jclass LockedFeatureNotificationUtil extends Object
; jfield LockedFeatureNotificationUtil gameNotificationEvent
Global LockedFeatureNotificationUtil__sinit% = 0
Global LockedFeatureNotificationUtil__sv_instance% = 0
Function LockedFeatureNotificationUtil__sget_instance%()
    LockedFeatureNotificationUtil__clinit()
    Return LockedFeatureNotificationUtil__sv_instance
    Return 0
End Function
Function LockedFeatureNotificationUtil__sset_instance%(v%)
    LockedFeatureNotificationUtil__clinit()
    LockedFeatureNotificationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LockedFeatureNotificationUtil__clinit%()
    If (LockedFeatureNotificationUtil__sinit <> 0) Then
        Return 0
    EndIf
    LockedFeatureNotificationUtil__sinit = 1
    Object__clinit()
    LockedFeatureNotificationUtil__sv_instance = LockedFeatureNotificationUtil__new_0()
    Return 0
    Return 0
End Function
Function LockedFeatureNotificationUtil__initFields%(this%)
    LockedFeatureNotificationUtil__uset_gameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_LOCKED(LicenseStrings__s_getInstance_0()), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 3), jgetf_RED(BasicColorFactory__s_getInstance_0()), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LockedFeatureNotificationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LockedFeatureNotificationUtil__initFields(this)
    Return 0
End Function
Function LockedFeatureNotificationUtil__new_0%()
    Local this%
    LockedFeatureNotificationUtil__clinit()
    this = jnew(jcid_LockedFeatureNotificationUtil, jsize_LockedFeatureNotificationUtil)
    LockedFeatureNotificationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LockedFeatureNotificationUtil__s_getInstance_0%()
    LockedFeatureNotificationUtil__clinit()
    Return LockedFeatureNotificationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LockedFeatureNotificationUtil__m_fire_0%(this%)
    jm_add_1__hU(PrimaryPlayerQueueFactory__s_getInstance_0(), ErrorSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), LockedFeatureNotificationUtil__uget_gameNotificationEvent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LockedFeatureNotificationUtil__m_fireWithColor_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    jm_add_1__hU(PrimaryPlayerQueueFactory__s_getInstance_0(), ErrorSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO__xBasicColor(LockedFeatureNotificationUtil__uget_gameNotificationEvent(this), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), LockedFeatureNotificationUtil__uget_gameNotificationEvent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

