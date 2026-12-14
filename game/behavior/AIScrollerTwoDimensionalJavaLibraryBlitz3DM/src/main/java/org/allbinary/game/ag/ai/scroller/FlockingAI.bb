; jpackage org.allbinary.game.ag.ai.scroller
; jclass FlockingAI extends BasicAI
; jfield FlockingAI allowedDistance
Global FlockingAI__sinit% = 0
Function FlockingAI__clinit%()
    If (FlockingAI__sinit <> 0) Then
        Return 0
    EndIf
    FlockingAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function FlockingAI__initFields%(this%)
    Return 0
    Return 0
End Function
Function FlockingAI__init_3%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%, l_allowedDistance%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlockingAI__initFields(this)
    l_allowedDistance = jm_get_1__hU(l_hashtable, BasePatrolAI__sget_MAX_DISTANCE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FlockingAI__uset_allowedDistance(this, jm_intValue_0(l_allowedDistance))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FlockingAI__new_3%(p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    FlockingAI__clinit()
    this = jnew(jcid_FlockingAI, jsize_FlockingAI)
    FlockingAI__init_3(this, p_hashtable, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FlockingAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_maxDistance%, l_farAllbinaryLayer%, l_groupLayerManagerListener%
    Local l_list%, l_size%, l_allBinaryLayer%, l_ownerLayerInterface%, l_index%, jfirst_N80907%
    Local l_distance%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_maxDistance = 0
    l_farAllbinaryLayer = AllBinaryLayer__sget_NULL_ALLBINARY_LAYER()
    l_groupLayerManagerListener = GroupLayerManagerListener__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_getList_1__hU(l_groupLayerManagerListener, jgetf_ENEMY(BasicGroupFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allBinaryLayer = 0
    l_ownerLayerInterface = 0
    l_index = 0
    jfirst_N80907 = 1
    Repeat
        If (Not jfirst_N80907) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N80907 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_allBinaryLayer = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getType_0(l_allBinaryLayer) <> WeaponLayer__s_getStaticType_0()) Then
            l_distance = jm_getXYDistance_1__hO__xAllBinaryLayer(this, l_allBinaryLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_distance > l_maxDistance) Then
                l_maxDistance = l_distance
                l_farAllbinaryLayer = l_allBinaryLayer
                If (l_distance > FlockingAI__uget_allowedDistance(this)) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_maxDistance > FlockingAI__uget_allowedDistance(this)) Then
        If (l_farAllbinaryLayer <> AllBinaryLayer__sget_NULL_ALLBINARY_LAYER()) Then
            l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_getXP_0(l_farAllbinaryLayer) < jm_getXP_0(l_ownerLayerInterface)) Then
                jm_processKeyAI_1__hU(this, Canvas__sget_LEFT())
                If (jexc <> 0) Then
                    Return 0
                EndIf
            ElseIf (jm_getXP_0(l_farAllbinaryLayer) > jm_getXP_0(l_ownerLayerInterface)) Then
                jm_processKeyAI_1__hU(this, Canvas__sget_RIGHT())
                If (jexc <> 0) Then
                    Return 0
                EndIf
            ElseIf (jm_getYP_0(l_farAllbinaryLayer) > jm_getYP_0(l_ownerLayerInterface)) Then
                jm_processKeyAI_1__hU(this, Canvas__sget_UP())
                If (jexc <> 0) Then
                    Return 0
                EndIf
            ElseIf (jm_getYP_0(l_farAllbinaryLayer) < jm_getYP_0(l_ownerLayerInterface)) Then
                jm_processKeyAI_1__hU(this, Canvas__sget_DOWN())
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function FlockingAI__m_getXYDistance_1__pO%(this%, p_allBinaryLayer%)
    Local l_allBinaryLayer%, l_ownerLayerInterface%, l_xTotalDistance%, l_yTotalDistance%, l_mathUtil%
    Local l_totalDistance%
    l_allBinaryLayer = p_allBinaryLayer
    l_ownerLayerInterface = jm_getOwnerLayerInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xTotalDistance = (((jm_getXP_0(l_allBinaryLayer) + jm_getHalfWidth_0(l_allBinaryLayer))) - ((jm_getXP_0(l_ownerLayerInterface) + jm_getHalfWidth_0(l_ownerLayerInterface))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yTotalDistance = (((jm_getYP_0(l_allBinaryLayer) + jm_getHalfHeight_0(l_allBinaryLayer))) - ((jm_getYP_0(l_ownerLayerInterface) + jm_getHalfHeight_0(l_ownerLayerInterface))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mathUtil = MathUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalDistance = (jm_abs_1__hI(l_mathUtil, l_xTotalDistance) + jm_abs_1__hI(l_mathUtil, l_yTotalDistance))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_totalDistance
    Return 0
    Return 0
End Function

