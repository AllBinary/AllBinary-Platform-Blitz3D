; jpackage org.allbinary.input.motion.button
; jclass FullTouchButton extends TouchButton
Global FullTouchButton__sinit% = 0
Function FullTouchButton__clinit%()
    If (FullTouchButton__sinit <> 0) Then
        Return 0
    EndIf
    FullTouchButton__sinit = 1
    TouchButton__clinit()
    Return 0
    Return 0
End Function
Function FullTouchButton__initFields%(this%)
    Return 0
    Return 0
End Function
Function FullTouchButton__s_createButton_6__pOOOOII%(p_touchButtonInput%, p_touchButtonResource%, p_rawRectangle%, p_cellPosition%, p_xBorder%, p_yBorder%)
    Local l_touchButtonInput%, l_touchButtonResource%, l_rawRectangle%, l_cellPosition%, l_xBorder%
    Local l_yBorder%
    FullTouchButton__clinit()
    l_touchButtonInput = p_touchButtonInput
    l_touchButtonResource = p_touchButtonResource
    l_rawRectangle = p_rawRectangle
    l_cellPosition = p_cellPosition
    l_xBorder = p_xBorder
    l_yBorder = p_yBorder
    Return FullTouchButton__new_7(l_touchButtonInput, jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE(l_touchButtonResource)), 0), jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_HINT(l_touchButtonResource)), 0), l_rawRectangle, l_cellPosition, l_xBorder, l_yBorder)
    Return 0
    Return 0
End Function
Function FullTouchButton__init_7%(this%, p_touchButtonInput%, p_animationInterface%, p_hintAnimationInterface%, p_rawRectangle%, p_cellPosition%, p_xBorder%, p_yBorder%)
    Local l_touchButtonInput%, l_animationInterface%, l_hintAnimationInterface%, l_rawRectangle%
    Local l_cellPosition%, l_xBorder%, l_yBorder%
    l_touchButtonInput = p_touchButtonInput
    l_animationInterface = p_animationInterface
    l_hintAnimationInterface = p_hintAnimationInterface
    l_rawRectangle = p_rawRectangle
    l_cellPosition = p_cellPosition
    l_xBorder = p_xBorder
    l_yBorder = p_yBorder
    TouchButton__init_7(this, l_touchButtonInput, l_animationInterface, l_hintAnimationInterface, l_rawRectangle, l_cellPosition, l_xBorder, l_yBorder)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FullTouchButton__initFields(this)
    Return 0
    Return 0
End Function
Function FullTouchButton__new_7%(p_touchButtonInput%, p_animationInterface%, p_hintAnimationInterface%, p_rawRectangle%, p_cellPosition%, p_xBorder%, p_yBorder%)
    Local this%
    FullTouchButton__clinit()
    this = jnew(jcid_FullTouchButton, jsize_FullTouchButton)
    FullTouchButton__init_7(this, p_touchButtonInput, p_animationInterface, p_hintAnimationInterface, p_rawRectangle, p_cellPosition, p_xBorder, p_yBorder)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FullTouchButton__m_updateRectangle_0%(this%)
    Local l_pointFactory%, l_x%, l_y%, l_point%, jt_0%, l_e%
    Repeat
        l_pointFactory = PointFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_x = (jm_getWidth_0(FullTouchButton__uget_rawRectangle(this)) * jm_getColumn_0(FullTouchButton__uget_cellPositionP(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = (jm_getHeight_0(FullTouchButton__uget_rawRectangle(this)) * jm_getRow_0(FullTouchButton__uget_cellPositionP(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        FullTouchButton__uset_rectangleP(this, Rectangle__new_3(jm_createXY_2__hII(l_pointFactory, l_x, l_y), (jm_getWidth_0(FullTouchButton__uget_rawRectangle(this)) + ((2 * FullTouchButton__uget_xBorder(this)))), (jm_getHeight_0(FullTouchButton__uget_rawRectangle(this)) + ((2 * FullTouchButton__uget_yBorder(this))))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_point = jm_getPoint_0(FullTouchButton__uget_rectangleP(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        FullTouchButton__uset_animationX(this, (jm_getX_0(l_point) + FullTouchButton__uget_xBorder(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        FullTouchButton__uset_animationY(this, (jm_getY_0(l_point) + FullTouchButton__uget_yBorder(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        FullTouchButton__uset_hintAnimationY(this, jishr((FullTouchButton__uget_animationY(this) - jm_getHeight_0(FullTouchButton__uget_rectangleP(this))), 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(FullTouchButton__uget_logUtil(this), jgetf_EXCEPTION(FullTouchButton__uget_commonStrings(this)), this, jr_str(jls_4b8e2cb570459553), l_e)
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
; jstr jls_4b8e2cb570459553 "updateRectangle"

