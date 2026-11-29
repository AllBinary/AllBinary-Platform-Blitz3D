; jpackage org.allbinary.game.media.graphics.geography.map.racetrack
; jclass PathFindingInfoFactory extends BasePathFindingInfoFactory
Global PathFindingInfoFactory__sinit% = 0
Global PathFindingInfoFactory__sv_instance% = 0
Function PathFindingInfoFactory__sget_instance%()
    PathFindingInfoFactory__clinit()
    Return PathFindingInfoFactory__sv_instance
    Return 0
End Function
Function PathFindingInfoFactory__sset_instance%(v%)
    PathFindingInfoFactory__clinit()
    PathFindingInfoFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PathFindingInfoFactory__clinit%()
    If (PathFindingInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__sinit = 1
    BasePathFindingInfoFactory__clinit()
    PathFindingInfoFactory__sv_instance = PathFindingInfoFactory__new_0()
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__s_getInstance_0%()
    PathFindingInfoFactory__clinit()
    Return PathFindingInfoFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__init_0%(this%)
    BasePathFindingInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__new_0%()
    Local this%
    PathFindingInfoFactory__clinit()
    this = jnew(jcid_PathFindingInfoFactory, jsize_PathFindingInfoFactory)
    PathFindingInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFindingInfoFactory__m_getInstancePathFindingInfo_2__pOA%(this%, p_geographicMapInterface%, p_graphArray%)
    Local l_geographicMapInterface%, l_graphArray%, l_commonStrings%, l_pathFindingInfo%
    l_geographicMapInterface = p_geographicMapInterface
    l_graphArray = p_graphArray
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jgetf_START(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathFindingInfo = PathFindingInfo__new_3(PathFindingNodeCostInfoFactoryBase__new_0(), BasicArrayListS__new_1(1), BasicArrayListS__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_3__hOOA(this, l_geographicMapInterface, l_pathFindingInfo, l_graphArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pathFindingInfo
    Return 0
    Return 0
End Function

