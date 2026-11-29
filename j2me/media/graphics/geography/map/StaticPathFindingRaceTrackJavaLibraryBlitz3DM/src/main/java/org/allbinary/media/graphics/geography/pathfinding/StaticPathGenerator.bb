; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass StaticPathGenerator extends Object implements PathGeneratorInterface
; jfield StaticPathGenerator logUtil basicArrayListUtil
Global StaticPathGenerator__sinit% = 0
Function StaticPathGenerator__clinit%()
    If (StaticPathGenerator__sinit <> 0) Then
        Return 0
    EndIf
    StaticPathGenerator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StaticPathGenerator__initFields%(this%)
    StaticPathGenerator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPathGenerator__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPathGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPathGenerator__initFields(this)
    PreLogUtil__s_put_3__hSOS(jr_str(jls_fe1584a2a17def9a), this, jgetf_CONSTRUCTOR(CommonStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPathGenerator__new_0%()
    Local this%
    StaticPathGenerator__clinit()
    this = jnew(jcid_StaticPathGenerator, jsize_StaticPathGenerator)
    StaticPathGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticPathGenerator__m_init_2__pOI%(this%, p_geographicMapInterface%, p_totalPaths%)
    Local l_geographicMapInterface%, l_totalPaths%
    l_geographicMapInterface = p_geographicMapInterface
    l_totalPaths = p_totalPaths
    Return 0
    Return 0
End Function
Function StaticPathGenerator__m_getGeographicMapCellPositionListFromBasicGeographicMapCellPositionList_2__pOO%(this%, p_geographicMapCellPositionFactory%, p_pathList%)
    Local l_geographicMapCellPositionFactory%, l_pathList%, l_list%, l_size%, l_basicGeographicMapCellPosition%
    Local l_geographicMapCellPosition%, l_index%, jfirst_N71604%
    l_geographicMapCellPositionFactory = p_geographicMapCellPositionFactory
    l_pathList = p_pathList
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_pathList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicGeographicMapCellPosition = 0
    l_geographicMapCellPosition = 0
    l_index = 0
    jfirst_N71604 = 1
    Repeat
        If (Not jfirst_N71604) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71604 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_basicGeographicMapCellPosition = jm_get_1__hI(l_pathList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, jm_getColumn_0(l_basicGeographicMapCellPosition), jm_getRow_0(l_basicGeographicMapCellPosition))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_list, l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_list
    Return 0
    Return 0
End Function
Function StaticPathGenerator__m_createList_4__pOOOI%(this%, p_geographicMapInterface%, p_geographicMapCellHistory%, p_pathFindingInfo%, p_totalPaths%)
    Local l_geographicMapInterface%, l_geographicMapCellHistory%, l_pathFindingInfo%, l_totalPaths%
    Local l_commonStrings%, l_pathCacheFactory%, l_mapIdInteger%, l_list%, l_smallIntegerSingletonFactory%
    Local l_geographicMapCellPositionFactory%, l_id%, l_basicList%, l_size%, l_pathList%, l_index%
    Local jfirst_N72558%, jt_0%, l_e%
    l_geographicMapInterface = p_geographicMapInterface
    l_geographicMapCellHistory = p_geographicMapCellHistory
    l_pathFindingInfo = p_pathFindingInfo
    l_totalPaths = p_totalPaths
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_pathCacheFactory = PathCacheFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_mapIdInteger = jm_getDataId_0(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_getOrCreate_1__hO(l_pathCacheFactory, l_mapIdInteger)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_list = jm_getImmutableInstance_0(StaticPathGenerator__uget_basicArrayListUtil(this))) Then
            l_list = BasicArrayListD__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_id = (jgetf_OFFSET(PathData__s_getInstance_0()) + jm_intValue_0(l_mapIdInteger))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_basicList = jm_getOrCreate_1__hU(l_pathCacheFactory, jm_getAt_1__hI(l_smallIntegerSingletonFactory, l_id))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_basicList)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_pathList = 0
            l_index = 0
            jfirst_N72558 = 1
            Repeat
                If (Not jfirst_N72558) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N72558 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_pathList = jm_getGeographicMapCellPositionListFromBasicGeographicMapCellPositionList_2__hOO(this, l_geographicMapCellPositionFactory, jm_get_1__hI(l_basicList, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hO(l_list, l_pathList)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hOO(l_pathCacheFactory, l_mapIdInteger, l_list)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_remove_1__hU(l_pathCacheFactory, jm_getAt_1__hI(l_smallIntegerSingletonFactory, l_id))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_putF_3__hSOS(StaticPathGenerator__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_5c3aa09642e36d66)), jm_toString_1__hO(StringUtil__s_getInstance_0(), l_list))), this, jgetf_GET_INSTANCE(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_list
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(StaticPathGenerator__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return BasicArrayListD__new_0()
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5c3aa09642e36d66 "Using Cached Path(s): "
; jstr jls_fe1584a2a17def9a "Using Static Path Finding"

