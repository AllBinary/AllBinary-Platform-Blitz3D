; jpackage org.allbinary.graphics.form.item
; jclass ABCustomGaugeItem extends ABCustomItem
Global ABCustomGaugeItem__sinit% = 0
Global ABCustomGaugeItem__sv_NULL_GAUGE_ITEM% = 0
Function ABCustomGaugeItem__sget_NULL_GAUGE_ITEM%()
    ABCustomGaugeItem__clinit()
    Return ABCustomGaugeItem__sv_NULL_GAUGE_ITEM
    Return 0
End Function
Function ABCustomGaugeItem__sset_NULL_GAUGE_ITEM%(v%)
    ABCustomGaugeItem__clinit()
    ABCustomGaugeItem__sv_NULL_GAUGE_ITEM = v
    Return v
    Return 0
End Function
Function ABCustomGaugeItem__clinit%()
    If (ABCustomGaugeItem__sinit <> 0) Then
        Return 0
    EndIf
    ABCustomGaugeItem__sinit = 1
    ABCustomItem__clinit()
    ABCustomGaugeItem__sv_NULL_GAUGE_ITEM = ABCustomGaugeItem__new_5(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), 1, 0, jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function ABCustomGaugeItem__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABCustomGaugeItem__init_5%(this%, p_label%, p_maxValue%, p_initialValue%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_label%, l_maxValue%, l_initialValue%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_label = p_label
    l_maxValue = p_maxValue
    l_initialValue = p_initialValue
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ABCustomItem__init_3(this, l_label, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ABCustomGaugeItem__initFields(this)
    Return 0
    Return 0
End Function
Function ABCustomGaugeItem__new_5%(p_label%, p_maxValue%, p_initialValue%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    ABCustomGaugeItem__clinit()
    this = jnew(jcid_ABCustomGaugeItem, jsize_ABCustomGaugeItem)
    ABCustomGaugeItem__init_5(this, p_label, p_maxValue, p_initialValue, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

