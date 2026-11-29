; jpackage org.allbinary.game.ag.ai.scroller
; jclass RandomPatrolAI extends BasePatrolAI
; jfield RandomPatrolAI changedDirection
Global RandomPatrolAI__sinit% = 0
Function RandomPatrolAI__clinit%()
    If (RandomPatrolAI__sinit <> 0) Then
        Return 0
    EndIf
    RandomPatrolAI__sinit = 1
    BasePatrolAI__clinit()
    Return 0
    Return 0
End Function
Function RandomPatrolAI__initFields%(this%)
    RandomPatrolAI__uset_changedDirection(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RandomPatrolAI__init_3%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasePatrolAI__init_3(this, l_hashtable, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RandomPatrolAI__initFields(this)
    jm_updateRandomDistance_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RandomPatrolAI__new_3%(p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    RandomPatrolAI__clinit()
    this = jnew(jcid_RandomPatrolAI, jsize_RandomPatrolAI)
    RandomPatrolAI__init_3(this, p_hashtable, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RandomPatrolAI__m_updateRandomDistance_0%(this%)
    RandomPatrolAI__uset_currentDistance(this, jm_getAbsoluteNextInt_1__hI(MyRandomFactory__s_getInstance_0(), jm_intValue_0(RandomPatrolAI__uget_maxDistance(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RandomPatrolAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    BasePatrolAI__m_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasePatrolAI__m_processKeyAI_1__hU(this, RandomPatrolAI__uget_keyDirection(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (RandomPatrolAI__uget_changedDirection(this) <> 0) Then
        BasePatrolAI__m_processKeyAI_1__hI(this, Canvas__sget_KEY_NUM1())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateRandomDistance_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        RandomPatrolAI__uset_changedDirection(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function RandomPatrolAI__m_nextDirection_0%(this%)
    BasePatrolAI__m_nextDirection_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RandomPatrolAI__uset_changedDirection(this, 1)
    Return 0
    Return 0
End Function

