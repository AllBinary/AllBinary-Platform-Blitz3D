; jpackage org.allbinary.game.collision
; jclass CollisionProcessor extends Object
Global CollisionProcessor__sinit% = 0
Function CollisionProcessor__clinit%()
    If (CollisionProcessor__sinit <> 0) Then
        Return 0
    EndIf
    CollisionProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CollisionProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollisionProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CollisionProcessor__initFields(this)
    Return 0
End Function
Function CollisionProcessor__new_0%()
    Local this%
    CollisionProcessor__clinit()
    this = jnew(jcid_CollisionProcessor, jsize_CollisionProcessor)
    CollisionProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollisionProcessor__m_isCollision_2__pOO%(this%, p_myLayer%, p_myLayer2%)
    Local l_myLayer%, l_myLayer2%
    l_myLayer = p_myLayer
    l_myLayer2 = p_myLayer2
    Return 0
    Return 0
    Return 0
End Function

