; jpackage org.allbinary.game.combat.destroy.event
; jclass DestroyEventFactory extends Object implements AllBinaryEventObjectFactoryInterface
; jfield DestroyEventFactory combatGameCanvas
Global DestroyEventFactory__sinit% = 0
Function DestroyEventFactory__clinit%()
    If (DestroyEventFactory__sinit <> 0) Then
        Return 0
    EndIf
    DestroyEventFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DestroyEventFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function DestroyEventFactory__init_1%(this%, p_combatGameCanvas%)
    Local l_combatGameCanvas%
    l_combatGameCanvas = p_combatGameCanvas
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DestroyEventFactory__initFields(this)
    DestroyEventFactory__uset_combatGameCanvas(this, l_combatGameCanvas)
    Return 0
    Return 0
End Function
Function DestroyEventFactory__new_1%(p_combatGameCanvas%)
    Local this%
    DestroyEventFactory__clinit()
    this = jnew(jcid_DestroyEventFactory, jsize_DestroyEventFactory)
    DestroyEventFactory__init_1(this, p_combatGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DestroyEventFactory__m_getInstance_0%(this%)
    Return DestroyedEvent__new_1(DestroyEventFactory__uget_combatGameCanvas(this))
    Return 0
    Return 0
End Function

