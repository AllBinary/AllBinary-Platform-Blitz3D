; jpackage org.allbinary.animation.image
; jclass LazyImageRotationAnimation extends RotationAnimation
; jfield LazyImageRotationAnimation logUtil layoutIndex instanceId animationInterfaceFactoryInterface NULL_INDEX_ANIMATION animation scaleProperties
Global LazyImageRotationAnimation__sinit% = 0
Global LazyImageRotationAnimation__sv_SET_REAL_ANIMATION% = 0
Function LazyImageRotationAnimation__sget_SET_REAL_ANIMATION%()
    LazyImageRotationAnimation__clinit()
    Return LazyImageRotationAnimation__sv_SET_REAL_ANIMATION
    Return 0
End Function
Function LazyImageRotationAnimation__sset_SET_REAL_ANIMATION%(v%)
    LazyImageRotationAnimation__clinit()
    LazyImageRotationAnimation__sv_SET_REAL_ANIMATION = v
    Return v
    Return 0
End Function
Function LazyImageRotationAnimation__clinit%()
    If (LazyImageRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    LazyImageRotationAnimation__sinit = 1
    RotationAnimation__clinit()
    LazyImageRotationAnimation__sv_SET_REAL_ANIMATION = jr_str(jls_325df2c02a93359c)
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__initFields%(this%)
    LazyImageRotationAnimation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LazyImageRotationAnimation__uset_scaleProperties(this, ScaleProperties__sget_instance())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__init_5%(this%, p_layoutIndex%, p_instanceId%, p_scaleProperties%, p_animationInterfaceFactoryInterface%, p_animationBehavior%)
    Local l_layoutIndex%, l_instanceId%, l_scaleProperties%, l_animationInterfaceFactoryInterface%
    Local l_animationBehavior%, l_imageCache%
    l_layoutIndex = p_layoutIndex
    l_instanceId = p_instanceId
    l_scaleProperties = p_scaleProperties
    l_animationInterfaceFactoryInterface = p_animationInterfaceFactoryInterface
    l_animationBehavior = p_animationBehavior
    RotationAnimation__init_3(this, AngleInfo__s_getInstance_1__hI(jgetf_QUARTER_TOTAL_ANGLE(AngleFactory__s_getInstance_0())), CircularIndexUtil__s_createInstance_1__hI(4), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LazyImageRotationAnimation__initFields(this)
    LazyImageRotationAnimation__uset_layoutIndex(this, l_layoutIndex)
    LazyImageRotationAnimation__uset_instanceId(this, l_instanceId)
    LazyImageRotationAnimation__uset_animationInterfaceFactoryInterface(this, l_animationInterfaceFactoryInterface)
    l_imageCache = ImageCacheFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_imageCache, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LazyImageRotationAnimation__uset_scaleProperties(this, l_scaleProperties)
    LazyImageRotationAnimation__uset_NULL_INDEX_ANIMATION(this, jm_getInstance_1__hI(NullRotationAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LazyImageRotationAnimation__uset_animation(this, ActualRotationAnimation__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__new_5%(p_layoutIndex%, p_instanceId%, p_scaleProperties%, p_animationInterfaceFactoryInterface%, p_animationBehavior%)
    Local this%
    LazyImageRotationAnimation__clinit()
    this = jnew(jcid_LazyImageRotationAnimation, jsize_LazyImageRotationAnimation)
    LazyImageRotationAnimation__init_5(this, p_layoutIndex, p_instanceId, p_scaleProperties, p_animationInterfaceFactoryInterface, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LazyImageRotationAnimation__m_setRealAnimation_0%(this%)
    Local l_animation%, jt_0%, l_e%
    Repeat
        l_animation = LazyImageRotationAnimation__uget_animation(this)
        jm_setInitialScale_1__hO(LazyImageRotationAnimation__uget_animationInterfaceFactoryInterface(this), LazyImageRotationAnimation__uget_scaleProperties(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        LazyImageRotationAnimation__uset_animation(this, jm_getInstance_1__hI(LazyImageRotationAnimation__uget_animationInterfaceFactoryInterface(this), LazyImageRotationAnimation__uget_instanceId(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setState_1__hO(LazyImageRotationAnimation__uget_animation(this), l_animation)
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
        jm_put_4__hSOSU(LazyImageRotationAnimation__uget_logUtil(this), jgetf_EXCEPTION(LazyImageRotationAnimation__uget_commonStrings(this)), this, LazyImageRotationAnimation__sget_SET_REAL_ANIMATION(), l_e)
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
Function LazyImageRotationAnimation__m_setScale_2__pDD%(this%, p_scaleX%, p_scaleY%)
    Local l_scaleX%, l_scaleY%
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    jm_setScale_2__hDD(LazyImageRotationAnimation__uget_animation(this), l_scaleX, l_scaleY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getAnimationBehavior_0%(this%)
    Return jm_getAnimationBehavior_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_set_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    jm_set_1__hO(LazyImageRotationAnimation__uget_animation(this), l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_setAlpha_1__pI%(this%, p_alpha%)
    Local l_alpha%
    l_alpha = p_alpha
    jm_setAlpha_1__hI(LazyImageRotationAnimation__uget_animation(this), l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    jm_setDx_1__hI(LazyImageRotationAnimation__uget_animation(this), l_dx)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    jm_setDy_1__hI(LazyImageRotationAnimation__uget_animation(this), l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_setMaxScale_2__pDD%(this%, p_maxScaleX%, p_maxScaleY%)
    Local l_maxScaleX%, l_maxScaleY%
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    jm_setMaxScale_2__hDD(LazyImageRotationAnimation__uget_animation(this), l_maxScaleX, l_maxScaleY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_nextRotation_0%(this%)
    Local l_rotationAnimation%
    l_rotationAnimation = (LazyImageRotationAnimation__uget_animation(this))
    jm_nextRotation_0(l_rotationAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_previousRotation_0%(this%)
    Local l_rotationAnimation%
    l_rotationAnimation = (LazyImageRotationAnimation__uget_animation(this))
    jm_previousRotation_0(l_rotationAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_nextRotationX_0%(this%)
    Local l_rotationAnimation%
    l_rotationAnimation = (LazyImageRotationAnimation__uget_animation(this))
    jm_nextRotationX_0(l_rotationAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_previousRotationX_0%(this%)
    Local l_rotationAnimation%
    l_rotationAnimation = (LazyImageRotationAnimation__uget_animation(this))
    jm_previousRotationX_0(l_rotationAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_nextRotationZ_0%(this%)
    Local l_rotationAnimation%
    l_rotationAnimation = (LazyImageRotationAnimation__uget_animation(this))
    jm_nextRotationZ_0(l_rotationAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_previousRotationZ_0%(this%)
    Local l_rotationAnimation%
    l_rotationAnimation = (LazyImageRotationAnimation__uget_animation(this))
    jm_previousRotationZ_0(l_rotationAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_changeBasicColor_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    jm_changeBasicColor_1__hO(LazyImageRotationAnimation__uget_animation(this), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getBasicColorP_0%(this%)
    Return jm_getBasicColorP_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getChangeBasicColor_0%(this%)
    Return jm_getChangeBasicColor_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getChangeColor_0%(this%)
    Return jm_getChangeColor_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getColor_0%(this%)
    Return jm_getColor_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getDx_0%(this%)
    Return jm_getDx_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getDy_0%(this%)
    Return jm_getDy_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_isThreed_0%(this%)
    Return jm_isThreed_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_nextFrame_0%(this%)
    jm_nextFrame_0(LazyImageRotationAnimation__uget_animation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_reset_0%(this%)
    jm_reset_0(LazyImageRotationAnimation__uget_animation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setFrame_1__hI(LazyImageRotationAnimation__uget_animation(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getFrame_0%(this%)
    Return jm_getFrame_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getAnimationSize_0%(this%)
    Return jm_getAnimationSize_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getSize_0%(this%)
    Return jm_getSize_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_previousFrame_0%(this%)
    jm_previousFrame_0(LazyImageRotationAnimation__uget_animation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_isLastFrame_0%(this%)
    Return jm_isLastFrame_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    jm_setSequence_1__hA(LazyImageRotationAnimation__uget_animation(this), l_sequence)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getSequence_0%(this%)
    Return jm_getSequence_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getWidth_0%(this%)
    Return jm_getWidth_0(LazyImageRotationAnimation__uget_animation(this))
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, jt_0%, l_e%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Repeat
        jm_paintXY_3__hOII(LazyImageRotationAnimation__uget_animation(this), l_graphics, l_x, l_y)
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
        jm_put_4__hSOSU(LazyImageRotationAnimation__uget_logUtil(this), jgetf_EXCEPTION(LazyImageRotationAnimation__uget_commonStrings(this)), this, jgetf_PROCESS(LazyImageRotationAnimation__uget_commonStrings(this)), l_e)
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
Function LazyImageRotationAnimation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%, jt_0%, l_e%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Repeat
        jm_paintThreedXYZ_4__hOIII(LazyImageRotationAnimation__uget_animation(this), l_graphics, l_x, l_y, l_z)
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
        jm_put_4__hSOSU(LazyImageRotationAnimation__uget_logUtil(this), jgetf_EXCEPTION(LazyImageRotationAnimation__uget_commonStrings(this)), this, jgetf_PROCESS(LazyImageRotationAnimation__uget_commonStrings(this)), l_e)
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
Function LazyImageRotationAnimation__m_toString_0%(this%)
    Local l_commonSeps%, l_image%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_image = jm_getImage_0(LazyImageRotationAnimation__uget_animationInterfaceFactoryInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hU(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), RotationAnimation__m_toString_0(this)), jgetf_SPACE(l_commonSeps)), jm_getName_0(l_image)), jgetf_SPACE(l_commonSeps)), jm_getWidth_0(l_image)), jgetf_SPACE(l_commonSeps)), jm_getHeight_0(l_image)))
    Return 0
    Return 0
End Function
; jclass ActualRotationAnimation extends RotationAnimation
; jfield ActualRotationAnimation lazyImageRotationAnimation index
; jouter ActualRotationAnimation LazyImageRotationAnimation
Global ActualRotationAnimation__sinit% = 0
Function ActualRotationAnimation__clinit%()
    If (ActualRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ActualRotationAnimation__sinit = 1
    RotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function ActualRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__init_1%(this%, p_lazyImageRotationAnimation%)
    Local l_lazyImageRotationAnimation%
    l_lazyImageRotationAnimation = p_lazyImageRotationAnimation
    RotationAnimation__init_3(this, AngleInfo__s_getInstance_1__hI(jgetf_QUARTER_TOTAL_ANGLE(AngleFactory__s_getInstance_0())), CircularIndexUtil__s_createInstance_1__hI(4), LazyImageRotationAnimation__uget_animationBehavior(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LazyImageRotationAnimation__initFields(this)
    LazyImageRotationAnimation__uset_lazyImageRotationAnimation(this, l_lazyImageRotationAnimation)
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__new_1%(p_lazyImageRotationAnimation%)
    Local this%
    LazyImageRotationAnimation__clinit()
    this = jnew(jcid_LazyImageRotationAnimation, jsize_LazyImageRotationAnimation)
    LazyImageRotationAnimation__init_1(this, p_lazyImageRotationAnimation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LazyImageRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    LazyImageRotationAnimation__uset_index(this, l_index)
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_getFrame_0%(this%)
    Return LazyImageRotationAnimation__uget_index(this)
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, jt_0%, l_e%, l_logUtil%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Repeat
        jm_insertFirst_1__hO(ImageCacheFactory__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jsetf_animation(LazyImageRotationAnimation__uget_lazyImageRotationAnimation(this), jgetf_NULL_INDEX_ANIMATION(LazyImageRotationAnimation__uget_lazyImageRotationAnimation(this)))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(LazyImageRotationAnimation__uget_commonStrings(this)), this, jgetf_PROCESS(LazyImageRotationAnimation__uget_commonStrings(this)), l_e)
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
Function LazyImageRotationAnimation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%, jt_0%, l_e%, l_logUtil%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    Repeat
        jm_insertFirst_1__hO(ImageCacheFactory__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jsetf_animation(LazyImageRotationAnimation__uget_lazyImageRotationAnimation(this), jgetf_NULL_INDEX_ANIMATION(LazyImageRotationAnimation__uget_lazyImageRotationAnimation(this)))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(LazyImageRotationAnimation__uget_commonStrings(this)), this, jgetf_PROCESS(LazyImageRotationAnimation__uget_commonStrings(this)), l_e)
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
; jstr jls_325df2c02a93359c "setRealAnimation"

