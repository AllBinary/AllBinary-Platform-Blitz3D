; jpackage org.allbinary.game.terrain
; jclass BasicTerrainInfo extends Object
; jfield BasicTerrainInfo angle
Global BasicTerrainInfo__sinit% = 0
Global BasicTerrainInfo__sv_NULL_BASIC_TERRAIN_INFO% = 0
Function BasicTerrainInfo__sget_NULL_BASIC_TERRAIN_INFO%()
    BasicTerrainInfo__clinit()
    Return BasicTerrainInfo__sv_NULL_BASIC_TERRAIN_INFO
    Return 0
End Function
Function BasicTerrainInfo__sset_NULL_BASIC_TERRAIN_INFO%(v%)
    BasicTerrainInfo__clinit()
    BasicTerrainInfo__sv_NULL_BASIC_TERRAIN_INFO = v
    Return v
    Return 0
End Function
Function BasicTerrainInfo__clinit%()
    If (BasicTerrainInfo__sinit <> 0) Then
        Return 0
    EndIf
    BasicTerrainInfo__sinit = 1
    Object__clinit()
    BasicTerrainInfo__sv_NULL_BASIC_TERRAIN_INFO = BasicTerrainInfo__new_1(jgetf_NOT_ANGLE(AngleFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function BasicTerrainInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicTerrainInfo__init_1%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTerrainInfo__initFields(this)
    BasicTerrainInfo__uset_angle(this, l_angle)
    Return 0
    Return 0
End Function
Function BasicTerrainInfo__new_1%(p_angle%)
    Local this%
    BasicTerrainInfo__clinit()
    this = jnew(jcid_BasicTerrainInfo, jsize_BasicTerrainInfo)
    BasicTerrainInfo__init_1(this, p_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTerrainInfo__m_getAngle_0%(this%)
    Return BasicTerrainInfo__uget_angle(this)
    Return 0
    Return 0
End Function
Function BasicTerrainInfo__m_setAngle_1__pO%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    BasicTerrainInfo__uset_angle(this, l_angle)
    Return 0
    Return 0
End Function

