; jpackage org.allbinary.game.ag.ai.scroller
; jclass TimedFireAI extends BasicAI
; jfield TimedFireAI maxFireDelayTimeHelper delay
Global TimedFireAI__sinit% = 0
Global TimedFireAI__sv_TIME% = 0
Function TimedFireAI__sget_TIME%()
    TimedFireAI__clinit()
    Return TimedFireAI__sv_TIME
    Return 0
End Function
Function TimedFireAI__sset_TIME%(v%)
    TimedFireAI__clinit()
    TimedFireAI__sv_TIME = v
    Return v
    Return 0
End Function
Function TimedFireAI__clinit%()
    If (TimedFireAI__sinit <> 0) Then
        Return 0
    EndIf
    TimedFireAI__sinit = 1
    BasicAI__clinit()
    TimedFireAI__sv_TIME = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 1)
    Return 0
    Return 0
End Function
Function TimedFireAI__initFields%(this%)
    TimedFireAI__uset_maxFireDelayTimeHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimedFireAI__init_3%(this%, p_delay%, p_ownerLayerInterface%, p_gameInput%)
    Local l_delay%, l_ownerLayerInterface%, l_gameInput%
    l_delay = p_delay
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimedFireAI__initFields(this)
    TimedFireAI__uset_delay(this, l_delay)
    Return 0
    Return 0
End Function
Function TimedFireAI__new_3%(p_delay%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    TimedFireAI__clinit()
    this = jnew(jcid_TimedFireAI, jsize_TimedFireAI)
    TimedFireAI__init_3(this, p_delay, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimedFireAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_timeFiredInterface%, jt_0%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_timeFiredInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isTime_1__hL(TimedFireAI__uget_maxFireDelayTimeHelper(this), jgetf_startTime(GameTickTimeDelayHelperFactory__s_getInstance_0())) <> 0)
    If jt_0 Then
        jt_0 = ((jm_getLastFireTime_0(l_timeFiredInterface) + jgetf_delay(TimedFireAI__uget_maxFireDelayTimeHelper(this))) < jm_getStartTime_0(TimedFireAI__uget_maxFireDelayTimeHelper(this)))
    EndIf
    If jt_0 Then
        BasicAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_NUM1())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jsetf_delay(TimedFireAI__uget_maxFireDelayTimeHelper(this), TimedFireAI__uget_delay(this))
    EndIf
    Return 0
    Return 0
End Function

