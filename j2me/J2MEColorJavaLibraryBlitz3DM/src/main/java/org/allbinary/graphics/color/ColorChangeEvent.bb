; jpackage org.allbinary.graphics.color
; jclass ColorChangeEvent extends AllBinaryEventObject
; jfield ColorChangeEvent basicColor
Global ColorChangeEvent__sinit% = 0
Function ColorChangeEvent__clinit%()
    If (ColorChangeEvent__sinit <> 0) Then
        Return 0
    EndIf
    ColorChangeEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function ColorChangeEvent__initFields%(this%)
    ColorChangeEvent__uset_basicColor(this, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorChangeEvent__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorChangeEvent__initFields(this)
    Return 0
    Return 0
End Function
Function ColorChangeEvent__new_1%(p_anyType%)
    Local this%
    ColorChangeEvent__clinit()
    this = jnew(jcid_ColorChangeEvent, jsize_ColorChangeEvent)
    ColorChangeEvent__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorChangeEvent__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    ColorChangeEvent__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function ColorChangeEvent__m_getBasicColorP_0%(this%)
    Return ColorChangeEvent__uget_basicColor(this)
    Return 0
    Return 0
End Function

