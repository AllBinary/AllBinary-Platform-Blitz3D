; jpackage org.allbinary.graphics.font
; jclass UpdateMyFontProcessor extends MyFontProcessor
; jfield UpdateMyFontProcessor updateMeasurementProcessor
Global UpdateMyFontProcessor__sinit% = 0
Function UpdateMyFontProcessor__clinit%()
    If (UpdateMyFontProcessor__sinit <> 0) Then
        Return 0
    EndIf
    UpdateMyFontProcessor__sinit = 1
    MyFontProcessor__clinit()
    Return 0
    Return 0
End Function
Function UpdateMyFontProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function UpdateMyFontProcessor__init_1%(this%, p_keyValueDrawCharArray%)
    Local l_keyValueDrawCharArray%
    l_keyValueDrawCharArray = p_keyValueDrawCharArray
    MyFontProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateMyFontProcessor__initFields(this)
    UpdateMyFontProcessor__uset_updateMeasurementProcessor(this, l_keyValueDrawCharArray)
    Return 0
    Return 0
End Function
Function UpdateMyFontProcessor__new_1%(p_keyValueDrawCharArray%)
    Local this%
    UpdateMyFontProcessor__clinit()
    this = jnew(jcid_UpdateMyFontProcessor, jsize_UpdateMyFontProcessor)
    UpdateMyFontProcessor__init_1(this, p_keyValueDrawCharArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpdateMyFontProcessor__m_process_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_updateMeasurement_1__hO__xGraphics(UpdateMyFontProcessor__uget_updateMeasurementProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

