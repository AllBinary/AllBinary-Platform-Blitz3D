; jpackage org.allbinary.input.automation
; jclass PointFactory extends Object
Global PointFactory__sinit% = 0
Global PointFactory__sv_pointArray% = 0
Function PointFactory__sget_pointArray%()
    PointFactory__clinit()
    Return PointFactory__sv_pointArray
    Return 0
End Function
Function PointFactory__sset_pointArray%(v%)
    PointFactory__clinit()
    PointFactory__sv_pointArray = v
    Return v
    Return 0
End Function
Function PointFactory__clinit%()
    If (PointFactory__sinit <> 0) Then
        Return 0
    EndIf
    PointFactory__sinit = 1
    Object__clinit()
    PointFactory__sv_pointArray = jr_newArray2(3000, 3000)
    Return 0
    Return 0
End Function
Function PointFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PointFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PointFactory__new_0%()
    Local this%
    PointFactory__clinit()
    this = jnew(jcid_PointFactory, jsize_PointFactory)
    PointFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointFactory__s_getInstance_2__pII%(p_x%, p_y%)
    Local l_x%, l_y%, l_point%
    PointFactory__clinit()
    l_x = p_x
    l_y = p_y
    l_point = jr_aget(jr_aget(PointFactory__sget_pointArray(), l_x), l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_point = 0) Then
        jr_aset(jr_aget(PointFactory__sget_pointArray(), l_x), l_y, Point__new_2(l_x, l_y))
        l_point = jr_aget(jr_aget(PointFactory__sget_pointArray(), l_x), l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_point
    Return 0
    Return 0
End Function

