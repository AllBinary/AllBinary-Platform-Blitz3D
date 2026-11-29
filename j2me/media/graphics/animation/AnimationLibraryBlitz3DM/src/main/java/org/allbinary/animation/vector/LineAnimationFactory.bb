; jpackage org.allbinary.animation.vector
; jclass LineAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield LineAnimationFactory basicColor
Global LineAnimationFactory__sinit% = 0
Function LineAnimationFactory__clinit%()
    If (LineAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    LineAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LineAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LineAnimationFactory__init_1%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LineAnimationFactory__initFields(this)
    LineAnimationFactory__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function LineAnimationFactory__new_1%(p_basicColor%)
    Local this%
    LineAnimationFactory__clinit()
    this = jnew(jcid_LineAnimationFactory, jsize_LineAnimationFactory)
    LineAnimationFactory__init_1(this, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LineAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return LineAnimation__new_1(LineAnimationFactory__uget_basicColor(this))
    Return 0
    Return 0
End Function
Function LineAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

