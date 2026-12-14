; jpackage org.allbinary.game.layer
; jclass PathAnimation extends Animation
; jfield PathAnimation logUtil linePathAnimation pathFindingLayer allBinaryGameLayerManagerP startColor middleColor endColor
Global PathAnimation__sinit% = 0
Function PathAnimation__clinit%()
    If (PathAnimation__sinit <> 0) Then
        Return 0
    EndIf
    PathAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function PathAnimation__initFields%(this%)
    PathAnimation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathAnimation__uset_allBinaryGameLayerManagerP(this, AllBinaryGameLayerManager__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathAnimation__uset_startColor(this, jgetf_RED(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathAnimation__uset_middleColor(this, jgetf_BLUE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathAnimation__uset_endColor(this, jgetf_GREEN(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathAnimation__init_2%(this%, p_pathFindingLayer%, p_linePathAnimation%)
    Local l_pathFindingLayer%, l_linePathAnimation%
    l_pathFindingLayer = p_pathFindingLayer
    l_linePathAnimation = p_linePathAnimation
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathAnimation__initFields(this)
    PathAnimation__uset_pathFindingLayer(this, l_pathFindingLayer)
    PathAnimation__uset_linePathAnimation(this, l_linePathAnimation)
    Return 0
    Return 0
End Function
Function PathAnimation__new_2%(p_pathFindingLayer%, p_linePathAnimation%)
    Local this%
    PathAnimation__clinit()
    this = jnew(jcid_PathAnimation, jsize_PathAnimation)
    PathAnimation__init_2(this, p_pathFindingLayer, p_linePathAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathAnimation__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    PathAnimation__uset_allBinaryGameLayerManagerP(this, l_allBinaryGameLayerManager)
    Return 0
    Return 0
End Function
Function PathAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function PathAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_waypointBehaviorBase%, l_geographicMapCellHistory%, l_list%
    Local l_size%, l_geographicMapCompositeInterface%, l_geographicMapInterface%, l_tiledLayer%
    Local l_geographicMapCellPosition%, l_nextPoint%, l_point%, l_start%, l_index%, jfirst_N76938%
    Local jt_0%, l_e%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Repeat
        l_waypointBehaviorBase = jm_getWaypointBehavior_0(PathAnimation__uget_pathFindingLayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_waypointBehaviorBase <> 0) Then
            l_geographicMapCellHistory = jm_getCurrentGeographicMapCellHistory_0(l_waypointBehaviorBase)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_list = jm_getTracked_0(l_geographicMapCellHistory)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_list)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_size > 0) Then
                l_geographicMapCompositeInterface = PathAnimation__uget_allBinaryGameLayerManagerP(this)
                l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_geographicMapCellPosition = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
                l_nextPoint = 0
                l_point = 0
                l_start = (l_size - 2)
                l_index = 0
                jfirst_N76938 = 1
                Repeat
                    If (Not jfirst_N76938) Then
                        l_index = (l_index + 1)
                    EndIf
                    jfirst_N76938 = 0
                    If (Not (l_index < (l_size - 1))) Then
                        Exit
                    EndIf
                    If (l_index = l_start) Then
                        jm_setBasicColorP_1__hO(this, PathAnimation__uget_startColor(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_setBasicColorP3_3__hOUI(PathAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (jm_isVisited_1__hO__xGeographicMapCellPosition(l_geographicMapCellHistory, l_geographicMapCellPosition) <> 0) Then
                        jm_setBasicColorP_1__hO(this, PathAnimation__uget_endColor(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_setBasicColorP3_3__hOUI(PathAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    Else
                        jm_setBasicColorP_1__hO(this, PathAnimation__uget_middleColor(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_setBasicColorP3_3__hOUI(PathAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    l_geographicMapCellPosition = jm_get_1__hI(l_list, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_point = jm_getMidPoint_0(l_geographicMapCellPosition)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_geographicMapCellPosition = jm_get_1__hI(l_list, (l_index + 1))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_nextPoint = jm_getMidPoint_0(l_geographicMapCellPosition)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_paint_4__hOOOO__xGraphics_GPoint_GPoint_AllBinaryTiledLayer(PathAnimation__uget_linePathAnimation(this), l_graphics, l_point, l_nextPoint, l_tiledLayer)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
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
        jm_putF_3__hSOS(PathAnimation__uget_logUtil(this), jr_str(jls_6877dc546a412f35), this, jgetf_PAINT(CanvasStrings__s_getInstance_0()))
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
; jstr jls_6877dc546a412f35 "Cleared Target"

