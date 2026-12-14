; jpackage org.allbinary.game.layer
; jclass AllBinaryGameLayer extends AllBinaryLayer implements ViewPositionEventListenerInterface OpenGLSurfaceChangedInterface
; jfield AllBinaryGameLayer commonStrings basicSetColorUtil RED paintable gameKeyEventList
Global AllBinaryGameLayer__sinit% = 0
Function AllBinaryGameLayer__clinit%()
    If (AllBinaryGameLayer__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayer__sinit = 1
    AllBinaryLayer__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__initFields%(this%)
    AllBinaryGameLayer__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayer__uset_basicSetColorUtil(this, BasicColorSetUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayer__uset_RED(this, jgetf_RED(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayer__uset_paintable(this, AllBinaryGameLayer__s_createPaintable_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayer__uset_gameKeyEventList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__s_createPaintable_0%()
    AllBinaryGameLayer__clinit()
    If (SWTUtil__sget_isSWT() <> 0) Then
        Return SWTBlackPaintable__new_0()
    EndIf
    Return NullPaintable__s_getInstance_0()
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__init_3%(this%, p_name%, p_layerInfo%, p_viewPosition%)
    Local l_name%, l_layerInfo%, l_viewPosition%
    l_name = p_name
    l_layerInfo = p_layerInfo
    l_viewPosition = p_viewPosition
    AllBinaryLayer__init_3(this, l_name, l_layerInfo, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayer__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__new_3%(p_name%, p_layerInfo%, p_viewPosition%)
    Local this%
    AllBinaryGameLayer__clinit()
    this = jnew(jcid_AllBinaryGameLayer, jsize_AllBinaryGameLayer)
    AllBinaryGameLayer__init_3(this, p_name, p_layerInfo, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryGameLayer__m_set_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(AllBinaryGameLayer__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_move_0%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_getGameKeyEventList_0%(this%)
    Return AllBinaryGameLayer__uget_gameKeyEventList(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_processInput_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(AllBinaryGameLayer__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(AllBinaryGameLayer__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_onViewPositionChangeEvent_0%(this%)
    jm_onChangeEvent_1__hU(this, AllBinaryGameLayer__uget_viewPositionEvent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_onChangeEvent_1__pO%(this%, p_layerManagerEvent%)
    Local l_layerManagerEvent%
    l_layerManagerEvent = p_layerManagerEvent
    If (GameLayerUtil__s_isOnScreen_1__hO(this) <> 0) Then
        jm_setVisible_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setVisible_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_paintFirst_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(AllBinaryGameLayer__uget_paintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_paintDebug_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%, l_viewX%, l_viewY%
    l_graphics = p_graphics
    l_viewPosition = jm_getViewPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewX = jm_getX_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewY = jm_getY_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_2__hOO(AllBinaryGameLayer__uget_basicSetColorUtil(this), l_graphics, AllBinaryGameLayer__uget_RED(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawRect_4__hIIII(l_graphics, l_viewX, l_viewY, jm_getWidth_0(this), jm_getHeight_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_setWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    AllBinaryLayer__m_setLayerWidth_1__hI(this, l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHalfWidth_1__hI(this, jishr(l_width, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameLayer__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    AllBinaryLayer__m_setLayerHeight_1__hI(this, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHalfHeight_1__hI(this, jishr(l_height, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

