; jpackage org.allbinary.game.ag.ai.scroller
; jclass PacePatrolAI extends BasePatrolAI implements TrackingEventListenerInterface
; jfield PacePatrolAI trackingList firingDistance isFollowLimitedByTerrain
Global PacePatrolAI__sinit% = 0
Function PacePatrolAI__clinit%()
    If (PacePatrolAI__sinit <> 0) Then
        Return 0
    EndIf
    PacePatrolAI__sinit = 1
    BasePatrolAI__clinit()
    Return 0
    Return 0
End Function
Function PacePatrolAI__initFields%(this%)
    PacePatrolAI__uset_isFollowLimitedByTerrain(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PacePatrolAI__init_3%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasePatrolAI__init_3(this, l_hashtable, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PacePatrolAI__initFields(this)
    jm_addListenerInterface_1__hO(TrackingEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PacePatrolAI__uset_trackingList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PacePatrolAI__new_3%(p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    PacePatrolAI__clinit()
    this = jnew(jcid_PacePatrolAI, jsize_PacePatrolAI)
    PacePatrolAI__init_3(this, p_hashtable, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PacePatrolAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_direction%, l_directionFactory%, jt_0%, jt_1%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_direction = jm_setFiringDirectionForTargetIfInRange_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_directionFactory = DirectionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_direction = jgetf_LEFT(l_directionFactory)) Then
        jt_0 = (PacePatrolAI__uget_lastKeyDirection(this) <> PacePatrolAI__uget_keyDirection(this))
        If Not jt_0 Then
            jt_0 = (PacePatrolAI__uget_isFollowLimitedByTerrain(this) = 0)
        EndIf
        If jt_0 Then
            BasePatrolAI__m_processKeyAI_1__hU(this, Canvas__sget_LEFT())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        PacePatrolAI__uset_keyDirection(this, Canvas__sget_LEFT())
        PacePatrolAI__uset_lastKeyDirection(this, PacePatrolAI__uget_keyDirection(this))
        PacePatrolAI__uset_xTotalDistance(this, 0)
        BasePatrolAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_NUM1())
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_direction = jgetf_RIGHT(l_directionFactory)) Then
        jt_1 = (PacePatrolAI__uget_lastKeyDirection(this) <> PacePatrolAI__uget_keyDirection(this))
        If Not jt_1 Then
            jt_1 = (PacePatrolAI__uget_isFollowLimitedByTerrain(this) = 0)
        EndIf
        If jt_1 Then
            BasePatrolAI__m_processKeyAI_1__hU(this, Canvas__sget_RIGHT())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        PacePatrolAI__uset_keyDirection(this, Canvas__sget_RIGHT())
        PacePatrolAI__uset_lastKeyDirection(this, PacePatrolAI__uget_keyDirection(this))
        PacePatrolAI__uset_xTotalDistance(this, 0)
        BasePatrolAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_NUM1())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        BasePatrolAI__m_processKeyAI_1__hU(this, PacePatrolAI__uget_keyDirection(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PacePatrolAI__m_setFiringDirectionForTargetIfInRange_0%(this%)
    Local l_directionFactory%, l_ownerLayerInterface%, l_direction%, l_lastTrackingEvent%, l_lastTrackingLayerInterface%
    Local l_directionCompositeInterface%, l_size%, l_index%, jfirst_N79412%, l_x%, l_y%, l_yDistance%
    Local l_xDistance%, l_absXDistance%, l_absYDistance%, jt_0%, jt_1%
    l_directionFactory = DirectionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_direction = jgetf_NOT_BORDERED_WITH(l_directionFactory)
    l_lastTrackingEvent = 0
    l_lastTrackingLayerInterface = 0
    l_directionCompositeInterface = 0
    l_size = jm_size_0(PacePatrolAI__uget_trackingList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N79412 = 1
    Repeat
        If (Not jfirst_N79412) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N79412 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_lastTrackingEvent = jm_get_1__hI(PacePatrolAI__uget_trackingList(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_lastTrackingLayerInterface = jm_getLayerInterface_0(l_lastTrackingEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_x = jm_getXP_0(l_lastTrackingLayerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = jm_getYP_0(l_lastTrackingLayerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_yDistance = ((jm_getYP_0(l_ownerLayerInterface) - l_y) - jm_getHeight_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_xDistance = ((jm_getXP_0(l_ownerLayerInterface) - l_x) - jm_getWidth_0(l_ownerLayerInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_absXDistance = jr_iabs(l_xDistance)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_absYDistance = jr_iabs(l_yDistance)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_absYDistance <= 100) Then
            If (l_absXDistance < jidiv(PacePatrolAI__u_getFiringDistance_0(this), 2)) Then
                l_directionCompositeInterface = jm_getOwnerLayerInterface_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jt_0 = (l_xDistance < 0)
                If jt_0 Then
                    jt_0 = (jm_getDirection_0(l_directionCompositeInterface) = jgetf_RIGHT(l_directionFactory))
                EndIf
                If jt_0 Then
                    l_direction = jgetf_RIGHT(l_directionFactory)
                Else
                    jt_1 = (l_xDistance > 0)
                    If jt_1 Then
                        jt_1 = (jm_getDirection_0(l_directionCompositeInterface) = jgetf_LEFT(l_directionFactory))
                    EndIf
                    If jt_1 Then
                        l_direction = jgetf_LEFT(l_directionFactory)
                    EndIf
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_direction
    Return 0
    Return 0
End Function
Function PacePatrolAI__m_disable_0%(this%)
    Return 0
    Return 0
End Function
Function PacePatrolAI__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PacePatrolAI__m_onMovement_1__pO%(this%, p_trackingEvent%)
    Local l_trackingEvent%
    l_trackingEvent = p_trackingEvent
    jm_clear_0(PacePatrolAI__uget_trackingList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xTrackingEvent(PacePatrolAI__uget_trackingList(this), l_trackingEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PacePatrolAI__m_getFiringDistance_0%(this%)
    Return PacePatrolAI__uget_firingDistance(this)
    Return 0
    Return 0
End Function
Function PacePatrolAI__m_setFiringDistance_1__pI%(this%, p_firingDistance%)
    Local l_firingDistance%
    l_firingDistance = p_firingDistance
    PacePatrolAI__uset_firingDistance(this, l_firingDistance)
    Return 0
    Return 0
End Function

