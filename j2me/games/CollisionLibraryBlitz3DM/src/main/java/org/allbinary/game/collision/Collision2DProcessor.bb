; jpackage org.allbinary.game.collision
; jclass Collision2DProcessor extends CollisionProcessor
Global Collision2DProcessor__sinit% = 0
Function Collision2DProcessor__clinit%()
    If (Collision2DProcessor__sinit <> 0) Then
        Return 0
    EndIf
    Collision2DProcessor__sinit = 1
    CollisionProcessor__clinit()
    Return 0
    Return 0
End Function
Function Collision2DProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function Collision2DProcessor__init_0%(this%)
    CollisionProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Collision2DProcessor__initFields(this)
    Return 0
End Function
Function Collision2DProcessor__new_0%()
    Local this%
    Collision2DProcessor__clinit()
    this = jnew(jcid_Collision2DProcessor, jsize_Collision2DProcessor)
    Collision2DProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Collision2DProcessor__m_isCollision_2__pOO%(this%, p_myLayer%, p_myLayer2%)
    Local l_myLayer%, l_myLayer2%, jt_0%, jt_1%, jt_2%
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
    If jt_2 Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function

