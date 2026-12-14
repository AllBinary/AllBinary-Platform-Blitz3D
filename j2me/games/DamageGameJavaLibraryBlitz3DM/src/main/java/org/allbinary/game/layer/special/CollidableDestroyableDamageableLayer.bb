; jpackage org.allbinary.game.layer.special
; jclass CollidableDestroyableDamageableLayer extends CollidableCompositeLayer implements DestroyableInterface DamageableInterface PickupCompositeInterface SpecialGameInputInterface
; jfield CollidableDestroyableDamageableLayer groupInterface readyForExplosion initWidth initHeight initX initY initZ partInterfaceArrayP pickupBehavior allBinaryGameLayerManagerP isDraggable isDragged isDropped
Global CollidableDestroyableDamageableLayer__sinit% = 0
Global CollidableDestroyableDamageableLayer__sv_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER% = 0
Function CollidableDestroyableDamageableLayer__sget_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER%()
    CollidableDestroyableDamageableLayer__clinit()
    Return CollidableDestroyableDamageableLayer__sv_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__sset_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER%(v%)
    CollidableDestroyableDamageableLayer__clinit()
    CollidableDestroyableDamageableLayer__sv_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER = v
    Return v
    Return 0
End Function
Global CollidableDestroyableDamageableLayer__sv_READYFOREXPLOSION% = 0
Function CollidableDestroyableDamageableLayer__sget_READYFOREXPLOSION%()
    CollidableDestroyableDamageableLayer__clinit()
    Return CollidableDestroyableDamageableLayer__sv_READYFOREXPLOSION
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__sset_READYFOREXPLOSION%(v%)
    CollidableDestroyableDamageableLayer__clinit()
    CollidableDestroyableDamageableLayer__sv_READYFOREXPLOSION = v
    Return v
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__clinit%()
    If (CollidableDestroyableDamageableLayer__sinit <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableLayer__sinit = 1
    CollidableCompositeLayer__clinit()
    CollidableDestroyableDamageableLayer__sv_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    CollidableDestroyableDamageableLayer__sv_READYFOREXPLOSION = jr_str(jls_73bbfbf1e0b82224)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__initFields%(this%)
    CollidableDestroyableDamageableLayer__uset_partInterfaceArrayP(this, PartInterfaceUtil__s_getZeroArray_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableLayer__uset_allBinaryGameLayerManagerP(this, AllBinaryGameLayerManager__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableLayer__uset_isDraggable(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableLayer__uset_isDragged(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableLayer__uset_isDropped(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__s_getNullInstance_0%()
    CollidableDestroyableDamageableLayer__clinit()
    If (CollidableDestroyableDamageableLayer__sget_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        CollidableDestroyableDamageableLayer__sset_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER(CollidableDestroyableDamageableLayer__new_4(jgetf_NONE_ARRAY(BasicGroupFactory__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), RectangleFactory__sget_SINGLETON(), ViewPositionBase__sget_NULL_VIEW_POSITION()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return CollidableDestroyableDamageableLayer__sget_NULL_COLLIDABLE_DESTROYABLE_DAMAGE_LAYER()
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__init_4%(this%, p_groupInterface%, p_name%, p_layerInfo%, p_viewPosition%)
    Local l_groupInterface%, l_name%, l_layerInfo%, l_viewPosition%
    l_groupInterface = p_groupInterface
    l_name = p_name
    l_layerInfo = p_layerInfo
    l_viewPosition = p_viewPosition
    CollidableCompositeLayer__init_4(this, l_name, l_layerInfo, l_viewPosition, CollidableNeverCollideBehaviorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableLayer__initFields(this)
    CollidableDestroyableDamageableLayer__uset_initWidth(this, jm_getWidth_0(l_layerInfo))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableLayer__uset_initHeight(this, jm_getHeight_0(l_layerInfo))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableDestroyableDamageableLayer__uset_groupInterface(this, l_groupInterface)
    CollidableDestroyableDamageableLayer__uset_pickupBehavior(this, PickupBehavior__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__new_4%(p_groupInterface%, p_name%, p_layerInfo%, p_viewPosition%)
    Local this%
    CollidableDestroyableDamageableLayer__clinit()
    this = jnew(jcid_CollidableDestroyableDamageableLayer, jsize_CollidableDestroyableDamageableLayer)
    CollidableDestroyableDamageableLayer__init_4(this, p_groupInterface, p_name, p_layerInfo, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_initPosition_0%(this%)
    jm_setPosition_3__hIII(this, CollidableDestroyableDamageableLayer__uget_initX(this), CollidableDestroyableDamageableLayer__uget_initY(this), CollidableDestroyableDamageableLayer__uget_initZ(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_initPositionXYZ_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    CollidableDestroyableDamageableLayer__uset_initX(this, l_x)
    CollidableDestroyableDamageableLayer__uset_initY(this, l_y)
    CollidableDestroyableDamageableLayer__uset_initZ(this, l_z)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    CollidableCompositeLayer__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_damage_2__pII%(this%, p_damage%, p_damageType%)
    Local l_damage%, l_damageType%
    l_damage = p_damage
    l_damageType = p_damageType
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CollidableDestroyableDamageableLayer__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_getDamage_1__pI%(this%, p_damageType%)
    Local l_damageType%
    l_damageType = p_damageType
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CollidableDestroyableDamageableLayer__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_isDestroyed_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CollidableDestroyableDamageableLayer__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_getGroupInterface_0%(this%)
    Return CollidableDestroyableDamageableLayer__uget_groupInterface(this)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_setGroupInterface_1__pA%(this%, p_teamInterface%)
    Local l_teamInterface%
    l_teamInterface = p_teamInterface
    CollidableDestroyableDamageableLayer__uset_groupInterface(this, l_teamInterface)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    CollidableDestroyableDamageableLayer__uset_allBinaryGameLayerManagerP(this, l_allBinaryGameLayerManager)
    If (CollidableDestroyableDamageableLayer__uget_allBinaryGameLayerManagerP(this) = 0) Then
        jthrow(RuntimeException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_isReadyForExplosion_0%(this%)
    Return CollidableDestroyableDamageableLayer__uget_readyForExplosion(this)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_setReadyForExplosion_1__pZ%(this%, p_isReadyForExplosion%)
    Local l_isReadyForExplosion%
    l_isReadyForExplosion = p_isReadyForExplosion
    CollidableDestroyableDamageableLayer__uset_readyForExplosion(this, l_isReadyForExplosion)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_getInitWidth_0%(this%)
    Return CollidableDestroyableDamageableLayer__uget_initWidth(this)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_getInitHeight_0%(this%)
    Return CollidableDestroyableDamageableLayer__uget_initHeight(this)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_getInitX_0%(this%)
    Return CollidableDestroyableDamageableLayer__uget_initX(this)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_getInitY_0%(this%)
    Return CollidableDestroyableDamageableLayer__uget_initY(this)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_up_0%(this%)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_down_0%(this%)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_right_0%(this%)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_left_0%(this%)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_strafeLeft_0%(this%)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_strafeRight_0%(this%)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_fire_2__pOO%(this%, p_layerManager%, p_gameKeyEvent%)
    Local l_layerManager%, l_gameKeyEvent%
    l_layerManager = p_layerManager
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_special1_2__pOO%(this%, p_layerManager%, p_gameKeyEvent%)
    Local l_layerManager%, l_gameKeyEvent%
    l_layerManager = p_layerManager
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_special2_2__pOO%(this%, p_layerManager%, p_gameKeyEvent%)
    Local l_layerManager%, l_gameKeyEvent%
    l_layerManager = p_layerManager
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_special3_2__pOO%(this%, p_layerManager%, p_gameKeyEvent%)
    Local l_layerManager%, l_gameKeyEvent%
    l_layerManager = p_layerManager
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_special4_2__pOO%(this%, p_layerManager%, p_gameKeyEvent%)
    Local l_layerManager%, l_gameKeyEvent%
    l_layerManager = p_layerManager
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_special5_2__pOO%(this%, p_layerManager%, p_gameKeyEvent%)
    Local l_layerManager%, l_gameKeyEvent%
    l_layerManager = p_layerManager
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_upAnalog_1__pI%(this%, p_yAnalogValue%)
    Local l_yAnalogValue%
    l_yAnalogValue = p_yAnalogValue
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_downAnalog_1__pI%(this%, p_yAnalogValue%)
    Local l_yAnalogValue%
    l_yAnalogValue = p_yAnalogValue
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_rightAnalog_1__pI%(this%, p_xAnalogValue%)
    Local l_xAnalogValue%
    l_xAnalogValue = p_xAnalogValue
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_leftAnalog_1__pI%(this%, p_xAnalogValue%)
    Local l_xAnalogValue%
    l_xAnalogValue = p_xAnalogValue
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_rightTrigger_3__pOOI%(this%, p_layerManager%, p_gameKeyEvent%, p_xAnalogValue%)
    Local l_layerManager%, l_gameKeyEvent%, l_xAnalogValue%
    l_layerManager = p_layerManager
    l_gameKeyEvent = p_gameKeyEvent
    l_xAnalogValue = p_xAnalogValue
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_leftTrigger_3__pOOI%(this%, p_layerManager%, p_gameKeyEvent%, p_xAnalogValue%)
    Local l_layerManager%, l_gameKeyEvent%, l_xAnalogValue%
    l_layerManager = p_layerManager
    l_gameKeyEvent = p_gameKeyEvent
    l_xAnalogValue = p_xAnalogValue
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_onDestroyed_1__pO%(this%, p_destroyedEvent%)
    Local l_destroyedEvent%
    l_destroyedEvent = p_destroyedEvent
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_getPickupBehavior_0%(this%)
    Return CollidableDestroyableDamageableLayer__uget_pickupBehavior(this)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_setPickupBehavior_1__pO%(this%, p_pickupBehavior%)
    Local l_pickupBehavior%
    l_pickupBehavior = p_pickupBehavior
    CollidableDestroyableDamageableLayer__uset_pickupBehavior(this, l_pickupBehavior)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_addPart_1__pO%(this%, p_pickedUpLayerInterfaceFactoryInterface%)
    Local l_pickedUpLayerInterfaceFactoryInterface%
    l_pickedUpLayerInterfaceFactoryInterface = p_pickedUpLayerInterfaceFactoryInterface
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_setPartInterfaceArray_1__pA%(this%, p_partInterfaceArray%)
    Local l_partInterfaceArray%
    l_partInterfaceArray = p_partInterfaceArray
    CollidableDestroyableDamageableLayer__uset_partInterfaceArrayP(this, l_partInterfaceArray)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_getPartInterfaceArray_0%(this%)
    Return CollidableDestroyableDamageableLayer__uget_partInterfaceArrayP(this)
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_toStringAppend_1__pO%(this%, p_stringBuffer%)
    Local l_stringBuffer%, l_commonSeps%, l_positionStrings%, l_groupInterfaceArray%, l_size%
    Local l_index%, jfirst_N82082%, l_pickupBehavior%
    l_stringBuffer = p_stringBuffer
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_positionStrings = PositionStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableCompositeLayer__m_toStringAppend_1__hO__xStringMaker(this, l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_groupInterfaceArray = jm_getGroupInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_groupInterfaceArray)
    l_index = 0
    jfirst_N82082 = 1
    Repeat
        If (Not jfirst_N82082) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N82082 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(jr_aget(l_groupInterfaceArray, l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_COMMA(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pickupBehavior = jm_getPickupBehavior_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_pickupBehavior <> 0) Then
        jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_pickupBehavior))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, CollidableDestroyableDamageableLayer__sget_READYFOREXPLOSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, CollidableDestroyableDamageableLayer__uget_readyForExplosion(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_INIT(CollidableDestroyableDamageableLayer__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_X_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, CollidableDestroyableDamageableLayer__uget_initX(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Y_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, CollidableDestroyableDamageableLayer__uget_initX(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Z_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, CollidableDestroyableDamageableLayer__uget_initZ(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableDestroyableDamageableLayer__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_toStringAppend_1__hO__xStringMaker(this, l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_73bbfbf1e0b82224 "ReadyForExplosion: "

