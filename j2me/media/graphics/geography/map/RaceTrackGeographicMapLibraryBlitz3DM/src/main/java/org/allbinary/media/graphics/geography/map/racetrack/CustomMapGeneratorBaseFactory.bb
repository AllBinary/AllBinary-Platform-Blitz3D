; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass CustomMapGeneratorBaseFactory extends Object
Global CustomMapGeneratorBaseFactory__sinit% = 0
Global CustomMapGeneratorBaseFactory__sv_instance% = 0
Function CustomMapGeneratorBaseFactory__sget_instance%()
    CustomMapGeneratorBaseFactory__clinit()
    Return CustomMapGeneratorBaseFactory__sv_instance
    Return 0
End Function
Function CustomMapGeneratorBaseFactory__sset_instance%(v%)
    CustomMapGeneratorBaseFactory__clinit()
    CustomMapGeneratorBaseFactory__sv_instance = v
    Return v
    Return 0
End Function
Function CustomMapGeneratorBaseFactory__clinit%()
    If (CustomMapGeneratorBaseFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomMapGeneratorBaseFactory__sinit = 1
    Object__clinit()
    CustomMapGeneratorBaseFactory__sv_instance = CustomMapGeneratorBaseFactory__new_0()
    Return 0
    Return 0
End Function
Function CustomMapGeneratorBaseFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomMapGeneratorBaseFactory__s_getInstance_0%()
    CustomMapGeneratorBaseFactory__clinit()
    Return CustomMapGeneratorBaseFactory__sget_instance()
    Return 0
    Return 0
End Function
Function CustomMapGeneratorBaseFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomMapGeneratorBaseFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CustomMapGeneratorBaseFactory__new_0%()
    Local this%
    CustomMapGeneratorBaseFactory__clinit()
    this = jnew(jcid_CustomMapGeneratorBaseFactory, jsize_CustomMapGeneratorBaseFactory)
    CustomMapGeneratorBaseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomMapGeneratorBaseFactory__m_create_1__pO%(this%, p_raceTrackGeographicMap%)
    Local l_raceTrackGeographicMap%
    l_raceTrackGeographicMap = p_raceTrackGeographicMap
    Return CustomMapGeneratorBase__new_0()
    Return 0
    Return 0
End Function

