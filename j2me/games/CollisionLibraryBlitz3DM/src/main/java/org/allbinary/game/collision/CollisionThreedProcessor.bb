; jpackage org.allbinary.game.collision
; jclass CollisionThreedProcessor extends CollisionProcessor
Global CollisionThreedProcessor__sinit% = 0
Function CollisionThreedProcessor__clinit%()
    If (CollisionThreedProcessor__sinit <> 0) Then
        Return 0
    EndIf
    CollisionThreedProcessor__sinit = 1
    CollisionProcessor__clinit()
    Return 0
    Return 0
End Function
Function CollisionThreedProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function CollisionThreedProcessor__init_0%(this%)
    CollisionProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CollisionThreedProcessor__initFields(this)
    Return 0
End Function
Function CollisionThreedProcessor__new_0%()
    Local this%
    CollisionThreedProcessor__clinit()
    this = jnew(jcid_CollisionThreedProcessor, jsize_CollisionThreedProcessor)
    CollisionThreedProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollisionThreedProcessor__m_isCollision_2__pOO%(this%, p_myLayer%, p_myLayer2%)
    Local l_myLayer%, l_myLayer2%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%
    l_myLayer = p_myLayer
    l_myLayer2 = p_myLayer2
    jt_0 = (jm_getXP_0(l_myLayer2) >= jm_getX2_0(l_myLayer))
    If Not jt_0 Then
        jt_0 = (jm_getYP_0(l_myLayer2) >= jm_getY2_0(l_myLayer))
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_getX2_0(l_myLayer2) <= jm_getXP_0(l_myLayer))
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (jm_getY2_0(l_myLayer2) <= jm_getYP_0(l_myLayer))
    EndIf
    jt_3 = jt_2
    If Not jt_3 Then
        jt_3 = (jm_getZP_0(l_myLayer2) < jm_getZ2_0(l_myLayer))
    EndIf
    jt_4 = jt_3
    If Not jt_4 Then
        jt_4 = (jm_getZ2_0(l_myLayer2) > jm_getZP_0(l_myLayer))
    EndIf
    If jt_4 Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function

