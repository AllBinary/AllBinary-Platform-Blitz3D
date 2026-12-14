; jpackage org.allbinary.game.collision
; jclass OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer extends LayerProcessor
Global OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__sinit% = 0
Function OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__clinit%()
    If (OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__sinit <> 0) Then
        Return 0
    EndIf
    OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__sinit = 1
    LayerProcessor__clinit()
    Return 0
    Return 0
End Function
Function OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__init_0%(this%)
    LayerProcessor__init_1(this, OptimizedAllBinaryCollisionLayerManager__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__initFields(this)
    Return 0
    Return 0
End Function
Function OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__new_0%()
    Local this%
    OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__clinit()
    this = jnew(jcid_OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer, jsize_OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer)
    OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__m_processAt_3__pOOI%(this%, p_allBinaryLayerManager%, p_layerInterface%, p_startIndex%)
    Local l_allBinaryLayerManager%, l_layerInterface%, l_startIndex%, l_collidableInterfaceCompositeInterface%
    Local l_collidableBase%, l_layerManager%, l_size%, l_collidableInterfaceCompositeInterface2%
    Local l_collidableBase2%, l_index%, jfirst_N70584%, jt_0%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_layerInterface = p_layerInterface
    l_startIndex = p_startIndex
    l_collidableInterfaceCompositeInterface = l_layerInterface
    l_collidableBase = jm_getCollidableInferface_0(l_collidableInterfaceCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isCollidable_1__hO__xCollidableCompositeLayer(l_collidableBase, l_collidableInterfaceCompositeInterface) <> 0) Then
        l_layerManager = jm_getLayerManager_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jm_getSize_0(l_layerManager)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_collidableInterfaceCompositeInterface2 = 0
        l_collidableBase2 = 0
        l_index = (l_startIndex + 1)
        jfirst_N70584 = 1
        Repeat
            If (Not jfirst_N70584) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70584 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_collidableInterfaceCompositeInterface2 = jm_getLayerAt_1__hI(l_layerManager, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_collidableBase2 = jm_getCollidableInferface_0(l_collidableInterfaceCompositeInterface2)
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = (jm_isCollidable_1__hO__xCollidableCompositeLayer(l_collidableBase2, l_collidableInterfaceCompositeInterface) <> 0)
            If jt_0 Then
                jt_0 = (jm_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(l_collidableBase, l_collidableInterfaceCompositeInterface, l_collidableInterfaceCompositeInterface2) <> 0)
            EndIf
            If jt_0 Then
                jm_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(l_collidableBase, l_collidableInterfaceCompositeInterface, l_collidableInterfaceCompositeInterface2)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(l_collidableBase2, l_collidableInterfaceCompositeInterface2, l_collidableInterfaceCompositeInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__m_isProcessorLayer_1__pO%(this%, p_layerInterface%)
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

