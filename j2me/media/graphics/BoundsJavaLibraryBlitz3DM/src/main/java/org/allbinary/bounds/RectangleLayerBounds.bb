; jpackage org.allbinary.bounds
; jclass RectangleLayerBounds extends LayerBounds
Global RectangleLayerBounds__sinit% = 0
Function RectangleLayerBounds__clinit%()
    If (RectangleLayerBounds__sinit <> 0) Then
        Return 0
    EndIf
    RectangleLayerBounds__sinit = 1
    LayerBounds__clinit()
    Return 0
    Return 0
End Function
Function RectangleLayerBounds__initFields%(this%)
    Return 0
    Return 0
End Function
Function RectangleLayerBounds__init_1%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    LayerBounds__init_1(this, l_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RectangleLayerBounds__initFields(this)
    Return 0
    Return 0
End Function
Function RectangleLayerBounds__new_1%(p_rectangle%)
    Local this%
    RectangleLayerBounds__clinit()
    this = jnew(jcid_RectangleLayerBounds, jsize_RectangleLayerBounds)
    RectangleLayerBounds__init_1(this, p_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RectangleLayerBounds__m_visit_1__pO%(this%, p_boundsVisitorInterface%)
    Local l_boundsVisitorInterface%
    l_boundsVisitorInterface = p_boundsVisitorInterface
    If (jm_getX_0(l_boundsVisitorInterface) > jm_getMaxX_0(RectangleLayerBounds__uget_rectangle(this))) Then
        jm_maxX_0(l_boundsVisitorInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getY_0(l_boundsVisitorInterface) > jm_getMaxY_0(RectangleLayerBounds__uget_rectangle(this))) Then
        jm_maxY_0(l_boundsVisitorInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getX_0(l_boundsVisitorInterface) < jm_getX_0(jm_getPoint_0(RectangleLayerBounds__uget_rectangle(this)))) Then
        jm_minX_0(l_boundsVisitorInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getY_0(l_boundsVisitorInterface) < jm_getY_0(jm_getPoint_0(RectangleLayerBounds__uget_rectangle(this)))) Then
        jm_minY_0(l_boundsVisitorInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

