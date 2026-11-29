; jpackage org.allbinary.graphics.form.item
; jclass CustomCustomItem extends ABCustomItem implements UpdateMyFontInterface
; jfield CustomCustomItem updateMyFontProcessor myFontProcessor
Global CustomCustomItem__sinit% = 0
Function CustomCustomItem__clinit%()
    If (CustomCustomItem__sinit <> 0) Then
        Return 0
    EndIf
    CustomCustomItem__sinit = 1
    ABCustomItem__clinit()
    Return 0
    Return 0
End Function
Function CustomCustomItem__initFields%(this%)
    CustomCustomItem__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomCustomItem__uset_myFontProcessor(this, CustomCustomItem__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomCustomItem__init_3%(this%, p_label%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_label%, l_backgroundBasicColor%, l_foregroundBasicColor%
    l_label = p_label
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    ABCustomItem__init_3(this, l_label, l_backgroundBasicColor, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomCustomItem__initFields(this)
    Return 0
    Return 0
End Function
Function CustomCustomItem__new_3%(p_label%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    CustomCustomItem__clinit()
    this = jnew(jcid_CustomCustomItem, jsize_CustomCustomItem)
    CustomCustomItem__init_3(this, p_label, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomCustomItem__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

