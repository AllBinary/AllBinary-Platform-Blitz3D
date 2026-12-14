; jpackage org.allbinary.input.motion.button
; jclass TouchButton extends Paintable
; jfield TouchButton logUtil commonStrings touchButtonInput animationInterface hintAnimationInterface rawRectangle xBorder yBorder rectangleP cellPositionP animationX animationY hintAnimationY
Global TouchButton__sinit% = 0
Function TouchButton__clinit%()
    If (TouchButton__sinit <> 0) Then
        Return 0
    EndIf
    TouchButton__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function TouchButton__initFields%(this%)
    TouchButton__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButton__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButton__uset_rectangleP(this, RectangleFactory__sget_SINGLETON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButton__s_createButton_6__pOOOOII%(p_touchButtonInput%, p_touchButtonResource%, p_rawRectangle%, p_cellPosition%, p_xBorder%, p_yBorder%)
    Local l_touchButtonInput%, l_touchButtonResource%, l_rawRectangle%, l_cellPosition%, l_xBorder%
    Local l_yBorder%
    TouchButton__clinit()
    l_touchButtonInput = p_touchButtonInput
    l_touchButtonResource = p_touchButtonResource
    l_rawRectangle = p_rawRectangle
    l_cellPosition = p_cellPosition
    l_xBorder = p_xBorder
    l_yBorder = p_yBorder
    Return TouchButton__new_7(l_touchButtonInput, jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE(l_touchButtonResource)), 0), jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_HINT(l_touchButtonResource)), 0), l_rawRectangle, l_cellPosition, l_xBorder, l_yBorder)
    Return 0
    Return 0
End Function
Function TouchButton__init_7%(this%, p_touchButtonInput%, p_animationInterface%, p_hintAnimationInterface%, p_rawRectangle%, p_cellPosition%, p_xBorder%, p_yBorder%)
    Local l_touchButtonInput%, l_animationInterface%, l_hintAnimationInterface%, l_rawRectangle%
    Local l_cellPosition%, l_xBorder%, l_yBorder%
    l_touchButtonInput = p_touchButtonInput
    l_animationInterface = p_animationInterface
    l_hintAnimationInterface = p_hintAnimationInterface
    l_rawRectangle = p_rawRectangle
    l_cellPosition = p_cellPosition
    l_xBorder = p_xBorder
    l_yBorder = p_yBorder
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButton__initFields(this)
    TouchButton__uset_touchButtonInput(this, l_touchButtonInput)
    TouchButton__uset_animationInterface(this, l_animationInterface)
    TouchButton__uset_hintAnimationInterface(this, l_hintAnimationInterface)
    TouchButton__uset_rawRectangle(this, l_rawRectangle)
    TouchButton__uset_cellPositionP(this, l_cellPosition)
    TouchButton__uset_xBorder(this, l_xBorder)
    TouchButton__uset_yBorder(this, l_yBorder)
    jm_updateRectangle_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(TouchButton__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_727d7a28a5b49fc4)), jm_toString_0(this))), this, jgetf_CONSTRUCTOR(TouchButton__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButton__new_7%(p_touchButtonInput%, p_animationInterface%, p_hintAnimationInterface%, p_rawRectangle%, p_cellPosition%, p_xBorder%, p_yBorder%)
    Local this%
    TouchButton__clinit()
    this = jnew(jcid_TouchButton, jsize_TouchButton)
    TouchButton__init_7(this, p_touchButtonInput, p_animationInterface, p_hintAnimationInterface, p_rawRectangle, p_cellPosition, p_xBorder, p_yBorder)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButton__m_paintHint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintXY_3__hOII__xGraphics_int_int(TouchButton__uget_hintAnimationInterface(this), l_graphics, TouchButton__uget_animationX(this), TouchButton__uget_hintAnimationY(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButton__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintXY_3__hOII__xGraphics_int_int(TouchButton__uget_animationInterface(this), l_graphics, TouchButton__uget_animationX(this), TouchButton__uget_animationY(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButton__m_updateRectangle_0%(this%)
    Local l_pointFactory%, l_x%, l_y%, l_point%, jt_0%, l_e%
    Repeat
        l_pointFactory = PointFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_x = (jm_getWidth_0(TouchButton__uget_rawRectangle(this)) * jm_getColumn_0(TouchButton__uget_cellPositionP(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = (jm_getHeight_0(TouchButton__uget_rawRectangle(this)) * jm_getRow_0(TouchButton__uget_cellPositionP(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        TouchButton__uset_rectangleP(this, Rectangle__new_3(jm_createXY_2__hII(l_pointFactory, (l_x + TouchButton__uget_xBorder(this)), (l_y + TouchButton__uget_yBorder(this))), jm_getWidth_0(TouchButton__uget_rawRectangle(this)), jm_getHeight_0(TouchButton__uget_rawRectangle(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_point = jm_getPoint_0(TouchButton__uget_rectangleP(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        TouchButton__uset_animationX(this, jm_getX_0(l_point))
        If (jexc <> 0) Then
            Exit
        EndIf
        TouchButton__uset_animationY(this, jm_getY_0(l_point))
        If (jexc <> 0) Then
            Exit
        EndIf
        TouchButton__uset_hintAnimationY(this, (TouchButton__uget_animationY(this) - 32))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(TouchButton__uget_logUtil(this), jgetf_EXCEPTION(TouchButton__uget_commonStrings(this)), this, jr_str(jls_4b8e2cb570459553), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButton__m_getCellPosition_0%(this%)
    Return TouchButton__uget_cellPositionP(this)
    Return 0
    Return 0
End Function
Function TouchButton__m_getRectangle_0%(this%)
    Return TouchButton__uget_rectangleP(this)
    Return 0
    Return 0
End Function
Function TouchButton__m_getTouchButtonInput_0%(this%)
    Return TouchButton__uget_touchButtonInput(this)
    Return 0
    Return 0
End Function
Function TouchButton__m_toString_0%(this%)
    Local l_stringBuffer%, l_stringUtil%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9a3e13f2f3bfe984))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, jm_getRectangle_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_baa0ced7bee90978))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, TouchButton__uget_cellPositionP(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_91630ec4b0560aad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, TouchButton__uget_xBorder(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6c556e78b80ce41f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, TouchButton__uget_yBorder(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_4b8e2cb570459553 "updateRectangle"
; jstr jls_6c556e78b80ce41f " yBorder: "
; jstr jls_727d7a28a5b49fc4 "Created: "
; jstr jls_91630ec4b0560aad " xBorder: "
; jstr jls_9a3e13f2f3bfe984 "TouchButton: "
; jstr jls_baa0ced7bee90978 " CellPosition: "

