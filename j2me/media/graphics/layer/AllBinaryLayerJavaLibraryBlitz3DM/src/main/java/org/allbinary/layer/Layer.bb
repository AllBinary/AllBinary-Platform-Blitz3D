; jpackage org.allbinary.layer
; jclass Layer extends Object
; jfield Layer logUtil x y z width height visible
Global Layer__sinit% = 0
Global Layer__sv_ID% = 0
Function Layer__sget_ID%()
    Layer__clinit()
    Return Layer__sv_ID
    Return 0
End Function
Function Layer__sset_ID%(v%)
    Layer__clinit()
    Layer__sv_ID = v
    Return v
    Return 0
End Function
Function Layer__clinit%()
    If (Layer__sinit <> 0) Then
        Return 0
    EndIf
    Layer__sinit = 1
    Object__clinit()
    Layer__sv_ID = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0)
    Return 0
    Return 0
End Function
Function Layer__initFields%(this%)
    Layer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Layer__uset_z(this, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Layer__uset_visible(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Layer__init_2%(this%, p_width%, p_height%)
    Local l_width%, l_height%
    l_width = p_width
    l_height = p_height
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Layer__initFields(this)
    jm_setLayerWidth_1__hI(this, l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayerHeight_1__hI(this, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Layer__new_2%(p_width%, p_height%)
    Local this%
    Layer__clinit()
    this = jnew(jcid_Layer, jsize_Layer)
    Layer__init_2(this, p_width, p_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Layer__m_setPosition_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Layer__uset_x(this, l_x)
    Layer__uset_y(this, l_y)
    Layer__uset_z(this, l_z)
    Return 0
    Return 0
End Function
Function Layer__m_moveDXY_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    Layer__uset_x(this, (Layer__uget_x(this) + l_dx))
    Layer__uset_y(this, (Layer__uget_y(this) + l_dy))
    Return 0
    Return 0
End Function
Function Layer__m_moveDXYZ_3__pIII%(this%, p_dx%, p_dy%, p_dz%)
    Local l_dx%, l_dy%, l_dz%
    l_dx = p_dx
    l_dy = p_dy
    l_dz = p_dz
    Layer__uset_x(this, (Layer__uget_x(this) + l_dx))
    Layer__uset_y(this, (Layer__uget_y(this) + l_dy))
    Layer__uset_z(this, (Layer__uget_z(this) + l_dz))
    Return 0
    Return 0
End Function
Function Layer__m_getXP_0%(this%)
    Return Layer__uget_x(this)
    Return 0
    Return 0
End Function
Function Layer__m_getYP_0%(this%)
    Return Layer__uget_y(this)
    Return 0
    Return 0
End Function
Function Layer__m_getZP_0%(this%)
    Return Layer__uget_z(this)
    Return 0
    Return 0
End Function
Function Layer__m_getWidth_0%(this%)
    Return Layer__uget_width(this)
    Return 0
    Return 0
End Function
Function Layer__m_getHeight_0%(this%)
    Return Layer__uget_height(this)
    Return 0
    Return 0
End Function
Function Layer__m_getDepth_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function Layer__m_setVisible_1__pZ%(this%, p_visible%)
    Local l_visible%
    l_visible = p_visible
    Layer__uset_visible(this, l_visible)
    Return 0
    Return 0
End Function
Function Layer__m_isVisible_0%(this%)
    Return Layer__uget_visible(this)
    Return 0
    Return 0
End Function
Function Layer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_commonStrings%, l_canvasStrings%
    l_graphics = p_graphics
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvasStrings = CanvasStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Layer__uget_logUtil(this), jgetf_NOT_IMPLEMENTED(l_commonStrings), this, jgetf_PAINT(l_canvasStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Layer__m_setLayerWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    If (l_width < 0) Then
        jthrow(IllegalArgumentException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Layer__uset_width(this, l_width)
    Return 0
    Return 0
End Function
Function Layer__m_setLayerHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    If (l_height < 0) Then
        jthrow(IllegalArgumentException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Layer__uset_height(this, l_height)
    Return 0
    Return 0
End Function
Function Layer__m_toStringAppend_1__pO%(this%, p_stringBuffer%)
    Local l_stringBuffer%
    l_stringBuffer = p_stringBuffer
    Return 0
    Return 0
End Function

