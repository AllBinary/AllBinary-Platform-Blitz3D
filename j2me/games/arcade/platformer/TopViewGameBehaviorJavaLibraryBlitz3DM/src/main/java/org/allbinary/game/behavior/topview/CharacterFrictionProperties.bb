; jpackage org.allbinary.game.behavior.topview
; jclass CharacterFrictionProperties extends FrictionProperties
; jfield CharacterFrictionProperties WATER_FRICTION_NOMINATOR AIR_FRICTION_NOMINATOR COLLISION_FRICTION_NOMINATOR
Global CharacterFrictionProperties__sinit% = 0
Function CharacterFrictionProperties__clinit%()
    If (CharacterFrictionProperties__sinit <> 0) Then
        Return 0
    EndIf
    CharacterFrictionProperties__sinit = 1
    FrictionProperties__clinit()
    Return 0
    Return 0
End Function
Function CharacterFrictionProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function CharacterFrictionProperties__init_3%(this%, p_airFriction%, p_waterFriction%, p_collisionFriction%)
    Local l_airFriction%, l_waterFriction%, l_collisionFriction%
    l_airFriction = p_airFriction
    l_waterFriction = p_waterFriction
    l_collisionFriction = p_collisionFriction
    FrictionProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterFrictionProperties__initFields(this)
    CharacterFrictionProperties__uset_AIR_FRICTION_NOMINATOR(this, (FrictionData__s_getFrictionDenominator_0() - l_airFriction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterFrictionProperties__uset_COLLISION_FRICTION_NOMINATOR(this, (FrictionData__s_getFrictionDenominator_0() - l_collisionFriction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CharacterFrictionProperties__uset_WATER_FRICTION_NOMINATOR(this, (FrictionData__s_getFrictionDenominator_0() - l_waterFriction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CharacterFrictionProperties__new_3%(p_airFriction%, p_waterFriction%, p_collisionFriction%)
    Local this%
    CharacterFrictionProperties__clinit()
    this = jnew(jcid_CharacterFrictionProperties, jsize_CharacterFrictionProperties)
    CharacterFrictionProperties__init_3(this, p_airFriction, p_waterFriction, p_collisionFriction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CharacterFrictionProperties__m_getWATER_FRICTION_NOMINATOR_0%(this%)
    Return CharacterFrictionProperties__uget_WATER_FRICTION_NOMINATOR(this)
    Return 0
    Return 0
End Function
Function CharacterFrictionProperties__m_getAIR_FRICTION_NOMINATOR_0%(this%)
    Return CharacterFrictionProperties__uget_AIR_FRICTION_NOMINATOR(this)
    Return 0
    Return 0
End Function
Function CharacterFrictionProperties__m_getCOLLISION_FRICTION_NOMINATOR_0%(this%)
    Return CharacterFrictionProperties__uget_COLLISION_FRICTION_NOMINATOR(this)
    Return 0
    Return 0
End Function

