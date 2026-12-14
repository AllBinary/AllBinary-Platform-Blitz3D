; jpackage org.allbinary.game.layer.geographic.map
; jclass MiniMapLayer extends AllBinaryLayer implements GeographicMapCellPositionEventListenerInterface
; jfield MiniMapLayer allBinaryTiledLayer geographicMapCellPositionFactory list basicColorList positionList animationInterface
Global MiniMapLayer__sinit% = 0
Function MiniMapLayer__clinit%()
    If (MiniMapLayer__sinit <> 0) Then
        Return 0
    EndIf
    MiniMapLayer__sinit = 1
    AllBinaryLayer__clinit()
    Return 0
    Return 0
End Function
Function MiniMapLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function MiniMapLayer__init_2%(this%, p_geographicMapInterface%, p_viewPosition%)
    Local l_geographicMapInterface%, l_viewPosition%
    l_geographicMapInterface = p_geographicMapInterface
    l_viewPosition = p_viewPosition
    AllBinaryLayer__init_3(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Rectangle__new_3(jm_createXY_2__hII(PointFactory__s_getInstance_0(), 0, jm_getY_0(l_viewPosition)), jm_getWidth_0(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)), jm_getHeight_0(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface))), l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MiniMapLayer__initFields(this)
    MiniMapLayer__uset_allBinaryTiledLayer(this, jm_getAllBinaryTiledLayer_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MiniMapLayer__uset_geographicMapCellPositionFactory(this, jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MiniMapLayer__uset_animationInterface(this, CircleFilledAnimation__new_3(jm_getCellWidth_0(MiniMapLayer__uget_allBinaryTiledLayer(this)), jm_getCellHeight_0(MiniMapLayer__uget_allBinaryTiledLayer(this)), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MiniMapLayer__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MiniMapLayer__uset_basicColorList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MiniMapLayer__uset_positionList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_1__hO(GeographicMapCellPositionEventHandler__s_getInstance_0(), this)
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
Function MiniMapLayer__new_2%(p_geographicMapInterface%, p_viewPosition%)
    Local this%
    MiniMapLayer__clinit()
    this = jnew(jcid_MiniMapLayer, jsize_MiniMapLayer)
    MiniMapLayer__init_2(this, p_geographicMapInterface, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MiniMapLayer__m_init_0%(this%)
    jm_setPosition_3__hUUU(MiniMapLayer__uget_allBinaryTiledLayer(this), MiniMapLayer__uget_x(this), MiniMapLayer__uget_y(this), MiniMapLayer__uget_z(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MiniMapLayer__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MiniMapLayer__m_onRemoveGeographicMapCellPositionEvent_1__pO%(this%, p_geographicMapCellPositionEvent%)
    Local l_geographicMapCellPositionEvent%, l_colorCompositeInterface%, l_index%
    l_geographicMapCellPositionEvent = p_geographicMapCellPositionEvent
    l_colorCompositeInterface = jm_getSource_0(l_geographicMapCellPositionEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_indexOf_1__hO__xColorCompositeInterface(MiniMapLayer__uget_list(this), l_colorCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index >= 0) Then
        jm_removeAt_1__hI(MiniMapLayer__uget_list(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeAt_1__hI(MiniMapLayer__uget_basicColorList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeAt_1__hI(MiniMapLayer__uget_positionList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MiniMapLayer__m_onGeographicMapCellPositionEvent_1__pO%(this%, p_geographicMapCellPositionEvent%)
    Local l_geographicMapCellPositionEvent%, l_colorCompositeInterface%, l_layerIndex%, l_size%
    Local l_nextColorCompositeInterface%, l_index%, jfirst_N73866%, l_geographicMapCellPosition%
    Local l_point%, l_basicColor%
    l_geographicMapCellPositionEvent = p_geographicMapCellPositionEvent
    l_colorCompositeInterface = jm_getSource_0(l_geographicMapCellPositionEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerIndex = ($FFFFFFFF)
    l_size = jm_size_0(MiniMapLayer__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextColorCompositeInterface = 0
    l_index = 0
    jfirst_N73866 = 1
    Repeat
        If (Not jfirst_N73866) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73866 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextColorCompositeInterface = jm_get_1__hI(MiniMapLayer__uget_list(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_nextColorCompositeInterface = l_colorCompositeInterface) Then
            l_layerIndex = l_index
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = jm_getInstance_1__hU(MiniMapLayer__uget_geographicMapCellPositionFactory(this), jm_getGeographicMapCellPosition_0(l_geographicMapCellPositionEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = jm_getPoint_0(l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_layerIndex = ($FFFFFFFF)) Then
        jm_add_1__hO__xColorCompositeInterface(MiniMapLayer__uget_list(this), l_colorCompositeInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_basicColor = jm_getBasicColorP_0(l_colorCompositeInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xBasicColor(MiniMapLayer__uget_basicColorList(this), l_basicColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xGPoint(MiniMapLayer__uget_positionList(this), l_point)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_layerIndex = (jm_size_0(MiniMapLayer__uget_basicColorList(this)) - 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_set_2__hIO__xint_GPoint(MiniMapLayer__uget_positionList(this), l_layerIndex, l_point)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MiniMapLayer__m_paintDots_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_localPositionList%, l_localBasicColorList%, l_length%, l_point%, l_basicColor%
    Local l_index%, jfirst_N74722%
    l_graphics = p_graphics
    l_localPositionList = MiniMapLayer__uget_positionList(this)
    l_localBasicColorList = MiniMapLayer__uget_basicColorList(this)
    l_length = jm_size_0(l_localPositionList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = 0
    l_basicColor = 0
    l_index = l_length
    jfirst_N74722 = 1
    Repeat
        jfirst_N74722 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_point = jm_get_1__hI(l_localPositionList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicColor = jm_get_1__hI(l_localBasicColorList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setColor_1__hI(l_graphics, jm_intValue_0(l_basicColor))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setBasicColorP_1__hO__xBasicColor(MiniMapLayer__uget_animationInterface(this), l_basicColor)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_paintXY_3__hOUU(MiniMapLayer__uget_animationInterface(this), l_graphics, (jm_getX_0(l_point) + MiniMapLayer__uget_x(this)), (jm_getY_0(l_point) + MiniMapLayer__uget_y(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MiniMapLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(MiniMapLayer__uget_allBinaryTiledLayer(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintDots_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

