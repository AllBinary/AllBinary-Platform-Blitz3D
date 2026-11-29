; jpackage org.allbinary.game.layer.pickup
; jclass IconLayer extends AllBinaryLayer
; jfield IconLayer animationInterface
Global IconLayer__sinit% = 0
Global IconLayer__sv_NULL_ICON_LAYER% = 0
Function IconLayer__sget_NULL_ICON_LAYER%()
    IconLayer__clinit()
    Return IconLayer__sv_NULL_ICON_LAYER
    Return 0
End Function
Function IconLayer__sset_NULL_ICON_LAYER%(v%)
    IconLayer__clinit()
    IconLayer__sv_NULL_ICON_LAYER = v
    Return v
    Return 0
End Function
Function IconLayer__clinit%()
    If (IconLayer__sinit <> 0) Then
        Return 0
    EndIf
    IconLayer__sinit = 1
    AllBinaryLayer__clinit()
    IconLayer__sv_NULL_ICON_LAYER = IconLayer__new_3(jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0), 0, 0)
    Return 0
    Return 0
End Function
Function IconLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function IconLayer__init_3%(this%, p_animationInterface%, p_width%, p_height%)
    Local l_animationInterface%, l_width%, l_height%
    l_animationInterface = p_animationInterface
    l_width = p_width
    l_height = p_height
    AllBinaryLayer__init_3(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), l_width, l_height), ViewPosition__s_getInstanceD_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    IconLayer__initFields(this)
    IconLayer__uset_animationInterface(this, l_animationInterface)
    Return 0
    Return 0
End Function
Function IconLayer__new_3%(p_animationInterface%, p_width%, p_height%)
    Local this%
    IconLayer__clinit()
    this = jnew(jcid_IconLayer, jsize_IconLayer)
    IconLayer__init_3(this, p_animationInterface, p_width, p_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IconLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintXY_3__hOUU(IconLayer__uget_animationInterface(this), l_graphics, IconLayer__uget_x(this), IconLayer__uget_y(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IconLayer__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintThreedXYZ_4__hOUUU(IconLayer__uget_animationInterface(this), l_graphics, IconLayer__uget_x(this), IconLayer__uget_y(this), IconLayer__uget_z(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IconLayer__m_getAnimationInterface_0%(this%)
    Return IconLayer__uget_animationInterface(this)
    Return 0
    Return 0
End Function

