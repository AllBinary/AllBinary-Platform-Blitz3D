; jpackage org.allbinary.game.media.graphics.geography.map.racetrack
; jclass DynamicRaceTracksPathPrinter extends RaceTracksPathPrinter
; jfield DynamicRaceTracksPathPrinter logUtil
Global DynamicRaceTracksPathPrinter__sinit% = 0
Function DynamicRaceTracksPathPrinter__clinit%()
    If (DynamicRaceTracksPathPrinter__sinit <> 0) Then
        Return 0
    EndIf
    DynamicRaceTracksPathPrinter__sinit = 1
    RaceTracksPathPrinter__clinit()
    Return 0
    Return 0
End Function
Function DynamicRaceTracksPathPrinter__initFields%(this%)
    DynamicRaceTracksPathPrinter__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DynamicRaceTracksPathPrinter__init_0%(this%)
    RaceTracksPathPrinter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DynamicRaceTracksPathPrinter__initFields(this)
    Return 0
End Function
Function DynamicRaceTracksPathPrinter__new_0%()
    Local this%
    DynamicRaceTracksPathPrinter__clinit()
    this = jnew(jcid_DynamicRaceTracksPathPrinter, jsize_DynamicRaceTracksPathPrinter)
    DynamicRaceTracksPathPrinter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DynamicRaceTracksPathPrinter__m_printAllPaths_3__pOOI%(this%, p_raceTrackGeographicMapInterfaceFactoryInterface%, p_pathFindingInfo%, p_size%)
    Local l_raceTrackGeographicMapInterfaceFactoryInterface%, l_pathFindingInfo%, l_size%, l_index%
    Local jfirst_N70585%, l_geographicMapInterface%, l_list%, jt_0%, l_e%, l_commonStrings%
    l_raceTrackGeographicMapInterfaceFactoryInterface = p_raceTrackGeographicMapInterfaceFactoryInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_size = p_size
    Repeat
        l_index = 0
        jfirst_N70585 = 1
        Repeat
            If (Not jfirst_N70585) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70585 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_geographicMapInterface = jm_getTrackInstance_1__hU(l_raceTrackGeographicMapInterfaceFactoryInterface, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_list = jm_createList_4__hOUOI(PathGenerator__s_getInstance_0(), l_geographicMapInterface, RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0(), l_pathFindingInfo, 10)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_println(jr_concat(jr_str(jls_2484301809482d0d), jr_strOfLong(l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_printPaths_1__hO(this, l_list)
            If (jexc <> 0) Then
                Exit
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
        jm_put_4__hSOSU(DynamicRaceTracksPathPrinter__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_PROCESS(l_commonStrings), l_e)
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
; jstr jls_2484301809482d0d "Track "

