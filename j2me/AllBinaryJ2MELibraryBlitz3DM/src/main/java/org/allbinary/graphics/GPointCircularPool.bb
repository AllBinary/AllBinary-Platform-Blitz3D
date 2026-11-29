; jpackage org.allbinary.graphics
; jclass GPointCircularPool extends BaseCircularPool
Global GPointCircularPool__sinit% = 0
Function GPointCircularPool__clinit%()
    If (GPointCircularPool__sinit <> 0) Then
        Return 0
    EndIf
    GPointCircularPool__sinit = 1
    BaseCircularPool__clinit()
    Return 0
    Return 0
End Function
Function GPointCircularPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function GPointCircularPool__init_1%(this%, p_size%)
    Local l_size%, l_index%, jfirst_N66444%
    l_size = p_size
    BaseCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GPointCircularPool__initFields(this)
    GPointCircularPool__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GPointCircularPool__uset_OBJECT_ARRAY(this, jr_newArray(l_size))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N66444 = 1
    Repeat
        If (Not jfirst_N66444) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N66444 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(GPointCircularPool__uget_OBJECT_ARRAY(this), l_index, CustomGPoint__s_getInstance3_2__hII(0, 0))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GPointCircularPool__new_1%(p_size%)
    Local this%
    GPointCircularPool__clinit()
    this = jnew(jcid_GPointCircularPool, jsize_GPointCircularPool)
    GPointCircularPool__init_1(this, p_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

