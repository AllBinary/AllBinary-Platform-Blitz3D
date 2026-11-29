; jpackage org.allbinary.animation.text
; jclass CustomTextBoxIndexedAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield CustomTextBoxIndexedAnimationFactory logUtil scaleProperties maxLength
Global CustomTextBoxIndexedAnimationFactory__sinit% = 0
Function CustomTextBoxIndexedAnimationFactory__clinit%()
    If (CustomTextBoxIndexedAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomTextBoxIndexedAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimationFactory__initFields%(this%)
    CustomTextBoxIndexedAnimationFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimationFactory__init_2%(this%, p_fontSize%, p_maxLength%)
    Local l_fontSize%, l_maxLength%
    l_fontSize = p_fontSize
    l_maxLength = p_maxLength
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomTextBoxIndexedAnimationFactory__initFields(this)
    CustomTextBoxIndexedAnimationFactory__uset_scaleProperties(this, ScaleProperties__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_scaleHeight(CustomTextBoxIndexedAnimationFactory__uget_scaleProperties(this), l_fontSize)
    CustomTextBoxIndexedAnimationFactory__uset_maxLength(this, l_maxLength)
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimationFactory__new_2%(p_fontSize%, p_maxLength%)
    Local this%
    CustomTextBoxIndexedAnimationFactory__clinit()
    this = jnew(jcid_CustomTextBoxIndexedAnimationFactory, jsize_CustomTextBoxIndexedAnimationFactory)
    CustomTextBoxIndexedAnimationFactory__init_2(this, p_fontSize, p_maxLength)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomTextBoxIndexedAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_abToGBUtil%, l_abCanvas%, l_font%, l_customTextBox%
    l_instanceId = p_instanceId
    l_abToGBUtil = ABToGBUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abCanvas = jgetf_abCanvas(l_abToGBUtil)
    l_font = Font__s_getFont_3__hIII(Font__sget_FACE_SYSTEM(), Font__sget_STYLE_PLAIN(), jgetf_scaleHeight(CustomTextBoxIndexedAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_customTextBox = CustomTextBox2__new_8(jm_getCustomCommandListener_0(l_abCanvas), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), CustomTextBoxIndexedAnimationFactory__uget_maxLength(this), TextField__sget_ANY(), l_font, jm_getBackgroundBasicColor_0(jm_getLayerManager_0(l_abCanvas)), jm_getForegroundBasicColor_0(jm_getLayerManager_0(l_abCanvas)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CustomTextBoxIndexedAnimation__new_1(l_customTextBox)
    Return 0
    Return 0
End Function
Function CustomTextBoxIndexedAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%, l_fontSize%
    l_scaleProperties = p_scaleProperties
    l_fontSize = jgetf_scaleHeight(CustomTextBoxIndexedAnimationFactory__uget_scaleProperties(this))
    CustomTextBoxIndexedAnimationFactory__uset_scaleProperties(this, l_scaleProperties)
    If (jgetf_scaleHeight(CustomTextBoxIndexedAnimationFactory__uget_scaleProperties(this)) < 6) Then
        jsetf_scaleHeight(CustomTextBoxIndexedAnimationFactory__uget_scaleProperties(this), l_fontSize)
    EndIf
    Return 0
    Return 0
End Function

