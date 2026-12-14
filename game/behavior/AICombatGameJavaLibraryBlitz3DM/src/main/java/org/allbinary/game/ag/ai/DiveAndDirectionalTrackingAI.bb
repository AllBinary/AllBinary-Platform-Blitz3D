; jpackage org.allbinary.game.ag.ai
; jclass DiveAndDirectionalTrackingAI extends BasicAI implements TrackingEventListenerInterface DestroyedEventListenerInterface
; jfield DiveAndDirectionalTrackingAI mathUtil directionFactory gameTickTimeDelayHelper timeDelayHelper list directionalInterface velocityInterface directionToKeyMap initialDropped diveP directionOfTarget MIN_DISTANCE lastTrackingLayerInterface artificialIntelligenceInterface aiVistor lastDirection
Global DiveAndDirectionalTrackingAI__sinit% = 0
Function DiveAndDirectionalTrackingAI__clinit%()
    If (DiveAndDirectionalTrackingAI__sinit <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__initFields%(this%)
    Local jt_0%, jt_1%
    DiveAndDirectionalTrackingAI__uset_mathUtil(this, MathUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_directionFactory(this, DirectionFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_timeDelayHelper(this, TimeDelayHelper__new_1(500))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(4)
    jr_aput(jt_0, 0, Canvas__sget_LEFT())
    jr_aput(jt_0, 1, Canvas__sget_DOWN())
    jr_aput(jt_0, 2, Canvas__sget_UP())
    jr_aput(jt_0, 3, Canvas__sget_RIGHT())
    DiveAndDirectionalTrackingAI__uset_directionToKeyMap(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_directionOfTarget(this, Direction__s_getInstance_1__hI(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_MIN_DISTANCE(this, 40)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_lastTrackingLayerInterface(this, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_lastDirection(this, jgetf_NO_DIRECTION(DirectionFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__init_4%(this%, p_ownerLayerInterface%, p_artificialIntelligenceInterface%, p_gameInput%, p_visitor%)
    Local l_ownerLayerInterface%, l_artificialIntelligenceInterface%, l_gameInput%, l_visitor%
    Local l_directionalCompositeInterface%, l_velocityInterfaceCompositeInterface%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_artificialIntelligenceInterface = p_artificialIntelligenceInterface
    l_gameInput = p_gameInput
    l_visitor = p_visitor
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__initFields(this)
    DiveAndDirectionalTrackingAI__uset_aiVistor(this, l_visitor)
    DiveAndDirectionalTrackingAI__uset_artificialIntelligenceInterface(this, l_artificialIntelligenceInterface)
    l_directionalCompositeInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_directionalInterface(this, jm_getDirectionalInterface_0(l_directionalCompositeInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_velocityInterfaceCompositeInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_velocityInterface(this, jm_getVelocityProperties_0(l_velocityInterfaceCompositeInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(DestroyedEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__new_4%(p_ownerLayerInterface%, p_artificialIntelligenceInterface%, p_gameInput%, p_visitor%)
    Local this%
    DiveAndDirectionalTrackingAI__clinit()
    this = jnew(jcid_DiveAndDirectionalTrackingAI, jsize_DiveAndDirectionalTrackingAI)
    DiveAndDirectionalTrackingAI__init_4(this, p_ownerLayerInterface, p_artificialIntelligenceInterface, p_gameInput, p_visitor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (jm_isBeyondTarget_0(this) <> 0) Then
        jm_init_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_zero_0(DiveAndDirectionalTrackingAI__uget_velocityInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (DiveAndDirectionalTrackingAI__uget_diveP(this) = 0) Then
        jm_target_1__hO__xAllBinaryLayerManager(this, l_allBinaryLayerManager)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_dive_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_attack_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_clear_0(DiveAndDirectionalTrackingAI__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_init_0%(this%)
    DiveAndDirectionalTrackingAI__uset_diveP(this, 0)
    DiveAndDirectionalTrackingAI__uset_directionOfTarget(this, jgetf_NOT_BORDERED_WITH(DirectionFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(TrackingEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_target_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_lastTrackingEvent%, l_layerInterface%, l_ownerLayerInterface%
    Local l_groupArray%, l_ownerGroupArray%, l_x%, l_y%, l_yDistance%, l_xDistance%, l_directionFactory%
    Local jt_0%, jt_1%, jt_2%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (jm_size_0(DiveAndDirectionalTrackingAI__uget_list(this)) = 0) Then
        Return 0
    EndIf
    l_lastTrackingEvent = jm_removeAt_1__hI(DiveAndDirectionalTrackingAI__uget_list(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiveAndDirectionalTrackingAI__uset_lastTrackingLayerInterface(this, jm_getLayerInterface_0(l_lastTrackingEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerInterface = DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface(this)
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_groupArray = jm_getGroupInterface_0(l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ownerGroupArray = jm_getGroupInterface_0(l_ownerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_groupArray = l_ownerGroupArray) Then
        Return 0
    EndIf
    l_x = jm_getXP_0(DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getYP_0(DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yDistance = ((jm_getYP_0(l_ownerLayerInterface) - l_y) - jm_getHeight_0(l_ownerLayerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xDistance = ((jm_getXP_0(l_ownerLayerInterface) - l_x) - jm_getWidth_0(l_ownerLayerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_directionFactory = DirectionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_abs_1__hI(DiveAndDirectionalTrackingAI__uget_mathUtil(this), l_yDistance) > jm_abs_1__hI(DiveAndDirectionalTrackingAI__uget_mathUtil(this), l_xDistance)) Then
        If (l_yDistance > DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE(this)) Then
            DiveAndDirectionalTrackingAI__uset_directionOfTarget(this, jgetf_UP(l_directionFactory))
        ElseIf (l_yDistance < (0 - DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE(this))) Then
            DiveAndDirectionalTrackingAI__uset_directionOfTarget(this, jgetf_DOWN(l_directionFactory))
        EndIf
    Else
        If (l_xDistance > DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE(this)) Then
            DiveAndDirectionalTrackingAI__uset_directionOfTarget(this, jgetf_LEFT(l_directionFactory))
        ElseIf (l_xDistance < (0 - DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE(this))) Then
            DiveAndDirectionalTrackingAI__uset_directionOfTarget(this, jgetf_RIGHT(l_directionFactory))
        EndIf
    EndIf
    jt_0 = (DiveAndDirectionalTrackingAI__uget_initialDropped(this) = 0)
    If jt_0 Then
        jt_0 = (DiveAndDirectionalTrackingAI__uget_directionOfTarget(this) <> jgetf_NOT_BORDERED_WITH(l_directionFactory))
    EndIf
    If jt_0 Then
        jm_drop_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (DiveAndDirectionalTrackingAI__uget_initialDropped(this) <> 0) Then
        jt_1 = (DiveAndDirectionalTrackingAI__uget_directionOfTarget(this) = jgetf_UP(l_directionFactory))
        If Not jt_1 Then
            jt_1 = (DiveAndDirectionalTrackingAI__uget_directionOfTarget(this) = jgetf_DOWN(l_directionFactory))
        EndIf
        If jt_1 Then
            jm_verticalTargeting_1__hI(this, l_x)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jt_2 = (DiveAndDirectionalTrackingAI__uget_directionOfTarget(this) = jgetf_LEFT(l_directionFactory))
            If Not jt_2 Then
                jt_2 = (DiveAndDirectionalTrackingAI__uget_directionOfTarget(this) = jgetf_RIGHT(l_directionFactory))
            EndIf
            If jt_2 Then
                jm_horizontalTargeting_1__hI(this, l_y)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_processAI_1__hO__xAllBinaryLayerManager(DiveAndDirectionalTrackingAI__uget_artificialIntelligenceInterface(this), l_allBinaryLayerManager)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_verticalTargeting_1__pI%(this%, p_x%)
    Local l_x%, l_ownerLayerInterface%, jt_0%
    l_x = p_x
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getXP_0(l_ownerLayerInterface) < l_x) Then
        jm_moveRight_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getXP_0(l_ownerLayerInterface) > l_x) Then
        jm_moveLeft_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_0 = (jm_getXP_0(l_ownerLayerInterface) > (l_x - 3))
    If jt_0 Then
        jt_0 = (jm_getXP_0(l_ownerLayerInterface) < (l_x + 3))
    EndIf
    If jt_0 Then
        jm_setDive_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_horizontalTargeting_1__pI%(this%, p_y%)
    Local l_y%, l_ownerLayerInterface%, jt_0%
    l_y = p_y
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getYP_0(l_ownerLayerInterface) < l_y) Then
        jm_moveDown_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getYP_0(l_ownerLayerInterface) > l_y) Then
        jm_moveUp_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_0 = (jm_getYP_0(l_ownerLayerInterface) > (l_y - 3))
    If jt_0 Then
        jt_0 = (jm_getYP_0(l_ownerLayerInterface) < (l_y + 3))
    EndIf
    If jt_0 Then
        jm_setDive_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_setDive_0%(this%)
    DiveAndDirectionalTrackingAI__uset_diveP(this, 1)
    jm_zero_0(DiveAndDirectionalTrackingAI__uget_velocityInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListener_1__hO(TrackingEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_moveRight_0%(this%)
    jm_setLastDirection_1__hU(this, jgetf_RIGHT(DiveAndDirectionalTrackingAI__uget_directionFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrameByDirection_1__hO(DiveAndDirectionalTrackingAI__uget_directionalInterface(this), DiveAndDirectionalTrackingAI__uget_lastDirection(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_visit_1__hO(DiveAndDirectionalTrackingAI__uget_aiVistor(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_moveLeft_0%(this%)
    jm_setLastDirection_1__hU(this, jgetf_LEFT(DiveAndDirectionalTrackingAI__uget_directionFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrameByDirection_1__hO(DiveAndDirectionalTrackingAI__uget_directionalInterface(this), DiveAndDirectionalTrackingAI__uget_lastDirection(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_visit_1__hO(DiveAndDirectionalTrackingAI__uget_aiVistor(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_moveDown_0%(this%)
    jm_setLastDirection_1__hU(this, jgetf_DOWN(DiveAndDirectionalTrackingAI__uget_directionFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrameByDirection_1__hO(DiveAndDirectionalTrackingAI__uget_directionalInterface(this), DiveAndDirectionalTrackingAI__uget_lastDirection(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_visit_1__hO(DiveAndDirectionalTrackingAI__uget_aiVistor(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_moveUp_0%(this%)
    jm_setLastDirection_1__hU(this, jgetf_UP(DiveAndDirectionalTrackingAI__uget_directionFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrameByDirection_1__hO(DiveAndDirectionalTrackingAI__uget_directionalInterface(this), DiveAndDirectionalTrackingAI__uget_lastDirection(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_visit_1__hO(DiveAndDirectionalTrackingAI__uget_aiVistor(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_dive_0%(this%)
    jm_setFrameByDirection_1__hO(DiveAndDirectionalTrackingAI__uget_directionalInterface(this), DiveAndDirectionalTrackingAI__uget_directionOfTarget(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_visit_1__hO(DiveAndDirectionalTrackingAI__uget_aiVistor(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_attack_0%(this%)
    BasicAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_NUM1())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_drop_0%(this%)
    If (jm_isTime_1__hL(DiveAndDirectionalTrackingAI__uget_timeDelayHelper(this), jgetf_startTime(DiveAndDirectionalTrackingAI__uget_gameTickTimeDelayHelper(this))) <> 0) Then
        DiveAndDirectionalTrackingAI__uset_initialDropped(this, 1)
        jm_visit_1__hO(DiveAndDirectionalTrackingAI__uget_aiVistor(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_isBeyondTarget_0%(this%)
    If (DiveAndDirectionalTrackingAI__uget_directionOfTarget(this) = jgetf_DOWN(DiveAndDirectionalTrackingAI__uget_directionFactory(this))) Then
        If (jm_getYP_0(jm_getOwnerLayerInterface_0(this)) > (jm_getYP_0(DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface(this)) + DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE(this))) Then
            Return 1
        Else
            Return 0
        EndIf
    ElseIf (DiveAndDirectionalTrackingAI__uget_directionOfTarget(this) = jgetf_UP(DiveAndDirectionalTrackingAI__uget_directionFactory(this))) Then
        If (jm_getYP_0(jm_getOwnerLayerInterface_0(this)) < (jm_getYP_0(DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface(this)) + DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE(this))) Then
            Return 1
        Else
            Return 0
        EndIf
    ElseIf (DiveAndDirectionalTrackingAI__uget_directionOfTarget(this) = jgetf_RIGHT(DiveAndDirectionalTrackingAI__uget_directionFactory(this))) Then
        If (jm_getXP_0(jm_getOwnerLayerInterface_0(this)) > (jm_getXP_0(DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface(this)) + DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE(this))) Then
            Return 1
        Else
            Return 0
        EndIf
    ElseIf (DiveAndDirectionalTrackingAI__uget_directionOfTarget(this) = jgetf_LEFT(DiveAndDirectionalTrackingAI__uget_directionFactory(this))) Then
        If (jm_getXP_0(jm_getOwnerLayerInterface_0(this)) < (jm_getXP_0(DiveAndDirectionalTrackingAI__uget_lastTrackingLayerInterface(this)) + DiveAndDirectionalTrackingAI__uget_MIN_DISTANCE(this))) Then
            Return 1
        Else
            Return 0
        EndIf
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_onMovement_1__pO%(this%, p_trackingEvent%)
    Local l_trackingEvent%
    l_trackingEvent = p_trackingEvent
    jm_add_1__hO__xTrackingEvent(DiveAndDirectionalTrackingAI__uget_list(this), l_trackingEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_onDestroyed_1__pO%(this%, p_destroyedEvent%)
    Local l_destroyedEvent%
    l_destroyedEvent = p_destroyedEvent
    If (jm_getOwnerLayerInterface_0(this) = jm_getLayerInterface_0(l_destroyedEvent)) Then
        jm_removeListener_1__hO(TrackingEventHandler__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeListener_1__hO(DestroyedEventHandler__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_setLastDirection_1__pO%(this%, p_lastDirection%)
    Local l_lastDirection%, l_value%
    l_lastDirection = p_lastDirection
    DiveAndDirectionalTrackingAI__uset_lastDirection(this, l_lastDirection)
    l_value = jm_getValue_0(jm_getLastDirection_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_value < 4) Then
        BasicAI__m_setLastKey_1__hI(this, jr_aget(DiveAndDirectionalTrackingAI__uget_directionToKeyMap(this), l_value))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_setLastKey_1__pI%(this%, p_lastKey%)
    Local l_lastKey%
    l_lastKey = p_lastKey
    BasicAI__m_setLastKey_1__hI(this, l_lastKey)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getLastKey_0(this) = Canvas__sget_LEFT()) Then
        DiveAndDirectionalTrackingAI__uset_lastDirection(this, jgetf_LEFT(DirectionFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_getLastKey_0(this) = Canvas__sget_DOWN()) Then
        DiveAndDirectionalTrackingAI__uset_lastDirection(this, jgetf_DOWN(DirectionFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_getLastKey_0(this) = Canvas__sget_UP()) Then
        DiveAndDirectionalTrackingAI__uset_lastDirection(this, jgetf_UP(DirectionFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_getLastKey_0(this) = Canvas__sget_RIGHT()) Then
        DiveAndDirectionalTrackingAI__uset_lastDirection(this, jgetf_RIGHT(DirectionFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_getLastDirection_0%(this%)
    Return DiveAndDirectionalTrackingAI__uget_lastDirection(this)
    Return 0
    Return 0
End Function
Function DiveAndDirectionalTrackingAI__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, BasicAI__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_47ef717360b3e0bd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), jm_getLastDirection_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_47ef717360b3e0bd " LastDirection: "

