; jpackage org.allbinary.game.physics.acceleration
; jclass GravityUtil extends Object
; jfield GravityUtil GAME_GRAVITY_VELOCITY MAX_GAME_VELOCITY
Global GravityUtil__sinit% = 0
Global GravityUtil__sv_instance% = 0
Function GravityUtil__sget_instance%()
    GravityUtil__clinit()
    Return GravityUtil__sv_instance
    Return 0
End Function
Function GravityUtil__sset_instance%(v%)
    GravityUtil__clinit()
    GravityUtil__sv_instance = v
    Return v
    Return 0
End Function
Function GravityUtil__clinit%()
    If (GravityUtil__sinit <> 0) Then
        Return 0
    EndIf
    GravityUtil__sinit = 1
    Object__clinit()
    GravityUtil__sv_instance = GravityUtil__new_0()
    Return 0
    Return 0
End Function
Function GravityUtil__initFields%(this%)
    GravityUtil__uset_GAME_GRAVITY_VELOCITY(this, 1800)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GravityUtil__uset_MAX_GAME_VELOCITY(this, 18000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GravityUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GravityUtil__initFields(this)
    Return 0
End Function
Function GravityUtil__new_0%()
    Local this%
    GravityUtil__clinit()
    this = jnew(jcid_GravityUtil, jsize_GravityUtil)
    GravityUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GravityUtil__s_getInstance_0%()
    GravityUtil__clinit()
    Return GravityUtil__sget_instance()
    Return 0
    Return 0
End Function
Function GravityUtil__m_process_2__pOI%(this%, p_velocityProperties%, p_customGravity%)
    Local l_velocityProperties%, l_customGravity%
    l_velocityProperties = p_velocityProperties
    l_customGravity = p_customGravity
    jm_addint_1__hI(jm_getVelocityYBasicDecimalP_0(l_velocityProperties), l_customGravity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

