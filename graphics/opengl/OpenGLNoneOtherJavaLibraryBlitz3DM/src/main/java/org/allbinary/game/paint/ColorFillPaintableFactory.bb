; jpackage org.allbinary.game.paint
; jclass ColorFillPaintableFactory extends Object
Global ColorFillPaintableFactory__sinit% = 0
Global ColorFillPaintableFactory__sv_instance% = 0
Function ColorFillPaintableFactory__sget_instance%()
    ColorFillPaintableFactory__clinit()
    Return ColorFillPaintableFactory__sv_instance
    Return 0
End Function
Function ColorFillPaintableFactory__sset_instance%(v%)
    ColorFillPaintableFactory__clinit()
    ColorFillPaintableFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ColorFillPaintableFactory__clinit%()
    If (ColorFillPaintableFactory__sinit <> 0) Then
        Return 0
    EndIf
    ColorFillPaintableFactory__sinit = 1
    Object__clinit()
    ColorFillPaintableFactory__sv_instance = ColorFillPaintableFactory__new_0()
    Return 0
    Return 0
End Function
Function ColorFillPaintableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorFillPaintableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ColorFillPaintableFactory__initFields(this)
    Return 0
End Function
Function ColorFillPaintableFactory__new_0%()
    Local this%
    ColorFillPaintableFactory__clinit()
    this = jnew(jcid_ColorFillPaintableFactory, jsize_ColorFillPaintableFactory)
    ColorFillPaintableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorFillPaintableFactory__s_getInstance_0%()
    ColorFillPaintableFactory__clinit()
    Return ColorFillPaintableFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ColorFillPaintableFactory__m_getInstance_2__pOZ%(this%, p_basicColor%, p_forThreedCanvas%)
    Local l_basicColor%, l_forThreedCanvas%, l_operatingSystem%
    l_basicColor = p_basicColor
    l_forThreedCanvas = p_forThreedCanvas
    l_operatingSystem = jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isOverScan_0(l_operatingSystem) <> 0) Then
        Return OverScanColorFillPaintable__new_1(l_basicColor)
    Else
        Return ColorFillPaintable__new_1(l_basicColor)
    EndIf
    Return 0
    Return 0
End Function

