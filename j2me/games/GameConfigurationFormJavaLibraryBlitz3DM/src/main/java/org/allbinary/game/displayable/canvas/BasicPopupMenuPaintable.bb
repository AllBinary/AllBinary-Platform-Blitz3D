; jpackage org.allbinary.game.displayable.canvas
; jclass BasicPopupMenuPaintable extends Paintable implements UpdateMyFontInterface
; jfield BasicPopupMenuPaintable basicSetColorUtil drawStringUtil label foregroundBasicColor myFontProcessor rectangle BORDER heightOffset offset animationInterface
Global BasicPopupMenuPaintable__sinit% = 0
Global BasicPopupMenuPaintable__sv_NAME% = 0
Function BasicPopupMenuPaintable__sget_NAME%()
    BasicPopupMenuPaintable__clinit()
    Return BasicPopupMenuPaintable__sv_NAME
    Return 0
End Function
Function BasicPopupMenuPaintable__sset_NAME%(v%)
    BasicPopupMenuPaintable__clinit()
    BasicPopupMenuPaintable__sv_NAME = v
    Return v
    Return 0
End Function
Function BasicPopupMenuPaintable__clinit%()
    If (BasicPopupMenuPaintable__sinit <> 0) Then
        Return 0
    EndIf
    BasicPopupMenuPaintable__sinit = 1
    Paintable__clinit()
    BasicPopupMenuPaintable__sv_NAME = jr_str(jls_3ed53fbeb1eab044)
    Return 0
    Return 0
End Function
Function BasicPopupMenuPaintable__initFields%(this%)
    BasicPopupMenuPaintable__uset_basicSetColorUtil(this, BasicColorSetUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPopupMenuPaintable__uset_drawStringUtil(this, DrawVerticalStringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPopupMenuPaintable__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPopupMenuPaintable__init_3%(this%, p_rectangle%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local l_rectangle%, l_backgroundBasicColor%, l_foregroundBasicColor%, jt_0%
    l_rectangle = p_rectangle
    l_backgroundBasicColor = p_backgroundBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPopupMenuPaintable__initFields(this)
    BasicPopupMenuPaintable__uset_foregroundBasicColor(this, l_foregroundBasicColor)
    BasicPopupMenuPaintable__uset_label(this, BasicPopupMenuPaintable__sget_NAME())
    BasicPopupMenuPaintable__uset_rectangle(this, l_rectangle)
    jt_0 = (J2MEUtil__s_isJ2ME_0() <> 0)
    If Not jt_0 Then
        jt_0 = (J2MEUtil__s_isHTML_0() <> 0)
    EndIf
    If jt_0 Then
        BasicPopupMenuPaintable__uset_animationInterface(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        BasicPopupMenuPaintable__uset_animationInterface(this, RectangleFilledAnimation__new_3(jm_getWidth_0(BasicPopupMenuPaintable__uget_rectangle(this)), jm_getHeight_0(BasicPopupMenuPaintable__uget_rectangle(this)), jgetf_TRANSPARENT_GREY(BasicColorFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_1__hO__xRectangle(this, l_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPopupMenuPaintable__new_3%(p_rectangle%, p_backgroundBasicColor%, p_foregroundBasicColor%)
    Local this%
    BasicPopupMenuPaintable__clinit()
    this = jnew(jcid_BasicPopupMenuPaintable, jsize_BasicPopupMenuPaintable)
    BasicPopupMenuPaintable__init_3(this, p_rectangle, p_backgroundBasicColor, p_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicPopupMenuPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_features%, l_isOpenGL%, l_BORDER%, jt_0%, jt_1%, jt_2%, jt_3%
    Local jt_4%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isOpenGL = jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateMeasurement_2__hOS__xGraphics_String(BasicPopupMenuPaintable__uget_drawStringUtil(this), l_graphics, BasicPopupMenuPaintable__uget_label(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_BORDER = 0
    If ((J2MEUtil__s_isHTML_0() <> 0) Or (l_isOpenGL <> 0)) Then
        l_BORDER = jidiv(MyFontProcessor__s_defaultCharWidth_1__hO__xFont(l_font), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_0 = (AndroidUtil__s_isAndroid_0() <> 0)
        If Not jt_0 Then
            jt_0 = (J2MEUtil__s_isJ2SE_0() <> 0)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (SWTUtil__sget_isSWT() <> 0)
        EndIf
        If jt_1 Then
            l_BORDER = MyFontProcessor__s_defaultCharWidth_1__hO__xFont(l_font)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_BORDER = (MyFontProcessor__s_defaultCharWidth_1__hO__xFont(l_font) * 2)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    BasicPopupMenuPaintable__uset_BORDER(this, l_BORDER)
    BasicPopupMenuPaintable__uset_heightOffset(this, (jm_getHeight_0(BasicPopupMenuPaintable__uget_rectangle(this)) - ((jm_getHeight_0(l_font) * jm_length_0(BasicPopupMenuPaintable__sget_NAME())))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isAnyThreed_0(OpenGLFeatureUtil__s_getInstance_0()) <> 0) Then
        BasicPopupMenuPaintable__uset_heightOffset(this, (BasicPopupMenuPaintable__uget_heightOffset(this) - (jm_getHeight_0(l_font) + 2)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (AndroidUtil__s_isAndroid_0() <> 0) Then
            BasicPopupMenuPaintable__uset_heightOffset(this, jm_getHeight_0(l_font))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            BasicPopupMenuPaintable__uset_heightOffset(this, (BasicPopupMenuPaintable__uget_heightOffset(this) - (jm_getHeight_0(l_font) + 2)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jt_4 = this
    jt_3 = (jishr(BasicPopupMenuPaintable__uget_heightOffset(this), 1))
    If (jm_isJOGL_0(SWTJOGLProcessor__s_getInstance_0()) <> 0) Then
        jt_2 = 4
    Else
        jt_2 = 0
    EndIf
    BasicPopupMenuPaintable__uset_offset(jt_4, (jt_3 + (jt_2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPopupMenuPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPopupMenuPaintable__m_init_1__pO%(this%, p_rectangle%)
    Local l_rectangle%, l_width%, l_height%, jt_0%, l_rectangleFilledAnimation%
    l_rectangle = p_rectangle
    BasicPopupMenuPaintable__uset_rectangle(this, l_rectangle)
    l_width = jm_getWidth_0(BasicPopupMenuPaintable__uget_rectangle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(BasicPopupMenuPaintable__uget_rectangle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (J2MEUtil__s_isJ2ME_0() <> 0)
    If Not jt_0 Then
        jt_0 = (J2MEUtil__s_isHTML_0() <> 0)
    EndIf
    If jt_0 Then
    Else
        l_rectangleFilledAnimation = BasicPopupMenuPaintable__uget_animationInterface(this)
        jm_setWidth_1__hI(l_rectangleFilledAnimation, l_width)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setHeight_1__hI(l_rectangleFilledAnimation, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicPopupMenuPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_point%, l_x%, l_y%, l_width%, l_height%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(BasicPopupMenuPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = jm_getPoint_0(BasicPopupMenuPaintable__uget_rectangle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x = jm_getX_0(l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getY_0(l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jm_getWidth_0(BasicPopupMenuPaintable__uget_rectangle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(BasicPopupMenuPaintable__uget_rectangle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(BasicPopupMenuPaintable__uget_animationInterface(this), l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_2__hOO(BasicPopupMenuPaintable__uget_basicSetColorUtil(this), l_graphics, BasicPopupMenuPaintable__uget_foregroundBasicColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintVerticle_5__hOSIII__xGraphics_String_int_int_int(BasicPopupMenuPaintable__uget_drawStringUtil(this), l_graphics, BasicPopupMenuPaintable__uget_label(this), (l_x + BasicPopupMenuPaintable__uget_BORDER(this)), (l_y + BasicPopupMenuPaintable__uget_offset(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawRect_4__hIIII(l_graphics, l_x, l_y, l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3ed53fbeb1eab044 "MENU"

