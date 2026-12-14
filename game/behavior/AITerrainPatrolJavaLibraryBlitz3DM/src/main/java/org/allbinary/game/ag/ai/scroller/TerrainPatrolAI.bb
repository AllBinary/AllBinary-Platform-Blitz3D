; jpackage org.allbinary.game.ag.ai.scroller
; jclass TerrainPatrolAI extends PacePatrolAI
; jfield TerrainPatrolAI terrainEventListener DOWN CLIFF
Global TerrainPatrolAI__sinit% = 0
Function TerrainPatrolAI__clinit%()
    If (TerrainPatrolAI__sinit <> 0) Then
        Return 0
    EndIf
    TerrainPatrolAI__sinit = 1
    PacePatrolAI__clinit()
    Return 0
    Return 0
End Function
Function TerrainPatrolAI__initFields%(this%)
    TerrainPatrolAI__uset_terrainEventListener(this, TerrainEventListener__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TerrainPatrolAI__uset_DOWN(this, jgetf_DOWN(AngleFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TerrainPatrolAI__uset_CLIFF(this, BasicTerrainInfo__new_1(TerrainPatrolAI__uget_DOWN(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainPatrolAI__init_3%(this%, p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local l_hashtable%, l_ownerLayerInterface%, l_gameInput%
    l_hashtable = p_hashtable
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    PacePatrolAI__init_3(this, l_hashtable, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TerrainPatrolAI__initFields(this)
    jm_addListener_1__hO(TerrainEventHandler__s_getInstance_1__hO__xAllBinaryLayer(l_ownerLayerInterface), TerrainPatrolAI__uget_terrainEventListener(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onTerrainEvent_1__hU(TerrainPatrolAI__uget_terrainEventListener(this), jm_getNext_1__hO(TerrainEventCircularStaticPool__s_getInstance_0(), TerrainPatrolAI__uget_CLIFF(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainPatrolAI__new_3%(p_hashtable%, p_ownerLayerInterface%, p_gameInput%)
    Local this%
    TerrainPatrolAI__clinit()
    this = jnew(jcid_TerrainPatrolAI, jsize_TerrainPatrolAI)
    TerrainPatrolAI__init_3(this, p_hashtable, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TerrainPatrolAI__m_update_0%(this%)
    PacePatrolAI__m_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_changeDirectionIfCliffReached_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainPatrolAI__m_changeDirectionIfCliffReached_0%(this%)
    Local l_list%, l_size%, l_index%, jfirst_N71651%, l_terrainEvent%, l_basicTerrainInfo%, l_angle%
    l_list = jm_getList_0(TerrainPatrolAI__uget_terrainEventListener(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71651 = 1
    Repeat
        If (Not jfirst_N71651) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71651 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_terrainEvent = jm_removeAt_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicTerrainInfo = jm_getBasicTerrainInfo_0(l_terrainEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_angle = jm_getAngle_0(l_basicTerrainInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_angle = TerrainPatrolAI__uget_DOWN(this)) Then
            jm_nextDirection_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (TerrainPatrolAI__uget_isFollowLimitedByTerrain(this) = 0) Then
                jm_putF_3__hSOS(TerrainPatrolAI__uget_logUtil(this), jr_str(jls_80a2f79e3412c62e), this, jr_str(jls_742f2324db1df692))
                If (jexc <> 0) Then
                    Exit
                EndIf
                TerrainPatrolAI__uset_isFollowLimitedByTerrain(this, 1)
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_742f2324db1df692 "onTerrainEvent"
; jstr jls_80a2f79e3412c62e "Following Limited"

