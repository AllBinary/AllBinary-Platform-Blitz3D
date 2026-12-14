; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapCellHistory extends Object implements UpdateMyFontInterface
; jfield GeographicMapCellHistory logUtil booleanFactory list visitedList MISSED_INFO animation myFontProcessor totalVisited halfWidth fontHeight RED
Global GeographicMapCellHistory__sinit% = 0
Global GeographicMapCellHistory__sv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY% = 0
Function GeographicMapCellHistory__sget_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY%()
    GeographicMapCellHistory__clinit()
    Return GeographicMapCellHistory__sv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY
    Return 0
End Function
Function GeographicMapCellHistory__sset_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY%(v%)
    GeographicMapCellHistory__clinit()
    GeographicMapCellHistory__sv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY = v
    Return v
    Return 0
End Function
Function GeographicMapCellHistory__clinit%()
    If (GeographicMapCellHistory__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__sinit = 1
    Object__clinit()
    GeographicMapCellHistory__sv_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY = jr_newArray(0)
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__initFields%(this%)
    GeographicMapCellHistory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_booleanFactory(this, BooleanFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_MISSED_INFO(this, jr_str(jls_ca9e83a6c347b2bd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_animation(this, TextAnimation__new_2(GeographicMapCellHistory__uget_MISSED_INFO(this), AnimationBehavior__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_halfWidth(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_fontHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_RED(this, jm_intValue_0(jgetf_RED(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__initFields(this)
    GeographicMapCellHistory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_visitedList(this, BasicArrayListD__new_0())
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
Function GeographicMapCellHistory__new_0%()
    Local this%
    GeographicMapCellHistory__clinit()
    this = jnew(jcid_GeographicMapCellHistory, jsize_GeographicMapCellHistory)
    GeographicMapCellHistory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellHistory__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_fontHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_getTotalVisited_0%(this%)
    Return GeographicMapCellHistory__uget_totalVisited(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_getTotalNotVisited_0%(this%)
    Return (jm_getSize_0(this) - GeographicMapCellHistory__uget_totalVisited(this))
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_getSize_0%(this%)
    Return jm_size_0(GeographicMapCellHistory__uget_list(this))
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_trackAll_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_geographicMapCellPosition%, l_index%, jfirst_N74055%
    l_list = p_list
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_ensureCapacity_1__hI(GeographicMapCellHistory__uget_list(this), l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_ensureCapacity_1__hI(GeographicMapCellHistory__uget_visitedList(this), l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = 0
    l_index = 0
    jfirst_N74055 = 1
    Repeat
        If (Not jfirst_N74055) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74055 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_track_1__hO__xGeographicMapCellPosition(this, l_geographicMapCellPosition)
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
Function GeographicMapCellHistory__m_track_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    If (jm_contains_1__hO__xGeographicMapCellPosition(GeographicMapCellHistory__uget_list(this), l_geographicMapCellPosition) = 0) Then
        jm_add_1__hO__xGeographicMapCellPosition(GeographicMapCellHistory__uget_list(this), l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(GeographicMapCellHistory__uget_visitedList(this), jgetf_FALSE(GeographicMapCellHistory__uget_booleanFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_getTracked_0%(this%)
    Return GeographicMapCellHistory__uget_list(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_getVisited_0%(this%)
    Return GeographicMapCellHistory__uget_visitedList(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_getAfterIfNotLast_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_localList%, l_index%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_localList = GeographicMapCellHistory__uget_list(this)
    l_index = jm_indexOf_1__hO__xGeographicMapCellPosition(l_localList, l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_localList) > (l_index + 1)) Then
        Return jm_get_1__hI(l_localList, (l_index + 1))
    EndIf
    Return l_geographicMapCellPosition
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_getFirstUnvisited_0%(this%)
    Local l_localList%, l_localVisitedList%, l_size%, l_value%, l_index%, jfirst_N74966%
    l_localList = GeographicMapCellHistory__uget_list(this)
    l_localVisitedList = GeographicMapCellHistory__uget_visitedList(this)
    l_size = jm_size_0(l_localVisitedList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_value = 0
    l_index = 0
    jfirst_N74966 = 1
    Repeat
        If (Not jfirst_N74966) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74966 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_value = jm_get_1__hI(GeographicMapCellHistory__uget_visitedList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_value = jgetf_FALSE(GeographicMapCellHistory__uget_booleanFactory(this))) Then
            Return jm_get_1__hI(l_localList, l_index)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_get_1__hI(l_localList, 0)
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_getFirstUnvisitedIndex_0%(this%)
    Local l_localVisitedList%, l_size%, l_value%, l_index%, jfirst_N75358%
    l_localVisitedList = GeographicMapCellHistory__uget_visitedList(this)
    l_size = jm_size_0(l_localVisitedList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_value = 0
    l_index = 0
    jfirst_N75358 = 1
    Repeat
        If (Not jfirst_N75358) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75358 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_value = jm_get_1__hI(GeographicMapCellHistory__uget_visitedList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_value = jgetf_FALSE(GeographicMapCellHistory__uget_booleanFactory(this))) Then
            Return l_index
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_getInPathButNotTracked_1__pO%(this%, p_pathList%)
    Local l_pathList%, l_inPathButNotTrackedList%, l_localList%, l_size%, l_geographicMapCellPosition%
    Local l_index%, jfirst_N75744%
    l_pathList = p_pathList
    l_inPathButNotTrackedList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_localList = GeographicMapCellHistory__uget_list(this)
    l_size = jm_size_0(l_pathList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = 0
    l_index = 0
    jfirst_N75744 = 1
    Repeat
        If (Not jfirst_N75744) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75744 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jm_get_1__hI(l_pathList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hO__xGeographicMapCellPosition(l_localList, l_geographicMapCellPosition) = 0) Then
            jm_add_1__hO__xGeographicMapCellPosition(l_inPathButNotTrackedList, l_geographicMapCellPosition)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_inPathButNotTrackedList
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_isVisited_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_index%, l_value%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_index = jm_indexOf_1__hO__xGeographicMapCellPosition(GeographicMapCellHistory__uget_list(this), l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index <> ($FFFFFFFF)) Then
        l_value = jm_get_1__hI(GeographicMapCellHistory__uget_visitedList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_value = jgetf_TRUE(GeographicMapCellHistory__uget_booleanFactory(this))) Then
            Return 1
        EndIf
    Else
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_visit_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_index%, l_value%, l_TRUE%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_index = jm_indexOf_1__hO__xGeographicMapCellPosition(GeographicMapCellHistory__uget_list(this), l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_value = 0
    If (l_index <> ($FFFFFFFF)) Then
        l_value = jm_get_1__hI(GeographicMapCellHistory__uget_visitedList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_TRUE = jgetf_TRUE(GeographicMapCellHistory__uget_booleanFactory(this))
        If (l_value <> l_TRUE) Then
            jm_set_2__hIO__xint_Boolean(GeographicMapCellHistory__uget_visitedList(this), l_index, l_TRUE)
            If (jexc <> 0) Then
                Return 0
            EndIf
            GeographicMapCellHistory__uset_totalVisited(this, (GeographicMapCellHistory__uget_totalVisited(this) + 1))
            Return 1
        EndIf
    Else
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_isAllVisited_0%(this%)
    If (GeographicMapCellHistory__uget_totalVisited(this) = (jm_getSize_0(this) - 1)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_isAllVisited2_0%(this%)
    If (GeographicMapCellHistory__uget_totalVisited(this) = jm_getSize_0(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_isPortionVisited_1__pO%(this%, p_basicDecimal%)
    Local l_basicDecimal%, l_size%, l_numberRequired%, l_numberNotVisited%
    l_basicDecimal = p_basicDecimal
    l_size = jm_getSize_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numberRequired = jidiv((jishl(l_size, jm_getScaledFactor_0(l_basicDecimal))), jm_getUnscaled_0(l_basicDecimal))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numberNotVisited = ((jm_getSize_0(this) - 1) - GeographicMapCellHistory__uget_totalVisited(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_size - l_numberNotVisited) > l_numberRequired) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_reset_0%(this%)
    Local l_localVisitedList%, l_localFalseBoolean%, l_size%, l_index%, jfirst_N77356%
    l_localVisitedList = GeographicMapCellHistory__uget_visitedList(this)
    l_localFalseBoolean = jgetf_FALSE(GeographicMapCellHistory__uget_booleanFactory(this))
    l_size = jm_size_0(l_localVisitedList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N77356 = 1
    Repeat
        If (Not jfirst_N77356) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N77356 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_set_2__hIO__xint_Boolean(l_localVisitedList, l_index, l_localFalseBoolean)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_totalVisited(this, 0)
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_paintNotVisitedRelativeToPoint_3__pOOO%(this%, p_graphics%, p_tiledLayer%, p_point%)
    Local l_graphics%, l_tiledLayer%, l_point%, l_x%, l_y%, l_height%
    l_graphics = p_graphics
    l_tiledLayer = p_tiledLayer
    l_point = p_point
    l_x = (jm_getX_0(l_point) - jm_getXP_0(l_tiledLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = (jm_getY_0(l_point) - jm_getYP_0(l_tiledLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (GeographicMapCellHistory__uget_halfWidth(this) = 0) Then
        GeographicMapCellHistory__uset_halfWidth(this, (jishr(jm_stringWidth_1__hS(jm_getFont_0(l_graphics), GeographicMapCellHistory__uget_MISSED_INFO(this)), 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_height = (2 * GeographicMapCellHistory__uget_fontHeight(this))
    jm_paintXY_3__hOII__xGraphics_int_int(GeographicMapCellHistory__uget_animation(this), l_graphics, (l_x + GeographicMapCellHistory__uget_halfWidth(this)), (l_y + (l_height)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistory__m_paintNotVisited_2__pOO%(this%, p_graphics%, p_geographicMapInterface%)
    Local l_graphics%, l_geographicMapInterface%, l_localVisitedList%, l_size%, l_geographicMapCellPosition%
    Local l_isCellVisitedBoolean%, l_index%, jfirst_N78302%, jt_0%, l_e%, l_commonStrings%
    l_graphics = p_graphics
    l_geographicMapInterface = p_geographicMapInterface
    Repeat
        jm_process_1__hO__xGraphics(GeographicMapCellHistory__uget_myFontProcessor(this), l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setColor_1__hI(l_graphics, GeographicMapCellHistory__uget_RED(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_localVisitedList = GeographicMapCellHistory__uget_visitedList(this)
        l_size = jm_size_0(l_localVisitedList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellPosition = 0
        l_isCellVisitedBoolean = 0
        l_index = l_size
        jfirst_N78302 = 1
        Repeat
            jfirst_N78302 = 0
            l_index = l_index - 1
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_geographicMapCellPosition = jm_get_1__hI(GeographicMapCellHistory__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_isCellVisitedBoolean = jm_get_1__hI(l_localVisitedList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_booleanValue_0(l_isCellVisitedBoolean) = 0) Then
                jm_paintNotVisitedRelativeToPoint_3__hOUU(this, l_graphics, jm_getAllBinaryTiledLayer_0(l_geographicMapInterface), jm_getPoint_0(l_geographicMapCellPosition))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(GeographicMapCellHistory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_729a1e4aeed686e8), l_e)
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
Function GeographicMapCellHistory__m_init_0%(this%)
    jm_clear_0(GeographicMapCellHistory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(GeographicMapCellHistory__uget_visitedList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistory__uset_totalVisited(this, 0)
    Return 0
    Return 0
End Function
; jstr jls_729a1e4aeed686e8 "paintNotVisited"
; jstr jls_ca9e83a6c347b2bd "Missed"

