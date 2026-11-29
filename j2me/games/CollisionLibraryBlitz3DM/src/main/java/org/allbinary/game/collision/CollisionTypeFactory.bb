; jpackage org.allbinary.game.collision
; jclass CollisionTypeFactory extends Object
; jfield CollisionTypeFactory NONE DAMAGE PICKUP COLLISION
Global CollisionTypeFactory__sinit% = 0
Global CollisionTypeFactory__sv_SINGLETON% = 0
Function CollisionTypeFactory__sget_SINGLETON%()
    CollisionTypeFactory__clinit()
    Return CollisionTypeFactory__sv_SINGLETON
    Return 0
End Function
Function CollisionTypeFactory__sset_SINGLETON%(v%)
    CollisionTypeFactory__clinit()
    CollisionTypeFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function CollisionTypeFactory__clinit%()
    If (CollisionTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    CollisionTypeFactory__sinit = 1
    Object__clinit()
    CollisionTypeFactory__sv_SINGLETON = CollisionTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function CollisionTypeFactory__initFields%(this%)
    CollisionTypeFactory__uset_NONE(this, CollisionType__new_1(jr_str(jls_6adf97f83acf6453)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollisionTypeFactory__uset_DAMAGE(this, CollisionType__new_1(jr_str(jls_b9f24e8353132620)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollisionTypeFactory__uset_PICKUP(this, CollisionType__new_1(jr_str(jls_96fd07f8244c1d8b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollisionTypeFactory__uset_COLLISION(this, CollisionType__new_1(jr_str(jls_15fb6ccbd11ebebc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollisionTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CollisionTypeFactory__initFields(this)
    Return 0
End Function
Function CollisionTypeFactory__new_0%()
    Local this%
    CollisionTypeFactory__clinit()
    this = jnew(jcid_CollisionTypeFactory, jsize_CollisionTypeFactory)
    CollisionTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollisionTypeFactory__s_getInstance_0%()
    CollisionTypeFactory__clinit()
    Return CollisionTypeFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_15fb6ccbd11ebebc "Collision"
; jstr jls_6adf97f83acf6453 "None"
; jstr jls_96fd07f8244c1d8b "Pickup"
; jstr jls_b9f24e8353132620 "Damage"

