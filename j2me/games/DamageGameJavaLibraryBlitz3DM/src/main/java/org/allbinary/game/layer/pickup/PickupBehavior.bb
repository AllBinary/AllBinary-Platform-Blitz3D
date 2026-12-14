; jpackage org.allbinary.game.layer.pickup
; jclass PickupBehavior extends Object implements PickupBehaviorInterface
; jfield PickupBehavior logUtil countedIndex ownerLayerInterface
Global PickupBehavior__sinit% = 0
Global PickupBehavior__sv_NULL_PICKUP_BEHAVIOR% = 0
Function PickupBehavior__sget_NULL_PICKUP_BEHAVIOR%()
    PickupBehavior__clinit()
    Return PickupBehavior__sv_NULL_PICKUP_BEHAVIOR
    Return 0
End Function
Function PickupBehavior__sset_NULL_PICKUP_BEHAVIOR%(v%)
    PickupBehavior__clinit()
    PickupBehavior__sv_NULL_PICKUP_BEHAVIOR = v
    Return v
    Return 0
End Function
Function PickupBehavior__clinit%()
    If (PickupBehavior__sinit <> 0) Then
        Return 0
    EndIf
    PickupBehavior__sinit = 1
    Object__clinit()
    PickupBehavior__sv_NULL_PICKUP_BEHAVIOR = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function PickupBehavior__initFields%(this%)
    PickupBehavior__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupBehavior__s_getNullInstance_0%()
    PickupBehavior__clinit()
    If (PickupBehavior__sget_NULL_PICKUP_BEHAVIOR() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        PickupBehavior__sset_NULL_PICKUP_BEHAVIOR(PickupBehavior__new_2(CollidableCompositeLayer__s_getNullInstance_0(), 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return PickupBehavior__sget_NULL_PICKUP_BEHAVIOR()
    Return 0
    Return 0
End Function
Function PickupBehavior__init_2%(this%, p_ownerLayerInterface%, p_countedIndex%)
    Local l_ownerLayerInterface%, l_countedIndex%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_countedIndex = p_countedIndex
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickupBehavior__initFields(this)
    PickupBehavior__uset_ownerLayerInterface(this, l_ownerLayerInterface)
    PickupBehavior__uset_countedIndex(this, l_countedIndex)
    Return 0
    Return 0
End Function
Function PickupBehavior__new_2%(p_ownerLayerInterface%, p_countedIndex%)
    Local this%
    PickupBehavior__clinit()
    this = jnew(jcid_PickupBehavior, jsize_PickupBehavior)
    PickupBehavior__init_2(this, p_ownerLayerInterface, p_countedIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PickupBehavior__m_doPickup_1__pO%(this%, p_pickupProcessorInterface%)
    Local l_pickupProcessorInterface%, l_healthInterfaceCompositeInterface%, jt_0%, l_e%, l_commonStrings%
    l_pickupProcessorInterface = p_pickupProcessorInterface
    Repeat
        l_healthInterfaceCompositeInterface = PickupBehavior__uget_ownerLayerInterface(this)
        If (jm_isAlive_0(jm_getHealthInterface_0(l_healthInterfaceCompositeInterface)) <> 0) Then
            jm_process_1__hO(l_pickupProcessorInterface, PickupBehavior__uget_ownerLayerInterface(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(PickupBehavior__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_1c6847582054b77b), l_e)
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
Function PickupBehavior__m_doPickupLayer_1__pO%(this%, p_pickupLayerInterface%)
    Local l_pickupLayerInterface%, l_pickedUpLayerInterfaceFactoryInterface%, l_pickedUpLayerType%
    Local l_pickedUpLayerTypeFactory%, jt_0%, jt_1%, jt_2%, l_collidableDestroyableDamageableLayer%
    Local l_pickupProcessorInterface%, jt_3%, l_e%, l_commonStrings%
    l_pickupLayerInterface = p_pickupLayerInterface
    Repeat
        l_pickedUpLayerInterfaceFactoryInterface = jm_getPickedUpLayerInterfaceFactoryInterface_0(l_pickupLayerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pickedUpLayerType = jm_getPickedUpLayerType_0(l_pickedUpLayerInterfaceFactoryInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pickedUpLayerTypeFactory = PickedUpLayerTypeFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_pickedUpLayerType = jgetf_BEAM(l_pickedUpLayerTypeFactory))
        If Not jt_0 Then
            jt_0 = (l_pickedUpLayerType = jgetf_MINE(l_pickedUpLayerTypeFactory))
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (l_pickedUpLayerType = jgetf_PROJECTILE(l_pickedUpLayerTypeFactory))
        EndIf
        jt_2 = jt_1
        If Not jt_2 Then
            jt_2 = (l_pickedUpLayerType = jgetf_ENHANCEMENT(l_pickedUpLayerTypeFactory))
        EndIf
        If jt_2 Then
            jm_add_1__hO__xCountedPickedUpLayerInterfaceFactoryInterface(this, l_pickedUpLayerInterfaceFactoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_getPickedUpLayerType_0(l_pickedUpLayerInterfaceFactoryInterface) = jgetf_PART(l_pickedUpLayerTypeFactory)) Then
            l_collidableDestroyableDamageableLayer = PickupBehavior__uget_ownerLayerInterface(this)
            jm_addPart_1__hO__xPickedUpLayerInterfaceFactoryInterface(l_collidableDestroyableDamageableLayer, l_pickedUpLayerInterfaceFactoryInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_pickedUpLayerType = jgetf_NONE(l_pickedUpLayerTypeFactory)) Then
        Else
            l_pickupProcessorInterface = l_pickedUpLayerInterfaceFactoryInterface
            jm_doPickup_1__hO__xPickupProcessorInterface(this, l_pickupProcessorInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setPickedUp_0(l_pickupLayerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_Exception))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_1c6847582054b77b), l_e)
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
Function PickupBehavior__m_add_1__pO%(this%, p_countedPickedUpLayerInterfaceFactoryInterface%)
    Local l_countedPickedUpLayerInterfaceFactoryInterface%, l_partIndex%
    l_countedPickedUpLayerInterfaceFactoryInterface = p_countedPickedUpLayerInterfaceFactoryInterface
    l_partIndex = (jm_getId_0(l_countedPickedUpLayerInterfaceFactoryInterface) + PickupBehavior__uget_countedIndex(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addAt_2__hOI__xCountedPickedUpLayerInterfaceFactoryInterface_int(this, l_countedPickedUpLayerInterfaceFactoryInterface, l_partIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupBehavior__m_addAt_2__pOI%(this%, p_countedPickedUpLayerInterfaceFactoryInterface%, p_partIndex%)
    Local l_countedPickedUpLayerInterfaceFactoryInterface%, l_partIndex%, l_collidableDestroyableDamageableLayer%
    Local l_countedLayerInterfaceFactory%
    l_countedPickedUpLayerInterfaceFactoryInterface = p_countedPickedUpLayerInterfaceFactoryInterface
    l_partIndex = p_partIndex
    l_collidableDestroyableDamageableLayer = PickupBehavior__uget_ownerLayerInterface(this)
    l_countedLayerInterfaceFactory = jr_aget(jm_getPartInterfaceArray_0(l_collidableDestroyableDamageableLayer), l_partIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTotal_1__hI(l_countedLayerInterfaceFactory, (jm_getTotal_0(l_countedLayerInterfaceFactory) + jm_getTotal_0(l_countedPickedUpLayerInterfaceFactoryInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickupBehavior__m_getFirstAvailableCountedLayerInterfaceFactory_1__pA%(this%, p_pickedUpLayerTypeArray%)
    Local l_pickedUpLayerTypeArray%, l_collidableDestroyableDamageableLayer%, l_partInterfaceArray%
    Local l_size%, l_nextCountedLayerInterfaceFactory%, l_countedPickedUpLayerInterfaceFactory%
    Local l_index%, jfirst_N74692%, l_index2%, jfirst_N74790%
    l_pickedUpLayerTypeArray = p_pickedUpLayerTypeArray
    l_collidableDestroyableDamageableLayer = PickupBehavior__uget_ownerLayerInterface(this)
    l_partInterfaceArray = jm_getPartInterfaceArray_0(l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_partInterfaceArray)
    l_nextCountedLayerInterfaceFactory = 0
    l_countedPickedUpLayerInterfaceFactory = 0
    l_index = PickupBehavior__uget_countedIndex(this)
    jfirst_N74692 = 1
    Repeat
        If (Not jfirst_N74692) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74692 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextCountedLayerInterfaceFactory = jr_aget(jm_getPartInterfaceArray_0(l_collidableDestroyableDamageableLayer), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_countedPickedUpLayerInterfaceFactory = jm_getCountedPickedUpLayerInterfaceFactory_0(l_nextCountedLayerInterfaceFactory)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = jr_alen(l_pickedUpLayerTypeArray)
        jfirst_N74790 = 1
        Repeat
            jfirst_N74790 = 0
            l_index2 = l_index2 - 1
            If (Not (l_index2 >= 0)) Then
                Exit
            EndIf
            If (jm_getPickedUpLayerType_0(l_countedPickedUpLayerInterfaceFactory) = jr_aget(l_pickedUpLayerTypeArray, l_index2)) Then
                If (jm_getTotal_0(l_nextCountedLayerInterfaceFactory) > 0) Then
                    Return l_nextCountedLayerInterfaceFactory
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CountedLayerInterfaceFactoryPart__sget_NULL_COUNTED_LAYER_INTERFACE_FACTORY()
    Return 0
    Return 0
End Function
Function PickupBehavior__m_getCountedLayerInterfaceFactoryForSlot_1__pI%(this%, p_slotIndex%)
    Local l_slotIndex%, l_currentSlot%, l_collidableDestroyableDamageableLayer%, l_partInterfaceArray%
    Local l_size%, l_nextCountedLayerInterfaceFactory%, l_index%, jfirst_N75325%
    l_slotIndex = p_slotIndex
    l_currentSlot = 0
    l_collidableDestroyableDamageableLayer = PickupBehavior__uget_ownerLayerInterface(this)
    l_partInterfaceArray = jm_getPartInterfaceArray_0(l_collidableDestroyableDamageableLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_partInterfaceArray)
    l_nextCountedLayerInterfaceFactory = 0
    l_index = PickupBehavior__uget_countedIndex(this)
    jfirst_N75325 = 1
    Repeat
        If (Not jfirst_N75325) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75325 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextCountedLayerInterfaceFactory = jr_aget(jm_getPartInterfaceArray_0(l_collidableDestroyableDamageableLayer), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getTotal_0(l_nextCountedLayerInterfaceFactory) > 0) Then
            If (l_currentSlot = l_slotIndex) Then
                Return l_nextCountedLayerInterfaceFactory
            Else
                l_currentSlot = (l_currentSlot + 1)
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CountedLayerInterfaceFactoryPart__sget_NULL_COUNTED_LAYER_INTERFACE_FACTORY()
    Return 0
    Return 0
End Function
Function PickupBehavior__m_getCountedIndex_0%(this%)
    Return PickupBehavior__uget_countedIndex(this)
    Return 0
    Return 0
End Function
; jstr jls_1c6847582054b77b "doPickup"

