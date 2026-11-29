; jpackage org.allbinary.game.collision
; jclass CollisionType extends Object
; jfield CollisionType name
Global CollisionType__sinit% = 0
Function CollisionType__clinit%()
    If (CollisionType__sinit <> 0) Then
        Return 0
    EndIf
    CollisionType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CollisionType__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollisionType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollisionType__initFields(this)
    CollisionType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function CollisionType__new_1%(p_name%)
    Local this%
    CollisionType__clinit()
    this = jnew(jcid_CollisionType, jsize_CollisionType)
    CollisionType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollisionType__m_toString_0%(this%)
    Return CollisionType__uget_name(this)
    Return 0
    Return 0
End Function

