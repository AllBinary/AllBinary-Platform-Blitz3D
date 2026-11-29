; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass CustomMapGeneratorFactory extends CustomMapGeneratorBaseFactory
Global CustomMapGeneratorFactory__sinit% = 0
Function CustomMapGeneratorFactory__clinit%()
    If (CustomMapGeneratorFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomMapGeneratorFactory__sinit = 1
    CustomMapGeneratorBaseFactory__clinit()
    Return 0
    Return 0
End Function
Function CustomMapGeneratorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomMapGeneratorFactory__init_0%(this%)
    CustomMapGeneratorBaseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CustomMapGeneratorFactory__initFields(this)
    Return 0
End Function
Function CustomMapGeneratorFactory__new_0%()
    Local this%
    CustomMapGeneratorFactory__clinit()
    this = jnew(jcid_CustomMapGeneratorFactory, jsize_CustomMapGeneratorFactory)
    CustomMapGeneratorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomMapGeneratorFactory__m_create_1__pO%(this%, p_raceTrackGeographicMap%)
    Local l_raceTrackGeographicMap%
    l_raceTrackGeographicMap = p_raceTrackGeographicMap
    Return CustomMapGenerator__new_1(l_raceTrackGeographicMap)
    Return 0
    Return 0
End Function

