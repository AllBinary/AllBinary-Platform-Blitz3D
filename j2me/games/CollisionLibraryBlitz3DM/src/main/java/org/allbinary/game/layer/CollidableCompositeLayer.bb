; jpackage org.allbinary.game.layer
; jclass CollidableCompositeLayer extends AllBinaryGameLayer implements CollidableInterfaceCompositeInterface
; jfield CollidableCompositeLayer collidableInferface
Global CollidableCompositeLayer__sinit% = 0
Global CollidableCompositeLayer__sv_NULL_COLLIDABLE_COMPOSITE_LAYER% = 0
Function CollidableCompositeLayer__sget_NULL_COLLIDABLE_COMPOSITE_LAYER%()
    CollidableCompositeLayer__clinit()
    Return CollidableCompositeLayer__sv_NULL_COLLIDABLE_COMPOSITE_LAYER
    Return 0
End Function
Function CollidableCompositeLayer__sset_NULL_COLLIDABLE_COMPOSITE_LAYER%(v%)
    CollidableCompositeLayer__clinit()
    CollidableCompositeLayer__sv_NULL_COLLIDABLE_COMPOSITE_LAYER = v
    Return v
    Return 0
End Function
Function CollidableCompositeLayer__clinit%()
    If (CollidableCompositeLayer__sinit <> 0) Then
        Return 0
    EndIf
    CollidableCompositeLayer__sinit = 1
    AllBinaryGameLayer__clinit()
    CollidableCompositeLayer__sv_NULL_COLLIDABLE_COMPOSITE_LAYER = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function CollidableCompositeLayer__initFields%(this%)
    CollidableCompositeLayer__uset_collidableInferface(this, jm_createBehavior_0(CollidableNeverCollideBehaviorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableCompositeLayer__s_getNullInstance_0%()
    CollidableCompositeLayer__clinit()
    If (CollidableCompositeLayer__sget_NULL_COLLIDABLE_COMPOSITE_LAYER() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        CollidableCompositeLayer__sset_NULL_COLLIDABLE_COMPOSITE_LAYER(CollidableCompositeLayer__new_4(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), RectangleFactory__sget_SINGLETON(), ViewPositionBase__sget_NULL_VIEW_POSITION(), CollidableNeverCollideBehaviorFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return CollidableCompositeLayer__sget_NULL_COLLIDABLE_COMPOSITE_LAYER()
    Return 0
    Return 0
End Function
Function CollidableCompositeLayer__init_4%(this%, p_name%, p_layerInfo%, p_viewPosition%, p_collidableBaseBehaviorFactory%)
    Local l_name%, l_layerInfo%, l_viewPosition%, l_collidableBaseBehaviorFactory%
    l_name = p_name
    l_layerInfo = p_layerInfo
    l_viewPosition = p_viewPosition
    l_collidableBaseBehaviorFactory = p_collidableBaseBehaviorFactory
    AllBinaryGameLayer__init_3(this, l_name, l_layerInfo, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableCompositeLayer__initFields(this)
    If (l_collidableBaseBehaviorFactory <> CollidableNeverCollideBehaviorFactory__s_getInstance_0()) Then
        jm_setCollidableInferface_1__hU(this, jm_createBehavior_0(l_collidableBaseBehaviorFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CollidableCompositeLayer__new_4%(p_name%, p_layerInfo%, p_viewPosition%, p_collidableBaseBehaviorFactory%)
    Local this%
    CollidableCompositeLayer__clinit()
    this = jnew(jcid_CollidableCompositeLayer, jsize_CollidableCompositeLayer)
    CollidableCompositeLayer__init_4(this, p_name, p_layerInfo, p_viewPosition, p_collidableBaseBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableCompositeLayer__m_getArtificialIntelligenceInterface_0%(this%)
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(CollidableCompositeLayer__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ArtificialIntelligence__s_getInstance_0()
    Return 0
    Return 0
End Function
Function CollidableCompositeLayer__m_getCollidableInferface_0%(this%)
    Return CollidableCompositeLayer__uget_collidableInferface(this)
    Return 0
    Return 0
End Function
Function CollidableCompositeLayer__m_setCollidableInferface_1__pO%(this%, p_collidableInferface%)
    Local l_collidableInferface%
    l_collidableInferface = p_collidableInferface
    CollidableCompositeLayer__uset_collidableInferface(this, l_collidableInferface)
    Return 0
    Return 0
End Function
Function CollidableCompositeLayer__m_implmentsCollidableInterface_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function CollidableCompositeLayer__m_toStringAppend_1__pO%(this%, p_stringBuffer%)
    Local l_stringBuffer%, l_commonSeps%
    l_stringBuffer = p_stringBuffer
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameLayer__m_toStringAppend_1__hO__xStringMaker(this, l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getCollidableInferface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableCompositeLayer__m_toString_0%(this%)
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

