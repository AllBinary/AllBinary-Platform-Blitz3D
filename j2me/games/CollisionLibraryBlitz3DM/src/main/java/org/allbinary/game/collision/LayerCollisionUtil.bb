; jpackage org.allbinary.game.collision
; jclass LayerCollisionUtil extends Object
; jfield LayerCollisionUtil collisionProcessor
Global LayerCollisionUtil__sinit% = 0
Global LayerCollisionUtil__sv_instance% = 0
Function LayerCollisionUtil__sget_instance%()
    LayerCollisionUtil__clinit()
    Return LayerCollisionUtil__sv_instance
    Return 0
End Function
Function LayerCollisionUtil__sset_instance%(v%)
    LayerCollisionUtil__clinit()
    LayerCollisionUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LayerCollisionUtil__clinit%()
    If (LayerCollisionUtil__sinit <> 0) Then
        Return 0
    EndIf
    LayerCollisionUtil__sinit = 1
    Object__clinit()
    LayerCollisionUtil__sv_instance = LayerCollisionUtil__new_0()
    Return 0
    Return 0
End Function
Function LayerCollisionUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function LayerCollisionUtil__s_getInstance_0%()
    LayerCollisionUtil__clinit()
    Return LayerCollisionUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LayerCollisionUtil__init_0%(this%)
    Local l_features%, l_gameFeatureFactory%, jt_0%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerCollisionUtil__initFields(this)
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameFeatureFactory = GameFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isAnyThreed_0(OpenGLFeatureUtil__s_getInstance_0()) <> 0)
    If jt_0 Then
        jt_0 = (jm_isFeature_1__hU(l_features, jgetf_COLLISIONS_FORCED_TWO_DIMENSIONAL(l_gameFeatureFactory)) = 0)
    EndIf
    If jt_0 Then
        LayerCollisionUtil__uset_collisionProcessor(this, CollisionThreedProcessor__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        LayerCollisionUtil__uset_collisionProcessor(this, Collision2DProcessor__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LayerCollisionUtil__new_0%()
    Local this%
    LayerCollisionUtil__clinit()
    this = jnew(jcid_LayerCollisionUtil, jsize_LayerCollisionUtil)
    LayerCollisionUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerCollisionUtil__m_isCollision_2__pOO%(this%, p_myLayer%, p_myLayer2%)
    Local l_myLayer%, l_myLayer2%
    l_myLayer = p_myLayer
    l_myLayer2 = p_myLayer2
    Return jm_isCollision_2__hOO__xAllBinaryLayer_AllBinaryLayer(LayerCollisionUtil__uget_collisionProcessor(this), l_myLayer, l_myLayer2)
    Return 0
    Return 0
End Function

