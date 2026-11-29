; jpackage org.allbinary.game.ag.ai.scroller
; jclass BasePatrolAI extends BasicAI
; jfield BasePatrolAI maxDistance currentDistance xTotalDistance lastKeyDirection keyDirection
Global BasePatrolAI__sinit% = 0
Global BasePatrolAI__sv_MAX_DISTANCE% = 0
Function BasePatrolAI__sget_MAX_DISTANCE%()
    BasePatrolAI__clinit()
    Return BasePatrolAI__sv_MAX_DISTANCE
    Return 0
End Function
Function BasePatrolAI__sset_MAX_DISTANCE%(v%)
    BasePatrolAI__clinit()
    BasePatrolAI__sv_MAX_DISTANCE = v
    Return v
    Return 0
End Function
Global BasePatrolAI__sv_DIRECTION_ARRAY% = 0
Function BasePatrolAI__sget_DIRECTION_ARRAY%()
    BasePatrolAI__clinit()
    Return BasePatrolAI__sv_DIRECTION_ARRAY
    Return 0
End Function
Function BasePatrolAI__sset_DIRECTION_ARRAY%(v%)
    BasePatrolAI__clinit()
    BasePatrolAI__sv_DIRECTION_ARRAY = v
    Return v
    Return 0
End Function
Global BasePatrolAI__sv_FIRING_DISTANCE% = 0
Function BasePatrolAI__sget_FIRING_DISTANCE%()
    BasePatrolAI__clinit()
    Return BasePatrolAI__sv_FIRING_DISTANCE
    Return 0
End Function
Function BasePatrolAI__sset_FIRING_DISTANCE%(v%)
    BasePatrolAI__clinit()
    BasePatrolAI__sv_FIRING_DISTANCE = v
    Return v
    Return 0
End Function
Global BasePatrolAI__sv_SPEED% = 0
Function BasePatrolAI__sget_SPEED%()
    BasePatrolAI__clinit()
    Return BasePatrolAI__sv_SPEED
    Return 0
End Function
Function BasePatrolAI__sset_SPEED%(v%)
    BasePatrolAI__clinit()
    BasePatrolAI__sv_SPEED = v
    Return v
    Return 0
End Function
Function BasePatrolAI__clinit%()
    If (BasePatrolAI__sinit <> 0) Then
        Return 0
    EndIf
    BasePatrolAI__sinit = 1
    BasicAI__clinit()
    BasePatrolAI__sv_MAX_DISTANCE = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 2)
    BasePatrolAI__sv_DIRECTION_ARRAY = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 3)
    BasePatrolAI__sv_FIRING_DISTANCE = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 4)
    BasePatrolAI__sv_SPEED = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 5)
    Return 0
    Return 0
End Function
Function BasePatrolAI__initFields%(this%)
    BasePatrolAI__uset_lastKeyDirection(this, Canvas__sget_RIGHT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasePatrolAI__uset_keyDirection(this, Canvas__sget_RIGHT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasePatrolAI__init_3%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasePatrolAI__initFields(this)
    BasePatrolAI__uset_maxDistance(this, jm_get_1__hO(l_hashtable, BasePatrolAI__sget_MAX_DISTANCE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasePatrolAI__uset_currentDistance(this, jm_intValue_0(BasePatrolAI__uget_maxDistance(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasePatrolAI__new_3%(p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    BasePatrolAI__clinit()
    this = jnew(jcid_BasePatrolAI, jsize_BasePatrolAI)
    BasePatrolAI__init_3(this, p_hashtable, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasePatrolAI__m_update_0%(this%)
    jm_updateTotalDistance_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_changeDirectionIfReachedPacingAreaMax_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasePatrolAI__m_updateTotalDistance_0%(this%)
    Local l_velocityInterfaceCompositeInterface%, l_velocityProperties%
    l_velocityInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_velocityProperties = jm_getVelocityProperties_0(l_velocityInterfaceCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasePatrolAI__uset_xTotalDistance(this, (BasePatrolAI__uget_xTotalDistance(this) + jm_getScaled_0(jm_getVelocityXBasicDecimalP_0(l_velocityProperties))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasePatrolAI__m_changeDirectionIfReachedPacingAreaMax_0%(this%)
    Local l_mathUtil%, l_totalDistance%
    l_mathUtil = MathUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalDistance = jm_abs_1__hI(l_mathUtil, BasePatrolAI__uget_xTotalDistance(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_totalDistance > BasePatrolAI__uget_currentDistance(this)) Then
        jm_nextDirection_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasePatrolAI__m_nextDirection_0%(this%)
    If (BasePatrolAI__uget_lastKeyDirection(this) = Canvas__sget_LEFT()) Then
        BasePatrolAI__uset_keyDirection(this, Canvas__sget_RIGHT())
        BasePatrolAI__uset_lastKeyDirection(this, BasePatrolAI__uget_keyDirection(this))
        BasePatrolAI__uset_xTotalDistance(this, 0)
    ElseIf (BasePatrolAI__uget_lastKeyDirection(this) = Canvas__sget_RIGHT()) Then
        BasePatrolAI__uset_keyDirection(this, Canvas__sget_LEFT())
        BasePatrolAI__uset_lastKeyDirection(this, BasePatrolAI__uget_keyDirection(this))
        BasePatrolAI__uset_xTotalDistance(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function BasePatrolAI__m_disable_0%(this%)
    Return 0
    Return 0
End Function

