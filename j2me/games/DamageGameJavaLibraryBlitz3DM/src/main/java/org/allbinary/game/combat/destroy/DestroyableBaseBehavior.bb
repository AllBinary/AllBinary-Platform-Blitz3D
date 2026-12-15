; jpackage org.allbinary.game.combat.destroy
; jclass DestroyableBaseBehavior extends Object implements DestroyableInterface
Global DestroyableBaseBehavior__sinit% = 0
Global DestroyableBaseBehavior__sv_instance% = 0
Function DestroyableBaseBehavior__sget_instance%()
    DestroyableBaseBehavior__clinit()
    Return DestroyableBaseBehavior__sv_instance
    Return 0
End Function
Function DestroyableBaseBehavior__sset_instance%(v%)
    DestroyableBaseBehavior__clinit()
    DestroyableBaseBehavior__sv_instance = v
    Return v
    Return 0
End Function
Function DestroyableBaseBehavior__clinit%()
    If (DestroyableBaseBehavior__sinit <> 0) Then
        Return 0
    EndIf
    DestroyableBaseBehavior__sinit = 1
    Object__clinit()
    DestroyableBaseBehavior__sv_instance = DestroyableBaseBehavior__new_0()
    Return 0
    Return 0
End Function
Function DestroyableBaseBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function DestroyableBaseBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DestroyableBaseBehavior__initFields(this)
    Return 0
End Function
Function DestroyableBaseBehavior__new_0%()
    Local this%
    DestroyableBaseBehavior__clinit()
    this = jnew(jcid_DestroyableBaseBehavior, jsize_DestroyableBaseBehavior)
    DestroyableBaseBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DestroyableBaseBehavior__s_getInstance_0%()
    DestroyableBaseBehavior__clinit()
    Return DestroyableBaseBehavior__sget_instance()
    Return 0
    Return 0
End Function
Function DestroyableBaseBehavior__m_getName_0%(this%)
    Return jm_getName_0(jr_classOfObject(this))
    Return 0
    Return 0
End Function
Function DestroyableBaseBehavior__m_isDestroyed_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyableBaseBehavior__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    Return 0
    Return 0
End Function

