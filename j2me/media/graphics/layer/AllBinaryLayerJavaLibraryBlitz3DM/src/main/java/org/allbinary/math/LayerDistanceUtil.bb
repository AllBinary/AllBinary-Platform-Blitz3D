; jpackage org.allbinary.math
; jclass LayerDistanceUtil extends Object
; jfield LayerDistanceUtil mathUtil
Global LayerDistanceUtil__sinit% = 0
Global LayerDistanceUtil__sv_instance% = 0
Function LayerDistanceUtil__sget_instance%()
    LayerDistanceUtil__clinit()
    Return LayerDistanceUtil__sv_instance
    Return 0
End Function
Function LayerDistanceUtil__sset_instance%(v%)
    LayerDistanceUtil__clinit()
    LayerDistanceUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LayerDistanceUtil__clinit%()
    If (LayerDistanceUtil__sinit <> 0) Then
        Return 0
    EndIf
    LayerDistanceUtil__sinit = 1
    Object__clinit()
    LayerDistanceUtil__sv_instance = LayerDistanceUtil__new_0()
    Return 0
    Return 0
End Function
Function LayerDistanceUtil__initFields%(this%)
    LayerDistanceUtil__uset_mathUtil(this, MathUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerDistanceUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LayerDistanceUtil__initFields(this)
    Return 0
End Function
Function LayerDistanceUtil__new_0%()
    Local this%
    LayerDistanceUtil__clinit()
    this = jnew(jcid_LayerDistanceUtil, jsize_LayerDistanceUtil)
    LayerDistanceUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerDistanceUtil__s_getInstance_0%()
    LayerDistanceUtil__clinit()
    Return LayerDistanceUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LayerDistanceUtil__m_getDistance_2__pOO%(this%, p_layerInterface%, p_layerInterface2%)
    Local l_layerInterface%, l_layerInterface2%, l_dx%, l_dy%
    l_layerInterface = p_layerInterface
    l_layerInterface2 = p_layerInterface2
    l_dx = (((jm_getXP_0(l_layerInterface) + jm_getHalfWidth_0(l_layerInterface))) - ((jm_getXP_0(l_layerInterface2) + jm_getHalfWidth_0(l_layerInterface2))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dy = (((jm_getYP_0(l_layerInterface) + jm_getHalfHeight_0(l_layerInterface))) - ((jm_getYP_0(l_layerInterface2) + jm_getHalfHeight_0(l_layerInterface2))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_sqrt_1__hI(LayerDistanceUtil__uget_mathUtil(this), (((l_dx * l_dx)) + ((l_dy * l_dy))))
    Return 0
    Return 0
End Function
Function LayerDistanceUtil__m_getDistance3D_2__pOO%(this%, p_layerInterface%, p_layerInterface2%)
    Local l_layerInterface%, l_layerInterface2%, l_dx%, l_dy%, l_dz%
    l_layerInterface = p_layerInterface
    l_layerInterface2 = p_layerInterface2
    l_dx = (((jm_getXP_0(l_layerInterface) + jm_getHalfWidth_0(l_layerInterface))) - ((jm_getXP_0(l_layerInterface2) + jm_getHalfWidth_0(l_layerInterface2))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dy = (((jm_getYP_0(l_layerInterface) + jm_getHalfHeight_0(l_layerInterface))) - ((jm_getYP_0(l_layerInterface2) + jm_getHalfHeight_0(l_layerInterface2))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dz = (((jm_getZP_0(l_layerInterface) + jm_getHalfDepth_0(l_layerInterface))) - ((jm_getZP_0(l_layerInterface2) + jm_getHalfDepth_0(l_layerInterface2))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_sqrt_1__hI(LayerDistanceUtil__uget_mathUtil(this), ((((l_dx * l_dx)) + ((l_dy * l_dy))) + ((l_dz * l_dz))))
    Return 0
    Return 0
End Function
Function LayerDistanceUtil__m_getDistanceAt_2__pOO%(this%, p_layerInterface%, p_point%)
    Local l_layerInterface%, l_point%, l_dx%, l_dy%
    l_layerInterface = p_layerInterface
    l_point = p_point
    l_dx = (jm_getXP_0(l_layerInterface) - jm_getX_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dy = (jm_getYP_0(l_layerInterface) - jm_getY_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_sqrt_1__hI(LayerDistanceUtil__uget_mathUtil(this), (((l_dx * l_dx)) + ((l_dy * l_dy))))
    Return 0
    Return 0
End Function

