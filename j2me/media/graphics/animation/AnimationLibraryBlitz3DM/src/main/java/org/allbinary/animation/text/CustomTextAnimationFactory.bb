; jpackage org.allbinary.animation.text
; jclass CustomTextAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield CustomTextAnimationFactory logUtil animationBehaviorFactory basicColor text initScaleHeight dx dy font scaleProperties
Global CustomTextAnimationFactory__sinit% = 0
Function CustomTextAnimationFactory__clinit%()
    If (CustomTextAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomTextAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CustomTextAnimationFactory__initFields%(this%)
    CustomTextAnimationFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextAnimationFactory__uset_basicColor(this, jgetf_BLACK(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextAnimationFactory__uset_dx(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextAnimationFactory__uset_dy(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextAnimationFactory__s_createDXY_5__pSIIIO%(p_text%, p_fontSize%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_text%, l_fontSize%, l_dx%, l_dy%, l_animationBehaviorFactory%, l_customTextAnimationFactory%
    CustomTextAnimationFactory__clinit()
    l_text = p_text
    l_fontSize = p_fontSize
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_customTextAnimationFactory = CustomTextAnimationFactory__new_3(l_text, l_fontSize, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_dx(l_customTextAnimationFactory, l_dx)
    jsetf_dy(l_customTextAnimationFactory, l_dy)
    Return l_customTextAnimationFactory
    Return 0
    Return 0
End Function
Function CustomTextAnimationFactory__init_3%(this%, p_text%, p_fontSize%, p_animationBehaviorFactory%)
    Local l_text%, l_fontSize%, l_animationBehaviorFactory%
    l_text = p_text
    l_fontSize = p_fontSize
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextAnimationFactory__initFields(this)
    CustomTextAnimationFactory__uset_scaleProperties(this, ScaleProperties__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextAnimationFactory__uset_text(this, l_text)
    jsetf_scaleHeight(CustomTextAnimationFactory__uget_scaleProperties(this), (l_fontSize - (jidiv(l_fontSize, 4))))
    CustomTextAnimationFactory__uset_initScaleHeight(this, jgetf_scaleHeight(CustomTextAnimationFactory__uget_scaleProperties(this)))
    CustomTextAnimationFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    CustomTextAnimationFactory__uset_font(this, Font__s_getFont_3__hIII(Font__sget_FACE_SYSTEM(), Font__sget_STYLE_PLAIN(), CustomTextAnimationFactory__uget_initScaleHeight(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextAnimationFactory__new_3%(p_text%, p_fontSize%, p_animationBehaviorFactory%)
    Local this%
    CustomTextAnimationFactory__clinit()
    this = jnew(jcid_CustomTextAnimationFactory, jsize_CustomTextAnimationFactory)
    CustomTextAnimationFactory__init_3(this, p_text, p_fontSize, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomTextAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_customTextAnimation%, jt_0%
    l_instanceId = p_instanceId
    l_customTextAnimation = 0
    jt_0 = (CustomTextAnimationFactory__uget_dx(this) <> 0)
    If Not jt_0 Then
        jt_0 = (CustomTextAnimationFactory__uget_dy(this) <> 0)
    EndIf
    If jt_0 Then
        l_customTextAnimation = AdjustCustomTextAnimation__new_5(CustomTextAnimationFactory__uget_text(this), jgetf_scaleHeight(CustomTextAnimationFactory__uget_scaleProperties(this)), CustomTextAnimationFactory__uget_dx(this), CustomTextAnimationFactory__uget_dy(this), jm_getOrCreateInstance_0(CustomTextAnimationFactory__uget_animationBehaviorFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_customTextAnimation = CustomTextAnimation__new_3(CustomTextAnimationFactory__uget_text(this), jgetf_scaleHeight(CustomTextAnimationFactory__uget_scaleProperties(this)), jm_getOrCreateInstance_0(CustomTextAnimationFactory__uget_animationBehaviorFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setBasicColorP_1__hO(l_customTextAnimation, CustomTextAnimationFactory__uget_basicColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_customTextAnimation
    Return 0
    Return 0
End Function
Function CustomTextAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function
Function CustomTextAnimationFactory__m_getWidth_0%(this%)
    Return jm_stringWidth_1__hS(CustomTextAnimationFactory__uget_font(this), CustomTextAnimationFactory__uget_text(this))
    Return 0
    Return 0
End Function
Function CustomTextAnimationFactory__m_getHeight_0%(this%)
    Return jm_getHeight_0(CustomTextAnimationFactory__uget_font(this))
    Return 0
    Return 0
End Function

