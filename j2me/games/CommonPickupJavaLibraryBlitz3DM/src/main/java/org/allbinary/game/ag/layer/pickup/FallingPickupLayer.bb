; jpackage org.allbinary.game.ag.layer.pickup
; jclass FallingPickupLayer extends PickupLayer implements TickableInterface
Global FallingPickupLayer__sinit% = 0
Global FallingPickupLayer__sv_NAME% = 0
Function FallingPickupLayer__sget_NAME%()
    FallingPickupLayer__clinit()
    Return FallingPickupLayer__sv_NAME
    Return 0
End Function
Function FallingPickupLayer__sset_NAME%(v%)
    FallingPickupLayer__clinit()
    FallingPickupLayer__sv_NAME = v
    Return v
    Return 0
End Function
Function FallingPickupLayer__clinit%()
    If (FallingPickupLayer__sinit <> 0) Then
        Return 0
    EndIf
    FallingPickupLayer__sinit = 1
    PickupLayer__clinit()
    FallingPickupLayer__sv_NAME = jr_str(jls_e4c9ff8a14698348)
    Return 0
    Return 0
End Function
Function FallingPickupLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function FallingPickupLayer__init_1%(this%, p_remoteInfo%)
    Local l_remoteInfo%
    l_remoteInfo = p_remoteInfo
    PickupLayer__init_7(this, FallingPickupLayer__sget_NAME(), l_remoteInfo, 0, CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY(), jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0), Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), 0, 0), ViewPosition__s_getInstanceD_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FallingPickupLayer__initFields(this)
    Return 0
    Return 0
End Function
Function FallingPickupLayer__new_1%(p_remoteInfo%)
    Local this%
    FallingPickupLayer__clinit()
    this = jnew(jcid_FallingPickupLayer, jsize_FallingPickupLayer)
    FallingPickupLayer__init_1(this, p_remoteInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FallingPickupLayer__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jm_setPosition_3__hUUU(this, FallingPickupLayer__uget_x(this), (FallingPickupLayer__uget_y(this) + 1), FallingPickupLayer__uget_z(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FallingPickupLayer__m_implmentsTickableInterface_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
; jstr jls_e4c9ff8a14698348 "FallingPickupLayer"

