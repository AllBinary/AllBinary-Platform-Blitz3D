; jpackage org.allbinary.game.collision
; jclass CollidableBaseBehavior extends Object implements CollidableInterface
; jfield CollidableBaseBehavior logUtil commonStrings layerCollisionUtil collidable
Global CollidableBaseBehavior__sinit% = 0
Function CollidableBaseBehavior__clinit%()
    If (CollidableBaseBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableBaseBehavior__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__initFields%(this%)
    CollidableBaseBehavior__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableBaseBehavior__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableBaseBehavior__uset_layerCollisionUtil(this, LayerCollisionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableBaseBehavior__uset_collidable(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__init_1%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableBaseBehavior__initFields(this)
    CollidableBaseBehavior__uset_collidable(this, l_collidable)
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__new_1%(p_collidable%)
    Local this%
    CollidableBaseBehavior__clinit()
    this = jnew(jcid_CollidableBaseBehavior, jsize_CollidableBaseBehavior)
    CollidableBaseBehavior__init_1(this, p_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableBaseBehavior__m_update_0%(this%)
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__m_getName_0%(this%)
    Return jm_getName_0(jr_classOfObject(this))
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__m_setCollidable_1__pZ%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    CollidableBaseBehavior__uset_collidable(this, l_collidable)
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__m_isCollidable_1__pO__xCollidableCompositeLayer%(this%, p_ownerLayer%)
    Local l_ownerLayer%
    l_ownerLayer = p_ownerLayer
    Return CollidableBaseBehavior__uget_collidable(this)
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer%(this%, p_ownerLayer%, p_allbinaryCollidableLayer%)
    Local l_ownerLayer%, l_allbinaryCollidableLayer%
    l_ownerLayer = p_ownerLayer
    l_allbinaryCollidableLayer = p_allbinaryCollidableLayer
    jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_NOT_IMPLEMENTED(CollidableBaseBehavior__uget_commonStrings(this))), jgetf_COLON_SEP(CommonLabels__s_getInstance_0())), jm_getName_0(jr_classOfObject(this))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer%(this%, p_ownerLayer%, p_collisionLayer%)
    Local l_ownerLayer%, l_collisionLayer%
    l_ownerLayer = p_ownerLayer
    l_collisionLayer = p_collisionLayer
    Return jm_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(CollidableBaseBehavior__uget_layerCollisionUtil(this), l_ownerLayer, l_collisionLayer)
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    Return jm_isCollision_2__hOO__xCollidableCompositeLayer_AllBinaryLayer(CollidableBaseBehavior__uget_layerCollisionUtil(this), l_ownerLayer, l_collidableInterfaceCompositeInterface)
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CollidableBaseBehavior__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__m_paint_2__pOO__xCollidableCompositeLayer_Graphics%(this%, p_ownerLayer%, p_graphics%)
    Local l_ownerLayer%, l_graphics%
    l_ownerLayer = p_ownerLayer
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function CollidableBaseBehavior__m_getCollisionTypeWith_1__pO__xAllBinaryLayer%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    Return jgetf_NONE(CollisionTypeFactory__s_getInstance_0())
    Return 0
    Return 0
End Function

