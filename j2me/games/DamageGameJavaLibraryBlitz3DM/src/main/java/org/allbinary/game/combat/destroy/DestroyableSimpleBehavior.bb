; jpackage org.allbinary.game.combat.destroy
; jclass DestroyableSimpleBehavior extends DestroyableBaseBehavior
; jfield DestroyableSimpleBehavior ownerLayer destroyed
Global DestroyableSimpleBehavior__sinit% = 0
Function DestroyableSimpleBehavior__clinit%()
    If (DestroyableSimpleBehavior__sinit <> 0) Then
        Return 0
    EndIf
    DestroyableSimpleBehavior__sinit = 1
    DestroyableBaseBehavior__clinit()
    Return 0
    Return 0
End Function
Function DestroyableSimpleBehavior__initFields%(this%)
    DestroyableSimpleBehavior__uset_destroyed(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyableSimpleBehavior__init_1%(this%, p_ownerLayer%)
    Local l_ownerLayer%
    l_ownerLayer = p_ownerLayer
    DestroyableBaseBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DestroyableSimpleBehavior__initFields(this)
    DestroyableSimpleBehavior__uset_ownerLayer(this, l_ownerLayer)
    Return 0
    Return 0
End Function
Function DestroyableSimpleBehavior__new_1%(p_ownerLayer%)
    Local this%
    DestroyableSimpleBehavior__clinit()
    this = jnew(jcid_DestroyableSimpleBehavior, jsize_DestroyableSimpleBehavior)
    DestroyableSimpleBehavior__init_1(this, p_ownerLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DestroyableSimpleBehavior__m_isDestroyed_0%(this%)
    Return DestroyableSimpleBehavior__uget_destroyed(this)
    Return 0
    Return 0
End Function
Function DestroyableSimpleBehavior__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    DestroyableSimpleBehavior__uset_destroyed(this, l_destroyed)
    If (jm_isDestroyed_0(this) <> 0) Then
        jm_add_1__hO(DestroyedLayerProcessor__s_getInstance_0(), DestroyableSimpleBehavior__uget_ownerLayer(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

