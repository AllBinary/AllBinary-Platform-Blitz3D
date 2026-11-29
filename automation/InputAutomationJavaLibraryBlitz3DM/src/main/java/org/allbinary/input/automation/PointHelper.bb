; jpackage org.allbinary.input.automation
; jclass PointHelper extends Object
Global PointHelper__sinit% = 0
Global PointHelper__sv_two% = 0
Function PointHelper__sget_two%()
    PointHelper__clinit()
    Return PointHelper__sv_two
    Return 0
End Function
Function PointHelper__sset_two%(v%)
    PointHelper__clinit()
    PointHelper__sv_two = v
    Return v
    Return 0
End Function
Function PointHelper__clinit%()
    If (PointHelper__sinit <> 0) Then
        Return 0
    EndIf
    PointHelper__sinit = 1
    Object__clinit()
    PointHelper__sv_two = 1073741824
    Return 0
    Return 0
End Function
Function PointHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function PointHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PointHelper__initFields(this)
    Return 0
    Return 0
End Function
Function PointHelper__new_0%()
    Local this%
    PointHelper__clinit()
    this = jnew(jcid_PointHelper, jsize_PointHelper)
    PointHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PointHelper__s_getCenterPoint_1__pO%(p_rectangle%)
    Local l_rectangle%, l_x%, l_y%
    PointHelper__clinit()
    l_rectangle = p_rectangle
    l_x = jd((jf(jl2d(jm_getX_0(l_rectangle))) + jf(jd((jf(jl2d(jm_getWidth_0(l_rectangle))) / jf(PointHelper__sget_two()))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jd((jf(jl2d(jm_getY_0(l_rectangle))) + jf(jd((jf(jl2d(jm_getHeight_0(l_rectangle))) / jf(PointHelper__sget_two()))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PointFactory__s_getInstance_2__hII(jr_d2i(l_x), jr_d2i(l_y))
    Return 0
    Return 0
End Function

