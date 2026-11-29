; jpackage org.allbinary.media.graphics.geography.map.racetrack.threed
; jclass AllBinaryThreedTiledLayerFactory extends Object
Global AllBinaryThreedTiledLayerFactory__sinit% = 0
Global AllBinaryThreedTiledLayerFactory__sv_instance% = 0
Function AllBinaryThreedTiledLayerFactory__sget_instance%()
    AllBinaryThreedTiledLayerFactory__clinit()
    Return AllBinaryThreedTiledLayerFactory__sv_instance
    Return 0
End Function
Function AllBinaryThreedTiledLayerFactory__sset_instance%(v%)
    AllBinaryThreedTiledLayerFactory__clinit()
    AllBinaryThreedTiledLayerFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AllBinaryThreedTiledLayerFactory__clinit%()
    If (AllBinaryThreedTiledLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryThreedTiledLayerFactory__sinit = 1
    Object__clinit()
    AllBinaryThreedTiledLayerFactory__sv_instance = AllBinaryThreedTiledLayerFactory__new_0()
    Return 0
    Return 0
End Function
Function AllBinaryThreedTiledLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryThreedTiledLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryThreedTiledLayerFactory__initFields(this)
    Return 0
End Function
Function AllBinaryThreedTiledLayerFactory__new_0%()
    Local this%
    AllBinaryThreedTiledLayerFactory__clinit()
    this = jnew(jcid_AllBinaryThreedTiledLayerFactory, jsize_AllBinaryThreedTiledLayerFactory)
    AllBinaryThreedTiledLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryThreedTiledLayerFactory__s_getInstance_0%()
    AllBinaryThreedTiledLayerFactory__clinit()
    Return AllBinaryThreedTiledLayerFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AllBinaryThreedTiledLayerFactory__m_getInstance_2__pOO%(this%, p_raceTrackInfo%, p_raceTrackData%)
    Local l_raceTrackInfo%, l_raceTrackData%
    l_raceTrackInfo = p_raceTrackInfo
    l_raceTrackData = p_raceTrackData
    jthrow(Exception__new_1(jr_str(jls_1b14f64204c582d2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1b14f64204c582d2 "No Threed"

