; jpackage org.allbinary.game.layer
; jclass SelectionHudPaintable extends InitUpdatePaintable implements UpdateMyFontInterface
; jfield SelectionHudPaintable y primitiveLongUtil updateMyFontProcessor myFontProcessor x textX imageX basicColor color width height name animationInterface backgroundColor
Global SelectionHudPaintable__sinit% = 0
Function SelectionHudPaintable__clinit%()
    If (SelectionHudPaintable__sinit <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__sinit = 1
    InitUpdatePaintable__clinit()
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__initFields%(this%)
    SelectionHudPaintable__uset_y(this, (jgetf_STANDARD_BUTTON_SIZE(CommonButtons__s_getInstance_0()) + 17))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_myFontProcessor(this, SelectionHudPaintable__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_basicColor(this, jgetf_BLACK(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_animationInterface(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_backgroundColor(this, jm_intValue_0(jgetf_GREY(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__init_0%(this%)
    InitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__initFields(this)
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_primitiveLongUtil(this, PrimitiveLongUtil__s_createPowerOfTen_1__hI(10000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__new_0%()
    Local this%
    SelectionHudPaintable__clinit()
    this = jnew(jcid_SelectionHudPaintable, jsize_SelectionHudPaintable)
    SelectionHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectionHudPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_commonButtons%, l_font%
    l_graphics = p_graphics
    l_commonButtons = CommonButtons__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHeight_1__hU(this, (jgetf_STANDARD_BUTTON_SIZE(l_commonButtons) + jm_getHeight_0(l_font)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_update_0%(this%)
    Local l_commonButtons%, l_touchButtonLocationHelper%, l_displayInfoSingleton%
    l_commonButtons = CommonButtons__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonLocationHelper = TouchButtonLocationHelper__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfoSingleton = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_x(this, (jgetf_STANDARD_BUTTON_SIZE(l_commonButtons) + jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_textX(this, (jm_getX_0(this) + 4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_width(this, (jm_getLastWidth_0(l_displayInfoSingleton) - (jm_getX_0(this) * 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_imageX(this, ((jm_getWidth_0(this) + jm_getColumnsRemainderHalf_0(l_touchButtonLocationHelper)) - 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionHudPaintable__uset_myFontProcessor(this, SelectionHudPaintable__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_updateSelectionInfo_0%(this%)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_updateInfo_0%(this%)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_getPrimitiveLongUtil_0%(this%)
    Return SelectionHudPaintable__uget_primitiveLongUtil(this)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_setAnimationInterface_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    SelectionHudPaintable__uset_animationInterface(this, l_animationInterface)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_getAnimationInterface_0%(this%)
    Return SelectionHudPaintable__uget_animationInterface(this)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    SelectionHudPaintable__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_getName_0%(this%)
    Return SelectionHudPaintable__uget_name(this)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    SelectionHudPaintable__uset_basicColor(this, l_basicColor)
    jm_setColor_1__hI(this, jm_intValue_0(l_basicColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_getBasicColorP_0%(this%)
    Return SelectionHudPaintable__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_setColor_1__pI%(this%, p_color%)
    Local l_color%
    l_color = p_color
    SelectionHudPaintable__uset_color(this, l_color)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_getColor_0%(this%)
    Return SelectionHudPaintable__uget_color(this)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_getWidth_0%(this%)
    Return SelectionHudPaintable__uget_width(this)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    SelectionHudPaintable__uset_height(this, l_height)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_getHeight_0%(this%)
    Return SelectionHudPaintable__uget_height(this)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_getX_0%(this%)
    Return SelectionHudPaintable__uget_x(this)
    Return 0
    Return 0
End Function
Function SelectionHudPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(SelectionHudPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, SelectionHudPaintable__uget_backgroundColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawRect_4__hIIII(l_graphics, jm_getX_0(this), SelectionHudPaintable__uget_y(this), jm_getWidth_0(this), jm_getHeight_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, jm_getName_0(this), SelectionHudPaintable__uget_textX(this), SelectionHudPaintable__uget_y(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

