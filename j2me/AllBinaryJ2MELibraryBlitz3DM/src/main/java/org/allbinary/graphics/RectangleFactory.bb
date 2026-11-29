; jpackage org.allbinary.graphics
; jclass RectangleFactory extends Object
Global RectangleFactory__sinit% = 0
Global RectangleFactory__sv_SINGLETON% = 0
Function RectangleFactory__sget_SINGLETON%()
    RectangleFactory__clinit()
    Return RectangleFactory__sv_SINGLETON
    Return 0
End Function
Function RectangleFactory__sset_SINGLETON%(v%)
    RectangleFactory__clinit()
    RectangleFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Global RectangleFactory__sv_ARRAY_OF_ARRAYS% = 0
Function RectangleFactory__sget_ARRAY_OF_ARRAYS%()
    RectangleFactory__clinit()
    Return RectangleFactory__sv_ARRAY_OF_ARRAYS
    Return 0
End Function
Function RectangleFactory__sset_ARRAY_OF_ARRAYS%(v%)
    RectangleFactory__clinit()
    RectangleFactory__sv_ARRAY_OF_ARRAYS = v
    Return v
    Return 0
End Function
Function RectangleFactory__clinit%()
    If (RectangleFactory__sinit <> 0) Then
        Return 0
    EndIf
    RectangleFactory__sinit = 1
    Object__clinit()
    RectangleFactory__sv_SINGLETON = Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), 0, 0)
    RectangleFactory__sv_ARRAY_OF_ARRAYS = jr_newArray2(0, 0)
    Return 0
    Return 0
End Function
Function RectangleFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RectangleFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RectangleFactory__initFields(this)
    Return 0
End Function
Function RectangleFactory__new_0%()
    Local this%
    RectangleFactory__clinit()
    this = jnew(jcid_RectangleFactory, jsize_RectangleFactory)
    RectangleFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

