; jpackage org.allbinary.game.layer.pickup
; jclass CountedPickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactory implements CountedPickedUpLayerInterfaceFactoryInterface
; jfield CountedPickedUpLayerInterfaceFactory id
Global CountedPickedUpLayerInterfaceFactory__sinit% = 0
Global CountedPickedUpLayerInterfaceFactory__sv_NULL_COUNTED_PICKUP_LAYER_FACTORY% = 0
Function CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY%()
    CountedPickedUpLayerInterfaceFactory__clinit()
    Return CountedPickedUpLayerInterfaceFactory__sv_NULL_COUNTED_PICKUP_LAYER_FACTORY
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactory__sset_NULL_COUNTED_PICKUP_LAYER_FACTORY%(v%)
    CountedPickedUpLayerInterfaceFactory__clinit()
    CountedPickedUpLayerInterfaceFactory__sv_NULL_COUNTED_PICKUP_LAYER_FACTORY = v
    Return v
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactory__clinit%()
    If (CountedPickedUpLayerInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    CountedPickedUpLayerInterfaceFactory__sinit = 1
    PickedUpLayerInterfaceFactory__clinit()
    CountedPickedUpLayerInterfaceFactory__sv_NULL_COUNTED_PICKUP_LAYER_FACTORY = CountedPickedUpLayerInterfaceFactory__new_3(jgetf_NONE(PickedUpLayerTypeFactory__s_getInstance_0()), IconLayer__sget_NULL_ICON_LAYER(), jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactory__init_3%(this%, p_pickeUpLayerType%, p_iconLayer%, p_animationInterface%)
    Local l_pickeUpLayerType%, l_iconLayer%, l_animationInterface%, l_list%
    l_pickeUpLayerType = p_pickeUpLayerType
    l_iconLayer = p_iconLayer
    l_animationInterface = p_animationInterface
    PickedUpLayerInterfaceFactory__init_3(this, l_pickeUpLayerType, l_iconLayer, l_animationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedPickedUpLayerInterfaceFactory__initFields(this)
    l_list = jm_getList_0(CountedPickedUpLayerInterfaceFactoryPool__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedPickedUpLayerInterfaceFactory__uset_id(this, jm_size_0(l_list))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(l_list, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactory__new_3%(p_pickeUpLayerType%, p_iconLayer%, p_animationInterface%)
    Local this%
    CountedPickedUpLayerInterfaceFactory__clinit()
    this = jnew(jcid_CountedPickedUpLayerInterfaceFactory, jsize_CountedPickedUpLayerInterfaceFactory)
    CountedPickedUpLayerInterfaceFactory__init_3(this, p_pickeUpLayerType, p_iconLayer, p_animationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactory__m_getNextInstance_4__pOIII%(this%, p_hashtable%, p_x%, p_y%, p_z%)
    Local l_hashtable%, l_x%, l_y%, l_z%
    l_hashtable = p_hashtable
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactory__m_getTotal_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function CountedPickedUpLayerInterfaceFactory__m_getId_0%(this%)
    Return CountedPickedUpLayerInterfaceFactory__uget_id(this)
    Return 0
    Return 0
End Function

