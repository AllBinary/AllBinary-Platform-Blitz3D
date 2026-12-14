; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass BasePathFindingInfoFactory extends Object
; jfield BasePathFindingInfoFactory logUtil
Global BasePathFindingInfoFactory__sinit% = 0
Function BasePathFindingInfoFactory__clinit%()
    If (BasePathFindingInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasePathFindingInfoFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasePathFindingInfoFactory__initFields%(this%)
    BasePathFindingInfoFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasePathFindingInfoFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasePathFindingInfoFactory__initFields(this)
    Return 0
End Function
Function BasePathFindingInfoFactory__new_0%()
    Local this%
    BasePathFindingInfoFactory__clinit()
    this = jnew(jcid_BasePathFindingInfoFactory, jsize_BasePathFindingInfoFactory)
    BasePathFindingInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasePathFindingInfoFactory__m_init_3__pOOA%(this%, p_geographicMapInterface%, p_pathFindingInfo%, p_mapArray%)
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_mapArray%
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_mapArray = p_mapArray
    jm_visit_1__hO__xRaceTrackGeographicMapCellPositionFactoryInitVisitor(jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface), RaceTrackGeographicMapCellPositionFactoryInitVisitor__new_4(this, l_geographicMapInterface, l_pathFindingInfo, l_mapArray))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasePathFindingInfoFactory__m_addStartPathFindingNode_2__pOO%(this%, p_pathFindingInfo%, p_startGeographicMapCellPosition%)
    Local l_pathFindingInfo%, l_startGeographicMapCellPosition%
    l_pathFindingInfo = p_pathFindingInfo
    l_startGeographicMapCellPosition = p_startGeographicMapCellPosition
    jm_addStartPathFindingNode_1__hO__xPathFindingNode(l_pathFindingInfo, PathFindingNode__new_2(jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()), l_startGeographicMapCellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasePathFindingInfoFactory__m_addEndPathFindingNode_2__pOO%(this%, p_pathFindingInfo%, p_endGeographicMapCellPosition%)
    Local l_pathFindingInfo%, l_endGeographicMapCellPosition%
    l_pathFindingInfo = p_pathFindingInfo
    l_endGeographicMapCellPosition = p_endGeographicMapCellPosition
    jm_addEndPathFindingNode_1__hO__xPathFindingNode(l_pathFindingInfo, PathFindingNode__new_2(jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()), l_endGeographicMapCellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasePathFindingInfoFactory__m_getInstancePathFindingInfo_2__pOA%(this%, p_geographicMapInterface%, p_graphArray%)
    Local l_geographicMapInterface%, l_graphArray%
    l_geographicMapInterface = p_geographicMapInterface
    l_graphArray = p_graphArray
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass RaceTrackGeographicMapCellPositionFactoryInitVisitor extends Object implements GeographicMapCellPositionFactoryInitVisitorInterface
; jfield RaceTrackGeographicMapCellPositionFactoryInitVisitor startLineId finishLineId pathFindingInfoFactory geographicMapInterface pathFindingInfo mapArray
; jouter RaceTrackGeographicMapCellPositionFactoryInitVisitor BasePathFindingInfoFactory
Global RaceTrackGeographicMapCellPositionFactoryInitVisitor__sinit% = 0
Function RaceTrackGeographicMapCellPositionFactoryInitVisitor__clinit%()
    If (RaceTrackGeographicMapCellPositionFactoryInitVisitor__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellPositionFactoryInitVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellPositionFactoryInitVisitor__init_4%(this%, p_pathFindingInfoFactory%, p_geographicMapInterface%, p_pathFindingInfo%, p_mapArray%)
    Local l_pathFindingInfoFactory%, l_geographicMapInterface%, l_pathFindingInfo%, l_mapArray%
    Local l_raceTrackGeographicMapCellTypeFactory%
    l_pathFindingInfoFactory = p_pathFindingInfoFactory
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_mapArray = p_mapArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__initFields(this)
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_pathFindingInfoFactory(this, l_pathFindingInfoFactory)
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_geographicMapInterface(this, l_geographicMapInterface)
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_pathFindingInfo(this, l_pathFindingInfo)
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_mapArray(this, l_mapArray)
    l_raceTrackGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_startLineId(this, jm_getStartType_0(l_raceTrackGeographicMapCellTypeFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__uset_finishLineId(this, jm_getEndType_0(l_raceTrackGeographicMapCellTypeFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellPositionFactoryInitVisitor__new_4%(p_pathFindingInfoFactory%, p_geographicMapInterface%, p_pathFindingInfo%, p_mapArray%)
    Local this%
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__clinit()
    this = jnew(jcid_RaceTrackGeographicMapCellPositionFactoryInitVisitor, jsize_RaceTrackGeographicMapCellPositionFactoryInitVisitor)
    RaceTrackGeographicMapCellPositionFactoryInitVisitor__init_4(this, p_pathFindingInfoFactory, p_geographicMapInterface, p_pathFindingInfo, p_mapArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackGeographicMapCellPositionFactoryInitVisitor__m_visit_2__pOO%(this%, p_tiledLayer%, p_cellPosition%)
    Local l_tiledLayer%, l_cellPosition%, l_row%, l_column%, l_cellTypeId%, l_geographicCellType%
    Local l_raceTrackGeographicMapCellTypeFactory%, l_geographicMapCellTypeFactory%, jt_0%, l_e%
    Local l_commonSeps%
    l_tiledLayer = p_tiledLayer
    l_cellPosition = p_cellPosition
    l_row = jm_getRow_0(l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_column = jm_getColumn_0(l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_cellTypeId = jr_aget(jr_aget(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_mapArray(this), l_row), l_column)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicCellType = jm_getCellTypeFromMapCellTypeInt_1__hI(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_geographicMapInterface(this), l_cellTypeId)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_geographicCellType = RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_startLineId(this)) Then
            jm_addStartPathFindingNode_2__hOO(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfoFactory(this), RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfo(this), l_cellPosition)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (l_geographicCellType = RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_finishLineId(this)) Then
            If (l_geographicCellType = RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_startLineId(this)) Then
                jm_addEndPathFindingNode_2__hOU(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfoFactory(this), RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfo(this), jm_getInstance_7__hOIIIIII(jm_getGeographicMapCellPositionFactoryInterface_0(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_geographicMapInterface(this)), RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_geographicMapInterface(this), jm_getColumn_0(l_cellPosition), jm_getRow_0(l_cellPosition), jm_getColumns_0(l_tiledLayer), jm_getRows_0(l_tiledLayer), jm_getCellWidth_0(l_tiledLayer), jm_getCellHeight_0(l_tiledLayer)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_addEndPathFindingNode_2__hOO(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfoFactory(this), RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfo(this), l_cellPosition)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        l_raceTrackGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_geographicMapInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellTypeFactory = GeographicMapCellTypeFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isPath_1__hU(l_raceTrackGeographicMapCellTypeFactory, jm_get_1__hI(l_geographicMapCellTypeFactory, l_geographicCellType)) <> 0) Then
            jm_track_1__hO__xGeographicMapCellPosition(RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0(), l_cellPosition)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonSeps = CommonSeps__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(jgetf_logUtil(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_pathFindingInfoFactory(this)), jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_BRACKET_OPEN(l_commonSeps)), l_row), jgetf_BRACKET_CLOSE(l_commonSeps)), jgetf_BRACKET_OPEN(l_commonSeps)), l_column), jr_str(jls_54fe39b27f9ec04e)), jr_alen(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_mapArray(this))), jgetf_BRACKET_CLOSE(l_commonSeps)), jgetf_BRACKET_OPEN(l_commonSeps)), jr_alen(jr_aget(RaceTrackGeographicMapCellPositionFactoryInitVisitor__uget_mapArray(this), 0))), jgetf_BRACKET_CLOSE(l_commonSeps))), this, jr_str(jls_9de70f6546b2452f), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_54fe39b27f9ec04e "] in ["
; jstr jls_9de70f6546b2452f "visit"

