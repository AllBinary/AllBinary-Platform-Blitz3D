; jpackage org.allbinary.game.layer
; jclass AdvancedRTSLayerUtil extends Object
Global AdvancedRTSLayerUtil__sinit% = 0
Global AdvancedRTSLayerUtil__sv_instance% = 0
Function AdvancedRTSLayerUtil__sget_instance%()
    AdvancedRTSLayerUtil__clinit()
    Return AdvancedRTSLayerUtil__sv_instance
    Return 0
End Function
Function AdvancedRTSLayerUtil__sset_instance%(v%)
    AdvancedRTSLayerUtil__clinit()
    AdvancedRTSLayerUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AdvancedRTSLayerUtil__clinit%()
    If (AdvancedRTSLayerUtil__sinit <> 0) Then
        Return 0
    EndIf
    AdvancedRTSLayerUtil__sinit = 1
    Object__clinit()
    AdvancedRTSLayerUtil__sv_instance = AdvancedRTSLayerUtil__new_0()
    Return 0
    Return 0
End Function
Function AdvancedRTSLayerUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvancedRTSLayerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AdvancedRTSLayerUtil__initFields(this)
    Return 0
End Function
Function AdvancedRTSLayerUtil__new_0%()
    Local this%
    AdvancedRTSLayerUtil__clinit()
    this = jnew(jcid_AdvancedRTSLayerUtil, jsize_AdvancedRTSLayerUtil)
    AdvancedRTSLayerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvancedRTSLayerUtil__s_getInstance_0%()
    AdvancedRTSLayerUtil__clinit()
    Return AdvancedRTSLayerUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AdvancedRTSLayerUtil__m_createFakeRTSLayerHashtable_1__pO%(this%, p_baseRaceTrackGeographicMap%)
    Local l_baseRaceTrackGeographicMap%, l_hashtable%
    l_baseRaceTrackGeographicMap = p_baseRaceTrackGeographicMap
    l_hashtable = jm_createFakeRTSLayerHashtable_1__hO__xBaseRaceTrackGeographicMap(RTSLayerUtil__s_getInstance_0(), l_baseRaceTrackGeographicMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUU(l_hashtable, WorkWaypoint__sget_ID(), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 50))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashtable
    Return 0
    Return 0
End Function

