; jpackage org.allbinary.game.ag.ai.scroller
; jclass HorizontalScreenPatrolAI extends BasicAI
; jfield HorizontalScreenPatrolAI keyDirection displayInfoSingleton firingX firedIndex MAX_FIRE timeDelayHelper secondaryPlayerQueue sound
Global HorizontalScreenPatrolAI__sinit% = 0
Global HorizontalScreenPatrolAI__sv_SOUND% = 0
Function HorizontalScreenPatrolAI__sget_SOUND%()
    HorizontalScreenPatrolAI__clinit()
    Return HorizontalScreenPatrolAI__sv_SOUND
    Return 0
End Function
Function HorizontalScreenPatrolAI__sset_SOUND%(v%)
    HorizontalScreenPatrolAI__clinit()
    HorizontalScreenPatrolAI__sv_SOUND = v
    Return v
    Return 0
End Function
Function HorizontalScreenPatrolAI__clinit%()
    If (HorizontalScreenPatrolAI__sinit <> 0) Then
        Return 0
    EndIf
    HorizontalScreenPatrolAI__sinit = 1
    BasicAI__clinit()
    HorizontalScreenPatrolAI__sv_SOUND = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 433)
    Return 0
    Return 0
End Function
Function HorizontalScreenPatrolAI__initFields%(this%)
    HorizontalScreenPatrolAI__uset_keyDirection(this, Canvas__sget_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontalScreenPatrolAI__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontalScreenPatrolAI__uset_firingX(this, jm_getLastHalfWidth_0(HorizontalScreenPatrolAI__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontalScreenPatrolAI__uset_firedIndex(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontalScreenPatrolAI__uset_MAX_FIRE(this, 28)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontalScreenPatrolAI__uset_timeDelayHelper(this, TimeDelayHelper__new_1(240))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontalScreenPatrolAI__uset_secondaryPlayerQueue(this, SecondaryPlayerQueueFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HorizontalScreenPatrolAI__init_3%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HorizontalScreenPatrolAI__initFields(this)
    HorizontalScreenPatrolAI__uset_sound(this, jm_get_1__hO(l_hashtable, HorizontalScreenPatrolAI__sget_SOUND()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (HorizontalScreenPatrolAI__uget_sound(this) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_059b6a5a33fdc6c3)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HorizontalScreenPatrolAI__new_3%(p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    HorizontalScreenPatrolAI__clinit()
    this = jnew(jcid_HorizontalScreenPatrolAI, jsize_HorizontalScreenPatrolAI)
    HorizontalScreenPatrolAI__init_3(this, p_hashtable, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HorizontalScreenPatrolAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_layerInterface%, l_currentOwnerLayerX%, l_y%, jt_0%, l_gameLayerManager%
    Local l_FIRE%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    BasicAI__m_processKeyAI_1__hI(this, HorizontalScreenPatrolAI__uget_keyDirection(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isTimeTNT_0(HorizontalScreenPatrolAI__uget_timeDelayHelper(this)) <> 0) Then
        l_layerInterface = jm_getOwnerLayerInterface_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_currentOwnerLayerX = jm_getXP_0(l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_currentOwnerLayerX < (0 - jm_getWidth_0(l_layerInterface))) Then
            l_y = jm_getAbsoluteNextIntAllowZero_1__hI(MyRandomFactory__s_getInstance_0(), 50)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setPosition_3__hIII(l_layerInterface, ((jm_getLastWidth_0(HorizontalScreenPatrolAI__uget_displayInfoSingleton(this)) + jm_getWidth_0(l_layerInterface)) + 50), l_y, jm_getZP_0(l_layerInterface))
            If (jexc <> 0) Then
                Return 0
            EndIf
            HorizontalScreenPatrolAI__uset_firedIndex(this, 0)
            HorizontalScreenPatrolAI__uset_firingX(this, (jm_getLastHalfWidth_0(HorizontalScreenPatrolAI__uget_displayInfoSingleton(this)) + jm_getNextInt_1__hI(MyRandomFactory__s_getInstance_0(), jm_getLastHalfWidth_0(HorizontalScreenPatrolAI__uget_displayInfoSingleton(this)))))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hO(HorizontalScreenPatrolAI__uget_secondaryPlayerQueue(this), HorizontalScreenPatrolAI__uget_sound(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jt_0 = (l_currentOwnerLayerX < HorizontalScreenPatrolAI__uget_firingX(this))
        If jt_0 Then
            jt_0 = (l_currentOwnerLayerX > (0 - jm_getWidth_0(l_layerInterface)))
        EndIf
        If jt_0 Then
            BasicAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_NUM1())
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_gameLayerManager = l_allBinaryLayerManager
            l_FIRE = jishr(((jm_getCurrentLevel_0(jm_getGameInfo_0(l_gameLayerManager)) + 12)), 2)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_FIRE > HorizontalScreenPatrolAI__uget_MAX_FIRE(this)) Then
                l_FIRE = HorizontalScreenPatrolAI__uget_MAX_FIRE(this)
            EndIf
            If (HorizontalScreenPatrolAI__uget_firedIndex(this) > l_FIRE) Then
                HorizontalScreenPatrolAI__uset_firedIndex(this, 0)
                HorizontalScreenPatrolAI__uset_firingX(this, Integer__sget_MIN_VALUE())
            EndIf
            HorizontalScreenPatrolAI__uset_firedIndex(this, (HorizontalScreenPatrolAI__uget_firedIndex(this) + 1))
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HorizontalScreenPatrolAI__m_nextDirection_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_059b6a5a33fdc6c3 "No Sound Provided!!"

