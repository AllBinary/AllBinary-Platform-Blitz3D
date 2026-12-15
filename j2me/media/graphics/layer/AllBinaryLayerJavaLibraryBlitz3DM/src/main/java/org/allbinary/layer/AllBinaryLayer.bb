; jpackage org.allbinary.layer
; jclass AllBinaryLayer extends Layer implements LayerInterface
; jfield AllBinaryLayer viewPositionEvent halfWidth halfHeight name viewPosition
Global AllBinaryLayer__sinit% = 0
Global AllBinaryLayer__sv_NULL_ALLBINARY_LAYER% = 0
Function AllBinaryLayer__sget_NULL_ALLBINARY_LAYER%()
    AllBinaryLayer__clinit()
    Return AllBinaryLayer__sv_NULL_ALLBINARY_LAYER
    Return 0
End Function
Function AllBinaryLayer__sset_NULL_ALLBINARY_LAYER%(v%)
    AllBinaryLayer__clinit()
    AllBinaryLayer__sv_NULL_ALLBINARY_LAYER = v
    Return v
    Return 0
End Function
Global AllBinaryLayer__sv_TYPE% = 0
Function AllBinaryLayer__sget_TYPE%()
    AllBinaryLayer__clinit()
    Return AllBinaryLayer__sv_TYPE
    Return 0
End Function
Function AllBinaryLayer__sset_TYPE%(v%)
    AllBinaryLayer__clinit()
    AllBinaryLayer__sv_TYPE = v
    Return v
    Return 0
End Function
Function AllBinaryLayer__clinit%()
    If (AllBinaryLayer__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryLayer__sinit = 1
    Layer__clinit()
    AllBinaryLayer__sv_NULL_ALLBINARY_LAYER = AllBinaryLayer__new_3(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), RectangleFactory__sget_SINGLETON(), ViewPositionBase__sget_NULL_VIEW_POSITION())
    AllBinaryLayer__sv_TYPE = jr_str(jls_d898dfa6096ecaa8)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__initFields%(this%)
    AllBinaryLayer__uset_viewPositionEvent(this, ViewPositionEvent__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayer__uset_viewPosition(this, ViewPositionBase__sget_NULL_VIEW_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayer__init_3%(this%, p_name%, p_rectangle%, p_viewPosition%)
    Local l_name%, l_rectangle%, l_viewPosition%, l_localName%, l_point%
    l_name = p_name
    l_rectangle = p_rectangle
    l_viewPosition = p_viewPosition
    Layer__init_2(this, jm_getWidth_0(l_rectangle), jm_getHeight_0(l_rectangle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayer__initFields(this)
    l_localName = 0
    l_localName = jm_toString_0(jm_append_1__hU(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_name), jgetf_COLON(CommonSeps__s_getInstance_0())), Integer__s_toHexString_1__hI(jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayer__uset_name(this, l_localName)
    l_point = jm_getPoint_0(l_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPosition_3__hUUU(this, jm_getX_0(l_point), jm_getY_0(l_point), jm_getZ_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHalfWidth_1__hI(this, (jishr(jm_getWidth_0(this), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHalfHeight_1__hI(this, (jishr(jm_getHeight_0(this), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayer__uset_viewPosition(this, l_viewPosition)
    jm_setAllbinaryLayer_1__hO(AllBinaryLayer__uget_viewPosition(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayer__new_3%(p_name%, p_rectangle%, p_viewPosition%)
    Local this%
    AllBinaryLayer__clinit()
    this = jnew(jcid_AllBinaryLayer, jsize_AllBinaryLayer)
    AllBinaryLayer__init_3(this, p_name, p_rectangle, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryLayer__m_setPosition_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Layer__m_setPosition_3__hIII(this, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_moveDXYZ_3__pIII%(this%, p_dx%, p_dy%, p_dz%)
    Local l_dx%, l_dy%, l_dz%
    l_dx = p_dx
    l_dy = p_dy
    l_dz = p_dz
    Layer__m_moveDXYZ_3__hIII(this, l_dx, l_dy, l_dz)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getXP_0%(this%)
    Return Layer__m_getXP_0(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getYP_0%(this%)
    Return Layer__m_getYP_0(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getZP_0%(this%)
    Return Layer__m_getZP_0(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getWidth_0%(this%)
    Return Layer__m_getWidth_0(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getHeight_0%(this%)
    Return Layer__m_getHeight_0(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_setVisible_1__pZ%(this%, p_visible%)
    Local l_visible%
    l_visible = p_visible
    Layer__m_setVisible_1__hZ(this, l_visible)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_isVisible_0%(this%)
    Return Layer__m_isVisible_0(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_paint_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Layer__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_onChangeEvent_1__pO__xViewPositionEvent%(this%, p_layerManagerEvent%)
    Local l_layerManagerEvent%
    l_layerManagerEvent = p_layerManagerEvent
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_paintThreed_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getX2_0%(this%)
    Return (jm_getXP_0(this) + jm_getWidth_0(this))
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getY2_0%(this%)
    Return (jm_getYP_0(this) + jm_getHeight_0(this))
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getZ2_0%(this%)
    Return ((jm_getZP_0(this) + jm_getDepth_0(this)))
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getName_0%(this%)
    Return AllBinaryLayer__uget_name(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_setHalfWidth_1__pI%(this%, p_halfWidth%)
    Local l_halfWidth%
    l_halfWidth = p_halfWidth
    AllBinaryLayer__uset_halfWidth(this, l_halfWidth)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getHalfWidth_0%(this%)
    Return AllBinaryLayer__uget_halfWidth(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_setHalfHeight_1__pI%(this%, p_halfHeight%)
    Local l_halfHeight%
    l_halfHeight = p_halfHeight
    AllBinaryLayer__uset_halfHeight(this, l_halfHeight)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getHalfHeight_0%(this%)
    Return AllBinaryLayer__uget_halfHeight(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getHalfDepth_0%(this%)
    Return jidiv(jm_getDepth_0(this), 2)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getViewPosition_0%(this%)
    Return AllBinaryLayer__uget_viewPosition(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_setViewPosition_1__pO__xViewPositionBase%(this%, p_viewPosition%)
    Local l_viewPosition%
    l_viewPosition = p_viewPosition
    AllBinaryLayer__uset_viewPosition(this, l_viewPosition)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getGroupInterface_0%(this%)
    Return jgetf_NONE_ARRAY(BasicGroupFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_implmentsTickableInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_implmentsGameInputInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_implmentsArtificialIntelligenceCompositeInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_implmentsCollidableInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_implementsThreedInterface_0%(this%)
    Return jm_isAnyThreed_0(OpenGLFeatureUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getType_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_getMultiPlayerType_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_toStringAppend_1__pO__xStringMaker%(this%, p_stringBuffer%)
    Local l_stringBuffer%, l_commonSeps%, l_positionStrings%, l_commonLabels%
    l_stringBuffer = p_stringBuffer
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_positionStrings = PositionStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COLON(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, AllBinaryLayer__sget_TYPE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getType_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jgetf_X_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getXP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jgetf_Y_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getYP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jgetf_Z_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getZP_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WIDTH_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getWidth_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getHeight_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayer__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_toStringAppend_1__hO__xStringMaker(this, l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_d898dfa6096ecaa8 "Type: "

