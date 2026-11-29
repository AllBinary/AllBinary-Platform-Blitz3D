; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass PointsDomUtil extends Object
; jfield PointsDomUtil LINES POINTONE POINTTWO ROTATEDPOINTONE ROTATEDPOINTTWO LINE
Global PointsDomUtil__sinit% = 0
Global PointsDomUtil__sv_instance% = 0
Function PointsDomUtil__sget_instance%()
    PointsDomUtil__clinit()
    Return PointsDomUtil__sv_instance
    Return 0
End Function
Function PointsDomUtil__sset_instance%(v%)
    PointsDomUtil__clinit()
    PointsDomUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PointsDomUtil__clinit%()
    If (PointsDomUtil__sinit <> 0) Then
        Return 0
    EndIf
    PointsDomUtil__sinit = 1
    Object__clinit()
    PointsDomUtil__sv_instance = PointsDomUtil__new_0()
    Return 0
    Return 0
End Function
Function PointsDomUtil__initFields%(this%)
    PointsDomUtil__uset_LINES(this, jr_str(jls_980da98409d058c3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsDomUtil__uset_POINTONE(this, jr_str(jls_7cc45ee8b52078b7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsDomUtil__uset_POINTTWO(this, jr_str(jls_ae253b70f65dc1b8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsDomUtil__uset_ROTATEDPOINTONE(this, jr_str(jls_77d5ffb11ccd180d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsDomUtil__uset_ROTATEDPOINTTWO(this, jr_str(jls_9fe640c0257423d2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointsDomUtil__uset_LINE(this, jr_str(jls_6438c669e0d0de98))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PointsDomUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PointsDomUtil__initFields(this)
    Return 0
End Function
Function PointsDomUtil__new_0%()
    Local this%
    PointsDomUtil__clinit()
    this = jnew(jcid_PointsDomUtil, jsize_PointsDomUtil)
    PointsDomUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointsDomUtil__s_getInstance_0%()
    PointsDomUtil__clinit()
    Return PointsDomUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PointsDomUtil__m_toDom_2__pOO%(this%, p_canvasDom%, p_pointVector%)
    Local l_canvasDom%, l_pointVector%, l_tempPointVector%, l_document%, l_linesNode%, l_size2%
    Local l_size%, l_firstPoint%, l_rotatedFirstPoint%, l_index%, l_lineNode%, l_rotatedSecondPoint%
    Local l_secondPoint%, l_pointOneNode%, l_pointTwoNode%, l_rotatedPointOneNode%, l_rotatedPointTwoNode%
    l_canvasDom = p_canvasDom
    l_pointVector = p_pointVector
    l_tempPointVector = jm_doTransforms_3__hOOU(PointsUtil__s_getInstance_0(), l_pointVector, Double__new_1(jm_getAngle_0(l_canvasDom)), jm_createXY_2__hUU(PointFactory__s_getInstance_0(), jm_getWidth_0(jm_getDimension_0(l_canvasDom)), jm_getHeight_0(jm_getDimension_0(l_canvasDom))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = WorkAreaJPanel__s_getDocument_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_linesNode = jm_createElement_1__hS(l_document, PointsDomUtil__uget_LINES(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jm_size_0(l_tempPointVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_pointVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_firstPoint = 0
    l_rotatedFirstPoint = 0
    l_index = 0
    If ((l_index < l_size) And (l_index < l_size2)) Then
        l_rotatedFirstPoint = jm_get_1__hI(l_tempPointVector, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_firstPoint = jm_get_1__hI(l_pointVector, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = (l_index + 1)
    EndIf
    While ((l_index < l_size) And (l_index < l_size2))
        l_lineNode = jm_createElement_1__hS(l_document, PointsDomUtil__uget_LINE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rotatedSecondPoint = jm_get_1__hI(l_tempPointVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_secondPoint = jm_get_1__hI(l_pointVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointOneNode = jm_getPointNode_2__hOS(this, l_firstPoint, PointsDomUtil__uget_POINTONE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointTwoNode = jm_getPointNode_2__hOS(this, l_secondPoint, PointsDomUtil__uget_POINTTWO(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rotatedPointOneNode = jm_getPointNode_2__hOS(this, l_rotatedFirstPoint, PointsDomUtil__uget_ROTATEDPOINTONE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rotatedPointTwoNode = jm_getPointNode_2__hOS(this, l_rotatedSecondPoint, PointsDomUtil__uget_ROTATEDPOINTTWO(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_lineNode, l_pointOneNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_lineNode, l_pointTwoNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_lineNode, l_rotatedPointOneNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_lineNode, l_rotatedPointTwoNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_firstPoint = l_secondPoint
        l_rotatedFirstPoint = l_rotatedSecondPoint
        jm_appendChild_1__hO(l_linesNode, l_lineNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_linesNode
    Return 0
    Return 0
End Function
Function PointsDomUtil__m_getPointNode_2__pOS%(this%, p_point%, p_pointName%)
    Local l_point%, l_pointName%, l_document%, l_pointNode%, l_xNode%, l_xTextNode%, l_yNode%
    Local l_yTextNode%
    l_point = p_point
    l_pointName = p_pointName
    l_document = WorkAreaJPanel__s_getDocument_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pointNode = jm_createElement_1__hS(l_document, l_pointName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xNode = jm_createElement_1__hS(l_document, jgetf_X(PositionStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xTextNode = jm_createTextNode_1__hS(l_document, jr_strOfLong(jm_getX_0(l_point)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_xNode, l_xTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yNode = jm_createElement_1__hS(l_document, jgetf_Y(PositionStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yTextNode = jm_createTextNode_1__hS(l_document, jr_strOfLong(jm_getY_0(l_point)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_yNode, l_yTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_pointNode, l_xNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_pointNode, l_yNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pointNode
    Return 0
    Return 0
End Function
; jstr jls_6438c669e0d0de98 "line"
; jstr jls_77d5ffb11ccd180d "rotatedPointOne"
; jstr jls_7cc45ee8b52078b7 "pointOne"
; jstr jls_980da98409d058c3 "lines"
; jstr jls_9fe640c0257423d2 "rotatedPointTwo"
; jstr jls_ae253b70f65dc1b8 "pointTwo"

