; jpackage org.allbinary.animation.image
; jclass BaseImageAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield BaseImageAnimationFactory animationFactoryImageScaleUtil image animationBehaviorFactory sequenceArray animationFactoryInitializationVisitor scaleProperties
Global BaseImageAnimationFactory__sinit% = 0
Function BaseImageAnimationFactory__clinit%()
    If (BaseImageAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    BaseImageAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__initFields%(this%)
    BaseImageAnimationFactory__uset_animationFactoryImageScaleUtil(this, AnimationFactoryImageScaleUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseImageAnimationFactory__uset_scaleProperties(this, ScaleProperties__sget_instance())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__s_createFactoryBase_5__pOAIIO%(p_image%, p_sequenceArray%, p_width%, p_height%, p_animationBehaviorFactory%)
    Local l_image%, l_sequenceArray%, l_width%, l_height%, l_animationBehaviorFactory%
    BaseImageAnimationFactory__clinit()
    l_image = p_image
    l_sequenceArray = p_sequenceArray
    l_width = p_width
    l_height = p_height
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Return BaseImageAnimationFactory__new_7(l_image, l_sequenceArray, l_width, l_height, 0, 0, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__init_7%(this%, p_image%, p_sequenceArray%, p_width%, p_height%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_image%, l_sequenceArray%, l_width%, l_height%, l_dx%, l_dy%, l_animationBehaviorFactory%
    l_image = p_image
    l_sequenceArray = p_sequenceArray
    l_width = p_width
    l_height = p_height
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseImageAnimationFactory__initFields(this)
    BaseImageAnimationFactory__uset_animationFactoryInitializationVisitor(this, AnimationFactoryInitializationVisitor__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseImageAnimationFactory__uset_image(this, l_image)
    jsetf_width(BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_width)
    jsetf_height(BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_height)
    BaseImageAnimationFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    BaseImageAnimationFactory__uset_sequenceArray(this, l_sequenceArray)
    jsetf_dx(BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_dy(BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__new_7%(p_image%, p_sequenceArray%, p_width%, p_height%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local this%
    BaseImageAnimationFactory__clinit()
    this = jnew(jcid_BaseImageAnimationFactory, jsize_BaseImageAnimationFactory)
    BaseImageAnimationFactory__init_7(this, p_image, p_sequenceArray, p_width, p_height, p_dx, p_dy, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseImageAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), l_instanceId)
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__m_getImage_0%(this%)
    Return BaseImageAnimationFactory__uget_image(this)
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__m_getSequenceArray_0%(this%)
    Return BaseImageAnimationFactory__uget_sequenceArray(this)
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    BaseImageAnimationFactory__uset_scaleProperties(this, l_scaleProperties)
    If (jgetf_shouldScale(BaseImageAnimationFactory__uget_scaleProperties(this)) <> 0) Then
        jsetf_scaleWidth(BaseImageAnimationFactory__uget_scaleProperties(this), jr_d2i((jd((jf(jl2d(jgetf_width(BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)))) * jf(jgetf_scaleX(BaseImageAnimationFactory__uget_scaleProperties(this))))))))
        jsetf_scaleHeight(BaseImageAnimationFactory__uget_scaleProperties(this), jr_d2i((jd((jf(jl2d(jgetf_height(BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)))) * jf(jgetf_scaleY(BaseImageAnimationFactory__uget_scaleProperties(this))))))))
    Else
    EndIf
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__m_getAnimationFactoryInitializationVisitorP_0%(this%)
    Return BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__m_getScalePropertiesP_0%(this%)
    Return BaseImageAnimationFactory__uget_scaleProperties(this)
    Return 0
    Return 0
End Function
Function BaseImageAnimationFactory__m_toString_0%(this%)
    Local l_commonSeps%, l_commonLabels%, l_stringBuffer%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, Object__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HEIGHT_LABEL(l_commonLabels))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getHeight_0(BaseImageAnimationFactory__uget_image(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(BaseImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function

