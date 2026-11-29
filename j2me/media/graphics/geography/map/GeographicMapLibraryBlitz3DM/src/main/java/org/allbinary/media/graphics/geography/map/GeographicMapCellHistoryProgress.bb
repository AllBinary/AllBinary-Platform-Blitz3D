; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapCellHistoryProgress extends GeographicMapCellHistoryProgressBase
; jfield GeographicMapCellHistoryProgress totalVisitedArray geographicMapCellHistoryArray
Global GeographicMapCellHistoryProgress__sinit% = 0
Function GeographicMapCellHistoryProgress__clinit%()
    If (GeographicMapCellHistoryProgress__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistoryProgress__sinit = 1
    GeographicMapCellHistoryProgressBase__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapCellHistoryProgress__initFields%(this%)
    GeographicMapCellHistoryProgress__uset_totalVisitedArray(this, jgetf_NULL_INT_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistoryProgress__uset_geographicMapCellHistoryArray(this, GeographicMapCellHistory__sget_NULL_GEOGRPAHIC_MAP_HISTORY_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistoryProgress__init_1%(this%, p_geographicMapCellHistoryArray%)
    Local l_geographicMapCellHistoryArray%
    l_geographicMapCellHistoryArray = p_geographicMapCellHistoryArray
    GeographicMapCellHistoryProgressBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistoryProgress__initFields(this)
    GeographicMapCellHistoryProgress__uset_geographicMapCellHistoryArray(this, l_geographicMapCellHistoryArray)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistoryProgress__new_1%(p_geographicMapCellHistoryArray%)
    Local this%
    GeographicMapCellHistoryProgress__clinit()
    this = jnew(jcid_GeographicMapCellHistoryProgress, jsize_GeographicMapCellHistoryProgress)
    GeographicMapCellHistoryProgress__init_1(this, p_geographicMapCellHistoryArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellHistoryProgress__m_init_0%(this%)
    GeographicMapCellHistoryProgress__uset_totalVisitedArray(this, jr_newArray(jr_alen(GeographicMapCellHistoryProgress__uget_geographicMapCellHistoryArray(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistoryProgress__m_isAnyProgress_0%(this%)
    Local l_isProgressing%, l_size%, l_currentTotalVisited%, l_totalVisited%, l_index%, jfirst_N67496%
    l_isProgressing = 0
    l_size = jr_alen(GeographicMapCellHistoryProgress__uget_geographicMapCellHistoryArray(this))
    l_currentTotalVisited = 0
    l_totalVisited = 0
    l_index = 0
    jfirst_N67496 = 1
    Repeat
        If (Not jfirst_N67496) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67496 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_totalVisited = jm_getTotalVisited_0(jr_aget(GeographicMapCellHistoryProgress__uget_geographicMapCellHistoryArray(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_currentTotalVisited = jr_aget(GeographicMapCellHistoryProgress__uget_totalVisitedArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_currentTotalVisited < l_totalVisited) Then
            l_isProgressing = 1
            jr_aset(GeographicMapCellHistoryProgress__uget_totalVisitedArray(this), l_index, l_totalVisited)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_isProgressing
    Return 0
    Return 0
End Function

