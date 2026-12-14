; jpackage org.allbinary.game.layer.pickup
; jclass PickupLayer extends MultiPlayerGameLayer implements PickedUpLayerInterface PickupableInterface
; jfield PickupLayer pickedUpLayerInterfaceFactoryInterface destroyed animationInterface
Global PickupLayer__sinit% = 0
Function PickupLayer__clinit%()
    If (PickupLayer__sinit <> 0) Then
        Return 0
    EndIf
    PickupLayer__sinit = 1
    MultiPlayerGameLayer__clinit()
    Return 0
    Return 0
End Function
Function PickupLayer__initFields%(this%)
    PickupLayer__uset_pickedUpLayerInterfaceFactoryInterface(this, CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickupLayer__uset_animationInterface(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupLayer__init_7%(this%, p_name%, p_remoteInfo%, p_total%, p_pickedUpLayerInterfaceFactoryInterface%, p_animationInterface%, p_rectangle%, p_viewPosition%)
    Local l_name%, l_remoteInfo%, l_total%, l_pickedUpLayerInterfaceFactoryInterface%, l_animationInterface%
    Local l_rectangle%, l_viewPosition%
    l_name = p_name
    l_remoteInfo = p_remoteInfo
    l_total = p_total
    l_pickedUpLayerInterfaceFactoryInterface = p_pickedUpLayerInterfaceFactoryInterface
    l_animationInterface = p_animationInterface
    l_rectangle = p_rectangle
    l_viewPosition = p_viewPosition
    MultiPlayerGameLayer__init_5(this, l_remoteInfo, jgetf_NONE_ARRAY(BasicGroupFactory__s_getInstance_0()), l_name, l_rectangle, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickupLayer__initFields(this)
    jm_setCollidableInferface_1__hU(this, jm_createBehavior_0(CollidableAlwaysPickupNeverCollideBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayerWidth_1__hI(this, 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayerHeight_1__hI(this, 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hOO__xPickedUpLayerInterfaceFactoryInterface_Animation(this, l_pickedUpLayerInterfaceFactoryInterface, l_animationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupLayer__new_7%(p_name%, p_remoteInfo%, p_total%, p_pickedUpLayerInterfaceFactoryInterface%, p_animationInterface%, p_rectangle%, p_viewPosition%)
    Local this%
    PickupLayer__clinit()
    this = jnew(jcid_PickupLayer, jsize_PickupLayer)
    PickupLayer__init_7(this, p_name, p_remoteInfo, p_total, p_pickedUpLayerInterfaceFactoryInterface, p_animationInterface, p_rectangle, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PickupLayer__m_init_2__pOO%(this%, p_pickedUpLayerInterfaceFactoryInterface%, p_animationInterface%)
    Local l_pickedUpLayerInterfaceFactoryInterface%, l_animationInterface%
    l_pickedUpLayerInterfaceFactoryInterface = p_pickedUpLayerInterfaceFactoryInterface
    l_animationInterface = p_animationInterface
    PickupLayer__uset_pickedUpLayerInterfaceFactoryInterface(this, l_pickedUpLayerInterfaceFactoryInterface)
    PickupLayer__uset_animationInterface(this, l_animationInterface)
    jm_setDestroyed_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupLayer__m_initXYZ_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jm_setPosition_3__hIII(this, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%, l_viewX%, l_viewY%
    l_graphics = p_graphics
    l_viewPosition = jm_getViewPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewX = jm_getX_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewY = jm_getY_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(PickupLayer__uget_animationInterface(this), l_graphics, l_viewX, l_viewY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupLayer__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%, l_viewX%, l_viewY%
    l_graphics = p_graphics
    l_viewPosition = jm_getViewPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewX = jm_getX_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewY = jm_getY_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(PickupLayer__uget_animationInterface(this), l_graphics, l_viewX, l_viewY, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupLayer__m_getPickedUpLayerInterfaceFactoryInterface_0%(this%)
    Return PickupLayer__uget_pickedUpLayerInterfaceFactoryInterface(this)
    Return 0
    Return 0
End Function
Function PickupLayer__m_setPickedUp_0%(this%)
    jm_setDestroyed_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupLayer__m_isDestroyed_0%(this%)
    Return PickupLayer__uget_destroyed(this)
    Return 0
    Return 0
End Function
Function PickupLayer__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    PickupLayer__uset_destroyed(this, l_destroyed)
    If (jm_isDestroyed_0(this) <> 0) Then
        jm_add_1__hO(DestroyedLayerProcessor__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PickupLayer__m_damage_2__pII%(this%, p_damage%, p_damageType%)
    Local l_damage%, l_damageType%
    l_damage = p_damage
    l_damageType = p_damageType
    Return 0
    Return 0
End Function
Function PickupLayer__m_getDamage_1__pI%(this%, p_damageType%)
    Local l_damageType%
    l_damageType = p_damageType
    Return 0
    Return 0
    Return 0
End Function
Function PickupLayer__m_set_1__pO%(this%, p_gl%)
    Local l_gl%, l_openGLSurfaceChangedInterface%
    l_gl = p_gl
    l_openGLSurfaceChangedInterface = PickupLayer__uget_animationInterface(this)
    jm_set_1__hO__xGL(l_openGLSurfaceChangedInterface, l_gl)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

