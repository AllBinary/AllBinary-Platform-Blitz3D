; jpackage org.allbinary.game.layer
; jclass RTSLayer2LogHelper extends Object
Global RTSLayer2LogHelper__sinit% = 0
Global RTSLayer2LogHelper__sv_instance% = 0
Function RTSLayer2LogHelper__sget_instance%()
    RTSLayer2LogHelper__clinit()
    Return RTSLayer2LogHelper__sv_instance
    Return 0
End Function
Function RTSLayer2LogHelper__sset_instance%(v%)
    RTSLayer2LogHelper__clinit()
    RTSLayer2LogHelper__sv_instance = v
    Return v
    Return 0
End Function
Function RTSLayer2LogHelper__clinit%()
    If (RTSLayer2LogHelper__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayer2LogHelper__sinit = 1
    Object__clinit()
    RTSLayer2LogHelper__sv_instance = RTSLayer2LogHelper__new_0()
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RTSLayer2LogHelper__initFields(this)
    Return 0
End Function
Function RTSLayer2LogHelper__new_0%()
    Local this%
    RTSLayer2LogHelper__clinit()
    this = jnew(jcid_RTSLayer2LogHelper, jsize_RTSLayer2LogHelper)
    RTSLayer2LogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayer2LogHelper__s_getInstance_0%()
    RTSLayer2LogHelper__clinit()
    Return RTSLayer2LogHelper__sget_instance()
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_steeringUp_1__pO%(this%, p_pathFindingLayerInterface%)
    Local l_pathFindingLayerInterface%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_steeringFireOrStop_1__pO%(this%, p_pathFindingLayerInterface%)
    Local l_pathFindingLayerInterface%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_buildingAbove_1__pO%(this%, p_pathFindingLayerInterface%)
    Local l_pathFindingLayerInterface%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_buildingChaseLeft_2__pOI%(this%, p_pathFindingLayerInterface%, p_angle%)
    Local l_pathFindingLayerInterface%, l_angle%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    l_angle = p_angle
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_buildingChaseRight_2__pOI%(this%, p_pathFindingLayerInterface%, p_angle%)
    Local l_pathFindingLayerInterface%, l_angle%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    l_angle = p_angle
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_buildingDown_1__pO%(this%, p_pathFindingLayerInterface%)
    Local l_pathFindingLayerInterface%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_buildingChaseDown_2__pOI%(this%, p_pathFindingLayerInterface%, p_angle%)
    Local l_pathFindingLayerInterface%, l_angle%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    l_angle = p_angle
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_buildingChaseUp_2__pOI%(this%, p_pathFindingLayerInterface%, p_angle%)
    Local l_pathFindingLayerInterface%, l_angle%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    l_angle = p_angle
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_buildingLeft_0%(this%)
    Return 0
    Return 0
End Function
Function RTSLayer2LogHelper__m_buildingRight_0%(this%)
    Return 0
    Return 0
End Function

