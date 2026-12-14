; jpackage org.allbinary.game.collision.layer
; jclass AllBinaryCollisionManager extends Object
Global AllBinaryCollisionManager__sinit% = 0
Global AllBinaryCollisionManager__sv_allBinaryCollisionManager% = 0
Function AllBinaryCollisionManager__sget_allBinaryCollisionManager%()
    AllBinaryCollisionManager__clinit()
    Return AllBinaryCollisionManager__sv_allBinaryCollisionManager
    Return 0
End Function
Function AllBinaryCollisionManager__sset_allBinaryCollisionManager%(v%)
    AllBinaryCollisionManager__clinit()
    AllBinaryCollisionManager__sv_allBinaryCollisionManager = v
    Return v
    Return 0
End Function
Function AllBinaryCollisionManager__clinit%()
    If (AllBinaryCollisionManager__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryCollisionManager__sinit = 1
    Object__clinit()
    AllBinaryCollisionManager__sv_allBinaryCollisionManager = AllBinaryCollisionManager__new_0()
    Return 0
    Return 0
End Function
Function AllBinaryCollisionManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryCollisionManager__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryCollisionManager__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryCollisionManager__new_0%()
    Local this%
    AllBinaryCollisionManager__clinit()
    this = jnew(jcid_AllBinaryCollisionManager, jsize_AllBinaryCollisionManager)
    AllBinaryCollisionManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryCollisionManager__s_getInstance_0%()
    AllBinaryCollisionManager__clinit()
    Return AllBinaryCollisionManager__sget_allBinaryCollisionManager()
    Return 0
    Return 0
End Function
Function AllBinaryCollisionManager__m_process_3__pOOI%(this%, p_layerManager%, p_collidableInterfaceCompositeInterface%, p_startIndex%)
    Local l_layerManager%, l_collidableInterfaceCompositeInterface%, l_startIndex%, l_size%
    Local l_index%, jfirst_N69978%, l_collidableInterfaceCompositeInterface2%
    l_layerManager = p_layerManager
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    l_startIndex = p_startIndex
    l_size = jm_getSize_0(l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_startIndex + 1)
    jfirst_N69978 = 1
    Repeat
        If (Not jfirst_N69978) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69978 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_collidableInterfaceCompositeInterface2 = jm_getLayerAt_1__hI(l_layerManager, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_collide_3__hOOO__xLayerManager_CollidableInterfaceCompositeInterface_CollidableInterfaceCompositeInterface(this, l_layerManager, l_collidableInterfaceCompositeInterface, l_collidableInterfaceCompositeInterface2)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryCollisionManager__m_collide_3__pOOO%(this%, p_layerManager%, p_collidableInterfaceCompositeInterface%, p_collidableInterfaceCompositeInterface2%)
    Local l_layerManager%, l_collidableInterfaceCompositeInterface%, l_collidableInterfaceCompositeInterface2%
    Local l_collidableBase2%, l_collidableBase%
    l_layerManager = p_layerManager
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    l_collidableInterfaceCompositeInterface2 = p_collidableInterfaceCompositeInterface2
    l_collidableBase2 = jm_getCollidableInferface_0(l_collidableInterfaceCompositeInterface2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_collidableBase = jm_getCollidableInferface_0(l_collidableInterfaceCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isCollidable_1__hO__xCollidableCompositeLayer(l_collidableBase2, l_collidableInterfaceCompositeInterface) <> 0) Then
        If (jm_isCollisionInterface_2__hOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface(l_collidableBase, l_collidableInterfaceCompositeInterface, l_collidableInterfaceCompositeInterface2) <> 0) Then
            jm_collideInterface_2__hOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface(l_collidableBase, l_collidableInterfaceCompositeInterface, l_collidableInterfaceCompositeInterface2)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_collideInterface_2__hOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface(l_collidableBase2, l_collidableInterfaceCompositeInterface, l_collidableInterfaceCompositeInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function

