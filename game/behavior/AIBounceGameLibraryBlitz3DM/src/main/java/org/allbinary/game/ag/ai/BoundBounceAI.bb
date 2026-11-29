; jpackage org.allbinary.game.ag.ai
; jclass BoundBounceAI extends BasicAI
; jfield BoundBounceAI currentRelativeAngle layerBounds boundsVisitorInterface
Global BoundBounceAI__sinit% = 0
Function BoundBounceAI__clinit%()
    If (BoundBounceAI__sinit <> 0) Then
        Return 0
    EndIf
    BoundBounceAI__sinit = 1
    BasicAI__clinit()
    Return 0
    Return 0
End Function
Function BoundBounceAI__initFields%(this%)
    BoundBounceAI__uset_currentRelativeAngle(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BoundBounceAI__init_4%(this%, p_ownerLayerInterface%, p_gameInput%, p_layerBounds%, p_boundsVisitorInterface%)
    Local l_ownerLayerInterface%, l_gameInput%, l_layerBounds%, l_boundsVisitorInterface%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    l_layerBounds = p_layerBounds
    l_boundsVisitorInterface = p_boundsVisitorInterface
    BasicAI__init_2(this, l_ownerLayerInterface, l_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BoundBounceAI__initFields(this)
    BoundBounceAI__uset_layerBounds(this, l_layerBounds)
    BoundBounceAI__uset_boundsVisitorInterface(this, l_boundsVisitorInterface)
    Return 0
    Return 0
End Function
Function BoundBounceAI__new_4%(p_ownerLayerInterface%, p_gameInput%, p_layerBounds%, p_boundsVisitorInterface%)
    Local this%
    BoundBounceAI__clinit()
    this = jnew(jcid_BoundBounceAI, jsize_BoundBounceAI)
    BoundBounceAI__init_4(this, p_ownerLayerInterface, p_gameInput, p_layerBounds, p_boundsVisitorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BoundBounceAI__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_rectange%
    l_graphics = p_graphics
    l_rectange = jm_getRectangleP_0(BoundBounceAI__uget_layerBounds(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawRect_4__hIIII(l_graphics, jm_getX_0(jm_getPoint_0(l_rectange)), jm_getY_0(jm_getPoint_0(l_rectange)), jm_getWidth_0(l_rectange), jm_getHeight_0(l_rectange))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BoundBounceAI__m_processAI_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jm_visit_1__hO(BoundBounceAI__uget_layerBounds(this), BoundBounceAI__uget_boundsVisitorInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

