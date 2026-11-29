; jpackage org.allbinary.game.ag.ai
; jclass ReverseVelocityBoundsVisitor extends Object implements BoundsVisitorInterface
; jfield ReverseVelocityBoundsVisitor logUtil velocityInterface layerInterface
Global ReverseVelocityBoundsVisitor__sinit% = 0
Function ReverseVelocityBoundsVisitor__clinit%()
    If (ReverseVelocityBoundsVisitor__sinit <> 0) Then
        Return 0
    EndIf
    ReverseVelocityBoundsVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ReverseVelocityBoundsVisitor__initFields%(this%)
    ReverseVelocityBoundsVisitor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReverseVelocityBoundsVisitor__init_1%(this%, p_layerInterface%)
    Local l_layerInterface%, l_velocityInterfaceCompositeInterface%
    l_layerInterface = p_layerInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReverseVelocityBoundsVisitor__initFields(this)
    ReverseVelocityBoundsVisitor__uset_layerInterface(this, l_layerInterface)
    l_velocityInterfaceCompositeInterface = l_layerInterface
    ReverseVelocityBoundsVisitor__uset_velocityInterface(this, jm_getVelocityProperties_0(l_velocityInterfaceCompositeInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReverseVelocityBoundsVisitor__new_1%(p_layerInterface%)
    Local this%
    ReverseVelocityBoundsVisitor__clinit()
    this = jnew(jcid_ReverseVelocityBoundsVisitor, jsize_ReverseVelocityBoundsVisitor)
    ReverseVelocityBoundsVisitor__init_1(this, p_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ReverseVelocityBoundsVisitor__m_getX_0%(this%)
    Return jm_getXP_0(ReverseVelocityBoundsVisitor__uget_layerInterface(this))
    Return 0
    Return 0
End Function
Function ReverseVelocityBoundsVisitor__m_getY_0%(this%)
    Return jm_getYP_0(ReverseVelocityBoundsVisitor__uget_layerInterface(this))
    Return 0
    Return 0
End Function
Function ReverseVelocityBoundsVisitor__m_minX_0%(this%)
    If (jm_getUnscaled_0(jm_getVelocityXBasicDecimalP_0(ReverseVelocityBoundsVisitor__uget_velocityInterface(this))) < 0) Then
        jm_multiplyint_1__hI(jm_getVelocityXBasicDecimalP_0(ReverseVelocityBoundsVisitor__uget_velocityInterface(this)), ($FFFFFFFF))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ReverseVelocityBoundsVisitor__m_maxX_0%(this%)
    If (jm_getUnscaled_0(jm_getVelocityXBasicDecimalP_0(ReverseVelocityBoundsVisitor__uget_velocityInterface(this))) > 0) Then
        jm_multiplyint_1__hI(jm_getVelocityXBasicDecimalP_0(ReverseVelocityBoundsVisitor__uget_velocityInterface(this)), ($FFFFFFFF))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ReverseVelocityBoundsVisitor__m_minY_0%(this%)
    If (jm_getUnscaled_0(jm_getVelocityYBasicDecimalP_0(ReverseVelocityBoundsVisitor__uget_velocityInterface(this))) < 0) Then
        jm_multiplyint_1__hI(jm_getVelocityYBasicDecimalP_0(ReverseVelocityBoundsVisitor__uget_velocityInterface(this)), ($FFFFFFFF))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ReverseVelocityBoundsVisitor__m_maxY_0%(this%)
    If (jm_getUnscaled_0(jm_getVelocityYBasicDecimalP_0(ReverseVelocityBoundsVisitor__uget_velocityInterface(this))) > 0) Then
        jm_multiplyint_1__hI(jm_getVelocityYBasicDecimalP_0(ReverseVelocityBoundsVisitor__uget_velocityInterface(this)), ($FFFFFFFF))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

