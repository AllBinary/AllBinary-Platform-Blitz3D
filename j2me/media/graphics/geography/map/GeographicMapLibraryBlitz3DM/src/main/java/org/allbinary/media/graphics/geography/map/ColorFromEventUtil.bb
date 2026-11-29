; jpackage org.allbinary.media.graphics.geography.map
; jclass ColorFromEventUtil extends Object
; jfield ColorFromEventUtil YELLOW COLOR_INT
Global ColorFromEventUtil__sinit% = 0
Global ColorFromEventUtil__sv_instance% = 0
Function ColorFromEventUtil__sget_instance%()
    ColorFromEventUtil__clinit()
    Return ColorFromEventUtil__sv_instance
    Return 0
End Function
Function ColorFromEventUtil__sset_instance%(v%)
    ColorFromEventUtil__clinit()
    ColorFromEventUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ColorFromEventUtil__clinit%()
    If (ColorFromEventUtil__sinit <> 0) Then
        Return 0
    EndIf
    ColorFromEventUtil__sinit = 1
    Object__clinit()
    ColorFromEventUtil__sv_instance = ColorFromEventUtil__new_0()
    Return 0
    Return 0
End Function
Function ColorFromEventUtil__initFields%(this%)
    ColorFromEventUtil__uset_YELLOW(this, jgetf_YELLOW(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorFromEventUtil__uset_COLOR_INT(this, jm_intValue_0(ColorFromEventUtil__uget_YELLOW(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorFromEventUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ColorFromEventUtil__initFields(this)
    Return 0
End Function
Function ColorFromEventUtil__new_0%()
    Local this%
    ColorFromEventUtil__clinit()
    this = jnew(jcid_ColorFromEventUtil, jsize_ColorFromEventUtil)
    ColorFromEventUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorFromEventUtil__s_getInstance_0%()
    ColorFromEventUtil__clinit()
    Return ColorFromEventUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ColorFromEventUtil__m_getForegroundColor_1__pO%(this%, p_gameCanvasInterface%)
    Local l_gameCanvasInterface%, l_color%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    Local l_foregroundBasicColor%
    l_gameCanvasInterface = p_gameCanvasInterface
    l_color = ColorFromEventUtil__uget_YELLOW(this)
    l_geographicMapCompositeInterface = jm_getLayerManager_0(l_gameCanvasInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapInterface <> 0) Then
        l_foregroundBasicColor = jm_getForegroundBasicColor_0(l_geographicMapInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_color = l_foregroundBasicColor
    EndIf
    Return l_color
    Return 0
    Return 0
End Function

