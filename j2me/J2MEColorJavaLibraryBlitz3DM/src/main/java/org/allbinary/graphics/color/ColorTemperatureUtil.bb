; jpackage org.allbinary.graphics.color
; jclass ColorTemperatureUtil extends Object
; jfield ColorTemperatureUtil basicColorFactory
Global ColorTemperatureUtil__sinit% = 0
Global ColorTemperatureUtil__sv_instance% = 0
Function ColorTemperatureUtil__sget_instance%()
    ColorTemperatureUtil__clinit()
    Return ColorTemperatureUtil__sv_instance
    Return 0
End Function
Function ColorTemperatureUtil__sset_instance%(v%)
    ColorTemperatureUtil__clinit()
    ColorTemperatureUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ColorTemperatureUtil__clinit%()
    If (ColorTemperatureUtil__sinit <> 0) Then
        Return 0
    EndIf
    ColorTemperatureUtil__sinit = 1
    Object__clinit()
    ColorTemperatureUtil__sv_instance = ColorTemperatureUtil__new_0()
    Return 0
    Return 0
End Function
Function ColorTemperatureUtil__initFields%(this%)
    ColorTemperatureUtil__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorTemperatureUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ColorTemperatureUtil__initFields(this)
    Return 0
End Function
Function ColorTemperatureUtil__new_0%()
    Local this%
    ColorTemperatureUtil__clinit()
    this = jnew(jcid_ColorTemperatureUtil, jsize_ColorTemperatureUtil)
    ColorTemperatureUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorTemperatureUtil__s_getInstance_0%()
    ColorTemperatureUtil__clinit()
    Return ColorTemperatureUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ColorTemperatureUtil__m_getBasicColor_1__pI%(this%, p_thirdTemp%)
    Local l_thirdTemp%, l_basicColor%
    l_thirdTemp = p_thirdTemp
    l_basicColor = jgetf_RED(ColorTemperatureUtil__uget_basicColorFactory(this))
    If (l_thirdTemp > 3700) Then
        l_basicColor = jgetf_PURPLE(ColorTemperatureUtil__uget_basicColorFactory(this))
    ElseIf (l_thirdTemp > 3200) Then
        l_basicColor = jgetf_BLUE(ColorTemperatureUtil__uget_basicColorFactory(this))
    ElseIf (l_thirdTemp > 2700) Then
        l_basicColor = jgetf_PUCE(ColorTemperatureUtil__uget_basicColorFactory(this))
    ElseIf (l_thirdTemp > 2200) Then
        l_basicColor = jgetf_WHITE(ColorTemperatureUtil__uget_basicColorFactory(this))
    ElseIf (l_thirdTemp > 1700) Then
        l_basicColor = jgetf_GREEN(ColorTemperatureUtil__uget_basicColorFactory(this))
    ElseIf (l_thirdTemp > 1200) Then
        l_basicColor = jgetf_YELLOW(ColorTemperatureUtil__uget_basicColorFactory(this))
    ElseIf (l_thirdTemp > 700) Then
        l_basicColor = jgetf_ORANGE(ColorTemperatureUtil__uget_basicColorFactory(this))
    EndIf
    Return l_basicColor
    Return 0
    Return 0
End Function

