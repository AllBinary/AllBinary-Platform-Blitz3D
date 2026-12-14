; jpackage org.allbinary.game.collision.layer
; jclass CollidableInterfaceLayerProcessor extends LayerProcessor
Global CollidableInterfaceLayerProcessor__sinit% = 0
Function CollidableInterfaceLayerProcessor__clinit%()
    If (CollidableInterfaceLayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    CollidableInterfaceLayerProcessor__sinit = 1
    LayerProcessor__clinit()
    Return 0
    Return 0
End Function
Function CollidableInterfaceLayerProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollidableInterfaceLayerProcessor__init_0%(this%)
    LayerProcessor__init_1(this, CollidableInterfaceLayerManager__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableInterfaceLayerProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableInterfaceLayerProcessor__new_0%()
    Local this%
    CollidableInterfaceLayerProcessor__clinit()
    this = jnew(jcid_CollidableInterfaceLayerProcessor, jsize_CollidableInterfaceLayerProcessor)
    CollidableInterfaceLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableInterfaceLayerProcessor__m_processAt_3__pOOI%(this%, p_allBinaryLayerManager%, p_layerInterface%, p_index%)
    Local l_allBinaryLayerManager%, l_layerInterface%, l_index%, l_collidableInterfaceCompositeInterface%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_layerInterface = p_layerInterface
    l_index = p_index
    l_collidableInterfaceCompositeInterface = l_layerInterface
    If (jm_isCollidable_1__hO__xCollidableCompositeLayer(jm_getCollidableInferface_0(l_collidableInterfaceCompositeInterface), l_collidableInterfaceCompositeInterface) <> 0) Then
        jm_process_3__hUOI(AllBinaryCollisionManager__s_getInstance_0(), jm_getLayerManager_0(this), l_collidableInterfaceCompositeInterface, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CollidableInterfaceLayerProcessor__m_isProcessorLayer_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    If (jm_implmentsCollidableInterface_0(l_layerInterface) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function

